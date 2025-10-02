# 📝 Markdown Note-Taking REST API

A simple **Spring Boot REST API** for managing **Markdown notes** with features like grammar checking, saving Markdown text, listing notes, and rendering them to HTML.

---

Project Url - https://roadmap.sh/projects/markdown-note-taking-app

## 🚀 Features

- ✅ Check grammar using **LanguageTool**
- ✅ Save notes as **Markdown**
- ✅ List all saved notes
- ✅ Render Markdown → HTML
- ✅ Store notes in **H2 in-memory database**

---

## 🧱 Tech Stack

- **Java 17+**
- **Spring Boot 3+**
- **Spring Web**
- **Spring Data JPA**
- **H2 Database**
- **CommonMark** (for Markdown parsing)
- **LanguageTool** (for grammar checking)

---

## ⚙️ Setup & Run

### 1️⃣ Clone Repository
```bash

git clone https://github.com/your-repo/markdown-notes.git
cd markdown-notes
```

---

📡 API Endpoints

Base URL:

http://localhost:8080/api/notes

🧠 1. Check Grammar

POST /api/notes/check-grammar

Request Headers
Content-Type: application/json

Request Body
{
"text": "This are a example of bad sentence."
}

Response
{
"report": "Issue from char 5 to 8: Possible agreement error.\nContext: ...This are a example ...\nSuggestions: [is]"
}


✅ Returns grammar issues or "No grammar issues found!" if the text is correct.

📝 2. Save a Note

POST /api/notes

Request Body
{
"title": "My First Note",
"markdownText": "# Hello World\nThis is a **test** note."
}

Response
{
"id": 1,
"title": "My First Note",
"markdownText": "# Hello World\nThis is a **test** note.",
"htmlText": "<h1>Hello World</h1>\n<p>This is a <strong>test</strong> note.</p>\n"
}


✅ Converts Markdown to HTML and stores both in the database.

📋 3. List All Notes

GET /api/notes

Response
[
{
"id": 1,
"title": "My First Note",
"markdownText": "# Hello World\nThis is a **test** note.",
"htmlText": "<h1>Hello World</h1>\n<p>This is a <strong>test</strong> note.</p>\n"
}
]

🌐 4. Render Note as HTML

GET /api/notes/{id}/render

Example
GET /api/notes/1/render

Response
{
"title": "My First Note",
"html": "<h1>Hello World</h1>\n<p>This is a <strong>test</strong> note.</p>\n"
}

✅ Returns the rendered HTML for a specific note.
