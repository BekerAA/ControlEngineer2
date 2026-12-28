function openEditModal(button) {
    document.getElementById("editId").value = button.dataset.id || "";
    document.getElementById("editName").value = button.dataset.name || "";
    document.getElementById("editLastName").value = button.dataset.lastname || "";
    document.getElementById("editEmail").value = button.dataset.email || "";
    document.getElementById("editRole").value = button.dataset.role || "USER";

    document.getElementById("editModal").style.display = "flex";
}

function closeEditModal() {
    document.getElementById("editModal").style.display = "none";
}


// ==============================
// Создание пользователя
// ==============================

function openCreateModal() {
    document.getElementById("createModal").style.display = "flex";
}

function closeCreateModal() {
    document.getElementById("createModal").style.display = "none";
}


// ==============================
// Сброс пароля пользователя
// ==============================

function openPasswordModal(button) {

    const userId = button.dataset.id || "";
    const userEmail = button.dataset.email || "";

    document.getElementById("passwordUserId").value = userId;

    document.getElementById("passwordUserEmail").textContent = userEmail;

    document.getElementById("newPassword").value = "";
    document.getElementById("confirmPassword").value = "";

    document.getElementById("passwordModal").style.display = "flex";
}

function closePasswordModal() {

    document.getElementById("passwordModal").style.display = "none";

    document.getElementById("passwordUserId").value = "";
    document.getElementById("passwordUserEmail").textContent = "";

    document.getElementById("newPassword").value = "";
    document.getElementById("confirmPassword").value = "";
}


// ==============================
// Проверка совпадения паролей
// ==============================

function validatePasswords() {

    const password = document.getElementById("newPassword").value;
    const confirmPassword = document.getElementById("confirmPassword").value;

    if (password.length < 6) {
        alert("Пароль должен содержать минимум 6 символов!");
        return false;
    }

    if (password !== confirmPassword) {
        alert("Пароли не совпадают!");
        return false;
    }

    return true;
}


// ==============================
// Закрытие модальных окон
// ==============================

// Закрытие при нажатии на затемнённую область

window.addEventListener("click", function (event) {

    const modalIds = [
        "editModal",
        "createModal",
        "passwordModal"
    ];

    modalIds.forEach(function (modalId) {

        const modal = document.getElementById(modalId);

        if (event.target === modal) {

            modal.style.display = "none";

            if (modalId === "passwordModal") {
                closePasswordModal();
            }
        }
    });
});


// Закрытие клавишей Escape

window.addEventListener("keydown", function (event) {

    if (event.key === "Escape") {

        closeEditModal();
        closeCreateModal();
        closePasswordModal();

    }

});

// ==============================
// Всплывающие уведомления
// ==============================

document.addEventListener("DOMContentLoaded", function () {

    const notification = document.getElementById("notification");

    if (notification) {

        setTimeout(function () {

            notification.classList.add("hide");

            setTimeout(function () {
                notification.remove();
            }, 400);

        }, 3000);
    }
});