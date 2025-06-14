console.log("script loaded");

const getTheme = () => {
    return localStorage.getItem("theme") || "light";
}
document.addEventListener('DOMContentLoaded',()=>{


    const setTheme = (theme) => {
        localStorage.setItem("theme",theme);
        document.querySelector("html").setAttribute("data-theme",theme);
        document.querySelector("#theme_change_button").innerHTML = theme=="dark"?`<i class="fa-regular fa-moon fa-flip-horizontal fa-lg"></i>`
        :`<i class="fa-solid fa-moon fa-flip-horizontal fa-lg"></i>`;

        const logoSelector = document.querySelector("#logo-text");
        const textColor = theme=="dark"?"#ffffff":"#000000";  
        logoSelector.setAttribute("fill",textColor); 
    }
    setTheme(getTheme());

    const changeTheme = () => {
        const theme = getTheme()=="light"?"dark":"light";
        setTheme(theme);
    }


    document.querySelector("#theme_change_button").addEventListener("click",(event)=>{
        console.log("theme-change")
       changeTheme();
    })

   
})