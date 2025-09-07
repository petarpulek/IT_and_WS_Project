// Public catalog: fetch and render cars/brands with filters.
const el = (sel) => document.querySelector(sel);
const cards = el('#cards');
const brandFilter = el('#brandFilter');
const maxMileage = el('#maxMileage');
const maxPrice = el('#maxPrice');
const minYear = el('#minYear');

async function fetchJSON(url, opts) {
  const res = await fetch(url, opts);
  if (!res.ok) throw new Error('HTTP ' + res.status);
  return res.json();
}

async function loadBrands() {
  const brands = await fetchJSON('/api/brands');
  brandFilter.innerHTML = '<option value="">Any</option>' + brands.map(b => `<option value="${b.id}">${b.name}</option>`).join('');
}

function passesFilters(car) {
  if (brandFilter.value && car.brand?.id != brandFilter.value) return false;
  if (maxMileage.value && car.mileage > Number(maxMileage.value)) return false;
  if (maxPrice.value && car.price > Number(maxPrice.value)) return false;
  if (minYear.value && car.year < Number(minYear.value)) return false;
  return true;
}

async function loadCars() {
  const carsData = await fetchJSON('/api/cars');
  cards.innerHTML = '';
  carsData.filter(passesFilters).forEach(car => {
    const div = document.createElement('div');
    div.className = 'cardItem';
    div.innerHTML = `
      <img src="${car.imageUrl || ''}" alt="${car.model}">
      <h3>${car.brand?.name || ''} ${car.model}</h3>
      <div class="row gap">
        <span class="badge">${car.year}</span>
        <span class="badge">${(car.mileage ?? 0).toLocaleString()} km</span>
      </div>
      <p class="price">€ ${Number(car.price).toLocaleString()}</p>
      <p>${car.description || ''}</p>
    `;
    cards.appendChild(div);
  });
}

document.getElementById('applyFilters').addEventListener('click', loadCars);
document.getElementById('clearFilters').addEventListener('click', () => {
  brandFilter.value = ''; maxMileage.value = ''; maxPrice.value = ''; minYear.value=''; loadCars();
});

loadBrands().then(loadCars).catch(console.error);
