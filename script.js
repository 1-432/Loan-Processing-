function processLoan(event) {
     event.preventDefault();
   
     const name = document.getElementById("name").value.trim();
     const salary = parseFloat(document.getElementById("salary").value);
     const amount = parseFloat(document.getElementById("amount").value);
     const score = parseFloat(document.getElementById("creditScore").value);
   
     let status = "";
   
     if (score >= 70 && amount <= salary * 5) {
       status = "Approved ✅";
     } else if (score >= 50 && amount <= salary * 3) {
       status = "Partially Approved ⚠";
     } else {
       status = "Rejected ❌";
     }
   
     const resultDiv = document.getElementById("result");
     resultDiv.innerHTML = `
       <h3>Loan Decision:</h3>
       <p><strong>${name}</strong>, your loan request of <strong>KES ${amount}</strong> is <strong>${status}</strong>.</p>
     `;
   
     const record = { name, salary, amount, score, status };
     let records = JSON.parse(localStorage.getItem("loanRecords")) || [];
     records.push(record);
     localStorage.setItem("loanRecords", JSON.stringify(records));
     loadLoans();
   }
   
   function loadLoans() {
     const tableBody = document.querySelector("#loanTable tbody");
     tableBody.innerHTML = "";
     const records = JSON.parse(localStorage.getItem("loanRecords")) || [];
   
     records.forEach(r => {
       const row = `
         <tr>
           <td>${r.name}</td>
           <td>${r.salary}</td>
           <td>${r.amount}</td>
           <td>${r.score}</td>
           <td>${r.status}</td>
         </tr>
       `;
       tableBody.innerHTML += row;
     });
   }
   
   window.onload = loadLoans;