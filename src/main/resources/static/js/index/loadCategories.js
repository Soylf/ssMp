const API_URL = "http://localhost:8080/search/categories";
document.addEventListener('DOMContentLoaded', function () {
    async function loadCategories() {
        try {
            const response = await fetch(`${API_URL}`);
            const categories = await response.json();
            const grid = document.getElementById('category-grid');
            const savedCategory = localStorage.getItem('category')

            categories.forEach(category => {
                const div = document.createElement('div');
                div.textContent = category;

                if(savedCategory === category) {
                    div.classList.add('active');
                }
                div.addEventListener('click', () => {
                    grid.querySelectorAll('div').forEach(el => el.classList.remove('active'));
                    div.classList.add('active');
                    localStorage.setItem('category', category);
                });
                grid.appendChild(div);
            });
        } catch (e) {
            console.error('Ошибка при загрузке категорий:', e);
        }
    }
    loadCategories();
});
