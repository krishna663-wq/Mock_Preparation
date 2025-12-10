let count = 0;

const button = document.getElementById("themeButton");
const counter = document.getElementById("count");

button.addEventListener("click",()=>{
  document.body.classList.toggle("dark");

  count++;
  counter.textContent = count;

  if(document.body.classList.contains("dark")){
    button.textContent = "🌞"
  }
  else{
    button.textContent = "🌙"
  }
})