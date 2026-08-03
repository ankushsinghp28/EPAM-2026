function popup  ()  {
    alert("Welcome to XYZ Bank");
};

function trigger ()  {
    document.getElementById("hover").addEventListener("mouseover", popup);  
};
window.onload = trigger;



function hideinstructions(btn) {
    document.getElementById("instructions").style.display = "none";
    btn.style.display = "none";
}

const validateCustomer = () => {
    const custID = document.getElementById("custID").value;
    const messageBox = document.getElementById("message");
    const validateCust = custID.includes("XYZ");

    if (custID === "") {
        messageBox.textContent = "Customer ID can't be blank";
    } else if (validateCust) {
        messageBox.textContent = "Customer ID is valid, you can proceed further to generate coupon";
    } else {
        messageBox.textContent = "You are not a valid customer";
    }
};

const generateCoupon = () => {
    const custID = document.getElementById("custID").value; 
    const messageBox = document.getElementById("message");
    const couponCode = custID + "789456";
    const validateCust = custID.includes("XYZ");

    if (custID === "") {
        messageBox.textContent = "Customer ID can't be blank";
    } else if (validateCust) {
        messageBox.textContent = "Your coupon is: " + couponCode;
    } else {
        messageBox.textContent = "Invalid customer ID so coupon can't be generated";
    }
};

const validateButton = document.getElementById("validate");

const genCoupBtn = document.getElementById("generateCoupon");

validateButton.addEventListener("click", validateCustomer);
genCoupBtn.addEventListener("click", generateCoupon);
