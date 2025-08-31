// Component: Product






// Component: ProductAppComponent

let products = [{id: 1, name: "Sample", description: "Demo product", price: 9.99}, {id: 1, name: "Sample3", description: "Demo product", price: 5.99}, {id: 1, name: "Sample2", description: "Demo product", price: 500}];
let selectedProduct;
let page = "list";
function addSampleProduct() {
products.push({id: 1, name: "Sample", description: "Demo product", price: 9.99});
page = "list";
}

function directAdd() {
products.push({id: 2, name: "DirectAdd", description: "Added inline", price: 19.99});
}

function removeFirst() {
products.splice(0, 1);
}

function selectProduct(product) {
selectedProduct = product;
page = "details";
}

function goBack() {
page = "list";
}


// Component: @Component
if (page === 'list') {
products.forEach(product => {
  const parent = document.getElementById('0');
  const child = document.createElement('li');
  child.innerHTML = `<span>${product.name}</span>-<span>${product.price}</span>`;
  parent.appendChild(child);
});}
document.getElementById('el_cdf6dd').addEventListener('click', (event) => {goToDetails(product)});
product.nameproduct.pricedocument.getElementById('el_794e7f').addEventListener('click', (event) => {addSampleProduct()});
document.getElementById('el_4b3db7').addEventListener('click', (event) => {directAdd()});
document.getElementById('el_49883b').addEventListener('click', (event) => {removeFirst()});

 if (page === 'details') {
selectedProduct.nameselectedProduct.descriptionselectedProduct.pricedocument.getElementById('el_4043c8').addEventListener('click', (event) => {goBack()});

