from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from sudoku_generator import generate_sudoku

app = FastAPI()

# Configurar CORS para que el frontend pueda consumir el backend
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # en producción deberías restringirlo
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.get("/")
def root():
    return {"message": "Servidor Sudoku activo 🚀"}

@app.get("/sudoku/{size}")
def get_sudoku(size: int):
    if size not in [4, 9, 16]:
        return {"error": "Tamaño no soportado. Usa 4, 9 o 16."}
    board = generate_sudoku(size)
    return {"size": size, "board": board}
