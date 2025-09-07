// Admin page logic: CRUD for brands and cars via REST endpoints.
const $ = (s) => document.querySelector(s);
const api = (url, opts={}) => fetch(url, {headers: {'Content-Type':'application/json'}, ...opts}).then(r => r.ok ? (r.status===204 ? null : r.json()) : Promise.reject(r));

const brandSelect = $('#brandSelect');
const carsTBody = document.querySelector('#carsTable tbody');

async function loadBrands() {
  const brands = await api('/api/brands');
  brandSelect.innerHTML = brands.map(b => `<option value="${b.id}">${b.name}</option>`).join('');
  const list = $('#brandsList'); list.innerHTML = '';
  brands.forEach(b => {
    const li = document.createElement('li');
    li.textContent = `${b.name}${b.country ? ' · ' + b.country : ''}`;
    list.appendChild(li);
  });
}

async function loadCars() {
  const cars = await api('/api/cars');
  carsTBody.innerHTML = '';
  cars.forEach(c => {
    const tr = document.createElement('tr');
    tr.innerHTML = `
      <td>${c.id}</td>
      <td>${c.brand?.name || ''}</td>
      <td>${c.model}</td>
      <td>${c.year}</td>
      <td>${c.mileage?.toLocaleString?.() || c.mileage}</td>
      <td>€ ${Number(c.price).toLocaleString()}</td>
      <td>
        <button data-edit="${c.id}">Edit</button>
        <button data-del="${c.id}" class="secondary">Delete</button>
      </td>`;
    carsTBody.appendChild(tr);
  });
}

document.getElementById('carForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  const payload = {
    model: $('#model').value,
    year: Number($('#year').value),
    mileage: Number($('#mileage').value),
    price: Number($('#price').value),
    description: $('#description').value,
    imageUrl: $('#imageUrl').value,
    brand: { id: Number($('#brandSelect').value) }
  };
  const id = $('#carId').value;
  if (id) {
    await api(`/api/cars/${id}`, { method: 'PUT', body: JSON.stringify(payload) });
  } else {
    await api('/api/cars', { method: 'POST', body: JSON.stringify(payload) });
  }
  e.target.reset();
  await loadCars();
});

$('#resetBtn').addEventListener('click', e => {
  document.getElementById('carForm').reset();
  $('#carId').value = '';
});

document.getElementById('refreshCars').addEventListener('click', loadCars);

document.addEventListener('click', async (e) => {
  const idEdit = e.target.getAttribute('data-edit');
  const idDel = e.target.getAttribute('data-del');
  if (idEdit) {
    const c = await api(`/api/cars/${idEdit}`);
    $('#carId').value = c.id;
    $('#brandSelect').value = c.brand?.id || '';
    $('#model').value = c.model;
    $('#year').value = c.year;
    $('#mileage').value = c.mileage;
    $('#price').value = c.price;
    $('#description').value = c.description || '';
    $('#imageUrl').value = c.imageUrl || '';
  }
  if (idDel) {
    if (confirm('Delete car #' + idDel + '?')) {
      await api(`/api/cars/${idDel}`, { method: 'DELETE' });
      await loadCars();
    }
  }
});

loadBrands().then(loadCars).catch(console.error);
