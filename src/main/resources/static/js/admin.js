console.log("admin js")
document.addEventListener('DOMContentLoaded',()=>{

    document.querySelector("#inputPicture")?.addEventListener("change",(event)=>{
    let file =  event.target.files[0];
    let reader = new FileReader();
    reader.onload = function(){
        const imagePreviewSelector = document.querySelector("#preview_image");
        imagePreviewSelector.setAttribute('src',reader.result);
        imagePreviewSelector.classList.remove("hidden");
        imagePreviewSelector.classList.add("block");
        
    }
    reader.readAsDataURL(file);
})

})

