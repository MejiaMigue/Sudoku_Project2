async function getSudoku() {
  const size = document.getElementById("size").value;
  const response = await fetch(`http://127.0.0.1:8000/sudoku/${size}`);
  const data = await response.json();

  const boardDiv = document.getElementById("board");
  boardDiv.innerHTML = "";

  if (data.board) {
    const table = document.createElement("table");
    data.board.forEach(row => {
      const tr = document.createElement("tr");
      row.forEach(cell => {
        const td = document.createElement("td");
        td.textContent = cell;
        tr.appendChild(td);
      });
      table.appendChild(tr);
    });
    boardDiv.appendChild(table);
  } else {
    boardDiv.textContent = data.error;
  }
}
