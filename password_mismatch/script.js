function passwordformValidation(){
    const name = document.getElementById("firstName").value;
    const password = document.getElementById("password").value;
    const retypePassword = document.getElementById("retypePassword").value;
    const demo = document.getElementById("demo");

    if(firstName === ""){
        alert("Name cannot be empty");
        return false;
    }
    if(password != retypePassword){
        alert("Password do not match");
        return false;
    }
    alert("Details saved successfully");
    return true;
}