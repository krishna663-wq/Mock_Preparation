document.getElementById('saveBtn').addEventListener("click", ()=>{
    const name = document.getElementById('name').value;
    const nameError = document.getElementById("nameError");

    if(name.length < 3){
        nameError.textContent = "Name atleast contains 3 chraters";
    } else{
        nameError.textContent = '';
        alert("Details saved successfully");
    }
})