# Autor: Edison Moyano Teca
# Programa: Colección de Datos (Lista de compras)

def main():
    
    compras = []

    compras.append("Tomate")
    compras.append("Manzana")
    compras.append("Naranja")
    compras.append("Cafe")
    compras.append("Azucar")
    
    # He creado un programa en el que puede crear una lista de comparas y sepuede 
    # suprimir ya sea el número de la posisición del producto que no se desea
    # o el producto en si ya descrito.

    print(compras)
    
    
    compras.remove("Tomate")
    if len(compras) > 3:
       compras.pop(3)
    print(f"De todo el listado comprar unicamente: {compras}")

if __name__ == "__main__":
    main()