class Pedido:
    def __init__(self, id_, nombre):
        self.id = id_
        self.nombre = nombre

    def __str__(self):
        return f"Pedido(id={self.id}, nombre='{self.nombre}')"

    def __repr__(self):
        return self.__str__()
