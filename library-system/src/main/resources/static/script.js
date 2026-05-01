// LOAD BOOKS
function loadBooks() {
    fetch("http://localhost:8080/books")
        .then(res => res.json())
        .then(data => {

            let list = document.getElementById("list");
            list.innerHTML = "";

            data.forEach(book => {

                let status = book.stock > 0
                    ? "🟢 AVAILABLE"
                    : "🔴 NOT AVAILABLE";

                let li = document.createElement("li");

                li.innerHTML =
                    `📘 ${book.title} | ${book.author} | Stock: ${book.stock} | ${status}`;

                list.appendChild(li);
            });
        });
}

// ADD BOOK
function addBook() {

    let book = {
        title: document.getElementById("title").value,
        author: document.getElementById("author").value,
        stock: parseInt(document.getElementById("stock").value)
    };

    fetch("http://localhost:8080/books", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(book)
    }).then(() => {
        alert("Book Added");
        loadBooks();
    });
}

// DELETE BOOK
function deleteBook() {

    let id = document.getElementById("deleteId").value;

    fetch("http://localhost:8080/books/" + id, {
        method: "DELETE"
    }).then(() => {
        alert("Book Deleted");
        loadBooks();
    });
}
