/* global fetchData */

document.addEventListener('DOMContentLoaded', fetchData);

function displayData(categoryData) {
  const table = document.getElementById('categoryTable');
  table.innerHTML = '<tr><th>ID</th><th>Name</th></tr>';

  categoryData.forEach(category => {
    const row = table.insertRow();
    row.innerHTML = `<td>${category.categoryId}</td><td>${category.categoryName}</td>`;
  });

  // Set the categories attribute for JSTL
  document.setAttribute('categories', JSON.stringify(categoryData));
}


document.querySelector('form').addEventListener('submit', function (event) {
        event.preventDefault();

        var categoryName = document.getElementById('categoryName').value;

        var graphqlQuery = `mutation {
            addCategory(categoryVO: {name: "${categoryName}"})
        }`;

        fetch('/graphql', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Accept': 'application/json'
            },
            body: JSON.stringify({ query: graphqlQuery })
        })
        .then(response => response.json())
        .then(data => {
            // Handle the response data as needed
            console.log(data);
        })
        .catch(error => {
            console.error('Error:', error);
        });
    });
//function ajaxCall(method, url, data, destination, isHtml) { 
//	var xhttp = new XMLHttpRequest(); 
//	xhttp.onreadystatechange = function () { 
//		if (this.readyState == 4 && this.status == 200) {
//			 if (isHtml) { 
//				 document.getElementById(destination).innerHTML = this.responseText; 
//			} 
//			 else { 
//				 document.getElementById(destination).value = this.responseText; 
//			} 
//		} 
//	}; 
//	xhttp.open(method, url, true); 
//	xhttp.setRequestHeader('content-type','application/json'); 
//	xhttp.send(JSON.stringify(data));
//	
// }
// 
// 
//function addCategory() {
//    categoryId = document.getElementById('categoryIdInput').value;
//    categoryName = document.getElementById('categoryNameInput').value;
//    
//    ajaxCall("POST","/addCategory","categoryId="+categoryId+"&categoryName="+categoryId,'',true);
//}


