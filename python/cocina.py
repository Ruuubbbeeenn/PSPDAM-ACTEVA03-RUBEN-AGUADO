from pedido import Pedido
from cocinero import Cocinero
import threading

def main():
    log_path = 'log_pedidos.txt'
    # inicializar log
    with open(log_path, 'w', encoding='utf-8') as f:
        f.write('Inicio del registro de pedidos\n')

    pedidos = [
        Pedido(1, 'Paella'),
        Pedido(2, 'Tortilla'),
        Pedido(3, 'Gazpacho'),
        Pedido(4, 'Croquetas'),
        Pedido(5, 'Pulpo'),
        Pedido(6, 'Fabada'),
    ]

    lock = threading.Lock()
    cocineros = []
    num_cocineros = 3

    for i in range(1, num_cocineros + 1):
        c = Cocinero(f'Cocinero-{i}', pedidos, lock, log_path)
        cocineros.append(c)
        c.start()

    for c in cocineros:
        c.join()

    print('Todos los pedidos han sido procesados.')
    with open(log_path, 'a', encoding='utf-8') as f:
        f.write('Todos los pedidos han sido procesados.\n')

if __name__ == '__main__':
    main()
