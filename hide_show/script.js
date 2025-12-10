const toggleText = document.getElementById("toggleText");
const toggleBtn = document.getElementById("toggleBtn");

toggleBtn.addEventListener("click",()=>{

    if(toggleText.style.display === "none"){
        toggleText.style.display = "block";
        toggleBtn.textContent = "Hide";
    } else{
        toggleText.style.display = "none";
        toggleBtn.textContent = "show";
    }
})

