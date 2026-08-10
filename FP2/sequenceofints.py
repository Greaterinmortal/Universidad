from containerbase import ContainerBase


class SequenceOfInts(ContainerBase):
    class Node:
        def __init__(self, value, next = None):
            self.value = value # El valor en el nodo.
            self.next = next # El enlace al siguiente nodo.


    def __init__(self):
        self.first = None # El enlace al primer nodo de la lista.
        self.last = None  # Enlace auxiliar al último nodo de la lista
        self.tamaño = 0        # Contador del tamaño de la secuencia


    def add_first(self, data):
        nuevo = self.Node(data)
        if self.first == None:
            self.first = nuevo
            self.last = nuevo
        else:
            nuevo.next = self.first
            self.first = nuevo

        self.tamaño += 1

    def add_last(self, data):
        nuevo = self.Node(data)
        if self.first == None:
            self.first = nuevo
            self.last = nuevo
        else:
            self.last.next = nuevo
            self.last = nuevo

        self.tamaño += 1

    def add_at(self, data, pos):
        if pos <= 0:
            self.add_first(data)
        elif pos > self.tamaño - 1:
            self.add_last(data)
        else:
            nuevo = self.Node(data)
            current = self.first
            i = 0
            while i < pos - 1:
                current = current.next
                i +=1
            nuevo.next = current.next
            current.next = nuevo

            self.tamaño += 1

    @property
    def size(self):
        return self.tamaño

    @size.setter
    def size(self, new_size):
        current = self.first
        i = 0

        if new_size >= 0 and new_size < self.tamaño:
            if new_size == 0:
                self.first = None
                self.last = None
                self.tamaño = 0
            else:
                while i < new_size - 1:
                    current = current.next
                    i += 1
                    
                self.last = current
                self.last.next = None
                self.tamaño = new_size

    def __iter__(self):
        current = self.first

        while current != None:
            yield current.value
            current = current.next

    def start_with(self, numeros):
        current = self.first

        if numeros == []:
            return True

        for numero in numeros:
            if current == None:
                return False
            elif current.value != numero:
                return False
            
            current = current.next
        return True
