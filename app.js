// Component: Product






// Component: ProductAppComponent

let products = [{id: 1, name: "Sample", description: "Demo product", price: 9.99}, {id: 1, name: "Sample3", description: "Demo product", price: 5.99}, {id: 1, name: "Sample2", description: "Demo product", price: 500}];
let selectedProduct;
let page = "list";
function goToDetails(product) {
}


function addSampleProduct() {
name = prompt("Enter product name:");
priceInput = prompt("Enter product price:");
price = parseFloat(priceInput);
newProduct = {id: 1, name: name, description: "User added", price: price};
products.push;
 const ul = document.getElementById("0");
  const li = document.createElement("li");
  li.innerHTML = `<span>${newProduct.name}</span> - <span>${newProduct.price}</span>`;
  ul.appendChild(li);}


function remove() {
indexInput = prompt("Enter the index of the product to remove (starting from 0):");
index = parseInt(indexInput);
products.splice;
const ul = document.getElementById("0");
      if (ul.children[index]) {
        ul.removeChild(ul.children[index]);}}


function selectProduct(product) {
selectedProduct = product;
page = "details";
}


function edit() {
}


function goBack() {
page = "list";
}



// Component: @Component
if (page === 'list') {
products.forEach(product => {
  const parent = document.getElementById('0');
  const child = document.createElement('li');
  child.innerHTML = `<p><span>${product.name}</span>-<span>${product.price}</span>-<span>${product.description}</span></p>`;
  parent.appendChild(child);
});}
document.getElementById('0').addEventListener('click', (event) => {goToDetails(product)});
document.getElementById('100').addEventListener('click', (event) => {addSampleProduct()});
document.getElementById('101').addEventListener('click', (event) => {edit()});
document.getElementById('102').addEventListener('click', (event) => {remove()});

 if (page === 'details') {
}
document.getElementById('103').addEventListener('click', (event) => {goBack()});

