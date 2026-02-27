// Use relative path for API calls - will use the same host as the frontend
const DOINEEDAJACKET_URL = "/doineedajacket";

function detectLocation() {
    if (!navigator.geolocation) {
        showError("Geolocation is not supported by your browser");
        return;
    }

    // Clear any previous error messages
    console.log("Requesting geolocation...");
    showError(""); // Clear errors on new attempt

    navigator.geolocation.getCurrentPosition(
        (position) => {
            console.log("Geolocation successful:", position);
            document.querySelector("#longitude-input").value = position.coords.longitude;
            document.querySelector("#latitude-input").value = position.coords.latitude;
            fetchFromAPI();  // Auto-submit after populating
        },
        (error) => {
            console.error("Geolocation error:", error);
            let message;
            switch(error.code) {
                case error.PERMISSION_DENIED:
                    message = "Location access denied. Please allow location access or enter coordinates manually.";
                    break;
                case error.POSITION_UNAVAILABLE:
                    message = "Location unavailable. Please enter coordinates manually.";
                    break;
                case error.TIMEOUT:
                    message = "Location request timed out. Please enter coordinates manually.";
                    break;
                default:
                    message = "An unknown error occurred.";
            }
            showError(message);
        }
    );
}

function showError(message) {
    const errorElement = document.querySelector(".geolocation-error");
    errorElement.innerText = message;
}

function init() {
    document.querySelector(".user-input-submit").addEventListener("click", function () {
    fetchFromAPI();
    });

    // Attach geolocation button
    document.querySelector(".local-button").addEventListener("click", function () {
        detectLocation();
    });
}

async function fetchFromAPI() {
    const longitude = document.querySelector("#longitude-input").value;
    const latitude = document.querySelector("#latitude-input").value;
    if(inputIsValid(longitude, latitude)) {
        const promise = await fetch(DOINEEDAJACKET_URL+`?x=${longitude}&y=${latitude}`);
        const promisedResponse = await promise.json();
        console.log(promisedResponse);
        if(promisedResponse.response === true) {
            updateOutputResult(promisedResponse);
            updateOutputResultText(promisedResponse);
        }
    }
}

function inputIsValid(longitude, latitude) {
    if(latitude && longitude)
        return true;
    else
        return false;
}

function updateOutputResult(apiResponse) {
    const outputResult = document.querySelector(".enquiry-output-result");
    if(apiResponse.response === true) {
        outputResult.innerText = "Yes!";
        outputResult.style.color = "#880000";
    }
    else {
        outputResult.innerText = "No!";
        outputResult.style.color = "#000000";
    }
}

function updateOutputResultText(apiResponse) {
    let temp;
    if(apiResponse.precipitationRating === "NONE" && apiResponse.temperatureRating === "VERYLOW") {
        temp = "Albeit dry, the temperature will be extremely cold! Make sure to take a very warm winter jacket.";
    }
    if(apiResponse.precipitationRating === "NONE" && apiResponse.temperatureRating === "LOW") {
        temp = "Albeit dry, temperatures will be a bit chilly! Consider taking a mid-season jacket";
    }
    if(apiResponse.precipitationRating === "NONE" && apiResponse.temperatureRating === "MEDIUM") {
        temp = "The day will be dry and warm. No jacket need today, but perhaps a sweater just in case.";
    }
    if(apiResponse.precipitationRating === "NONE" && apiResponse.temperatureRating === "HIGH") {
        temp = "Dude c'mon, you know you don't need to wear a jacket in the toast oven that will be today.";
    }
    if(apiResponse.precipitationRating === "LOW" && apiResponse.temperatureRating === "VERYLOW") {
        temp = "Today it's going to be really cold and there will be a bit of rain. Consider a winter jacket with some rain protection";
    }
    if(apiResponse.precipitationRating === "LOW" && apiResponse.temperatureRating === "LOW") {
        temp = "Temperatures will be chilly and there will be some rain. Consider taking a jacket and perhaps an umbrella";
    }
    if(apiResponse.precipitationRating === "LOW" && apiResponse.temperatureRating === "MEDIUM") {
        temp = "Temperatures will be generally warm but it will rain a bit. Consider taking an umbrella.";
    }
    if(apiResponse.precipitationRating === "LOW" && apiResponse.temperatureRating === "HIGH") {
        temp = "It's hell outside, and to make things worse, mother nature is invoking rain. Consider carrying an umbrella. I really don't get why you want to go outside.";
    }
    if(apiResponse.precipitationRating === "HIGH" && apiResponse.temperatureRating === "VERYLOW") {
        temp = "It's going to be crazy cold and it will rain a lot. Consider taking your best winter jacket as well as an umbrella. Or maybe 2 umbrellas in case your main one gets broken.";
    }
    if(apiResponse.precipitationRating === "HIGH" && apiResponse.temperatureRating === "LOW") {
        temp = "It will be a bit chilly today and it will rain a lot. Consider a waterproof jacket as well as an umbrella. Perhap Noah's ark could be helpful as well.";
    }
    if(apiResponse.precipitationRating === "HIGH" && apiResponse.temperatureRating === "MEDIUM") {
        temp = "The weather will be warm today but it will rain a lot. Skip the jacket but make sure not to forget your umbrella.";
    }
    if(apiResponse.precipitationRating === "HIGH" && apiResponse.temperatureRating === "HIGH") {
        temp = "Today might be your last day on earth. It's going to be crazy warm and it will rain buckets.";
    }
    document.querySelector(".enquiry-output-result-text").innerText = temp;
}

init();