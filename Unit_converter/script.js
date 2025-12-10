var conversionRates = {
            "MM": 0.1,
            "M": 100,
            "IN": 2.54,
            "FT": 30.48
        };

        function convertToCentimeters(reading, measurement) {
            if (conversionRates[measurement]) {
                return reading * conversionRates[measurement];
            } else {
                throw new Error('Unsupported measurement');
            }
        }

        // Change cursor to pointer on hover (as required in question)
        document.getElementById('convertButton').style.cursor = "pointer";

        document.getElementById('convertButton').addEventListener('click', function () {

            var reading = parseFloat(document.getElementById('reading').value);
            var measurement = document.getElementById('measurement').value;
            var resultElement = document.getElementById('result');

            try {
                var convertedReading = convertToCentimeters(reading, measurement);

                // Show convertedReading followed by cm
                resultElement.textContent = convertedReading + " cm";

            } catch (error) {
                resultElement.textContent = error.message;
            }
        });