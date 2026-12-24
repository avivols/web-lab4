const clearModal = document.getElementById('clearModal');
const openClearModal = document.getElementById('openClearModal');
const cancelClear = document.getElementById('cancelClear');

openClearModal.addEventListener('click', () => {
    clearModal.hidden = false;
    cancelClear.focus();
});

cancelClear.addEventListener('click', () => {
    clearModal.hidden = true;
    openClearModal.focus();
});