function calcBMI(){
    let h = document.getElementById("height").value;
    let w = document.getElementById("weight").value;

    let heightInMeter = h/100;
    let BMI = w / (heightInMeter * heightInMeter);

    document.getElementById("result").innerHTML = BMI.toFixed(2);

}