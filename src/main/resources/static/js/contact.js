// window.addEventListener("onload",()=>{
    // set the modal menu element
console.log("contact.js")
const baseUrl = "http://localhost:8080/";
const viewContactModal = document.getElementById('showUserModal');

// options with default values
const options = {
    // placement: 'bottom-right',
    backdrop: 'dynamic',
    backdropClasses:
        'bg-gray-900/50 dark:bg-gray-900/80 fixed inset-0 z-40',
    closable: true,
    onHide: () => {
        console.log('modal is hidden');
    },
    onShow: () => {
        console.log('modal is shown');
    },
    onToggle: () => {
        console.log('modal has been toggled');
    },
};

// instance options object
const instanceOptions = {
  id: 'showUserModal',
  override: true
};

let contactModal = new Modal(viewContactModal, options, instanceOptions);

showContact = (id)=>{
    console.log(id);
    fetch(`/api/contact/${id}`).then((res)=>res.json())
    .then((res)=>{
        console.log(res);

        document.querySelector("#userImg").setAttribute("src",res.picture);
        document.querySelector("#userName").innerHTML = res.name;
        document.querySelector("#userEmail").innerHTML = res.email;
        document.querySelector("#userPhone").innerHTML = res.phone;
        document.querySelector("#userAddress").innerHTML = res.address;
        document.querySelector("#userDescription").innerHTML = res.description;
        document.querySelector("#userFavourite").innerHTML = res.favourite?"Yes":"No";


        contactModal.show();
    }).catch(()=>console.error("Error in get data"));
}

closeEditContact = () => {
    contactModal.hide();
}


const deleteContact = (id) => {
    console.log(id);
        Swal.fire({
            title: "Are you sure?",
            text: "You won't be able to revert this!",
            icon: "warning",
            showCancelButton: true,
            confirmButtonColor: "#3085d6",
            cancelButtonColor: "#d33",
            confirmButtonText: "Yes, delete it!"
            }).then((result) => {
            if (result.isConfirmed) {
                Swal.fire({
                    title: "Deleted!",
                    text: "Your contact has been deleted.",
                    icon: "success"
                }).then((result)=>{
                    window.location.replace(`${baseUrl}user/contacts/delete/${id}`);
                });
            }
        });
}

const exportData = () => {
    console.log("exportData");
    TableToExcel.convert(document.getElementById("contact_table"), {
        name: "contacts.xlsx",
        sheet: {
            name: "Sheet 1"
        }
    });
}
// })

