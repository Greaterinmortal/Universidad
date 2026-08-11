from containerbase import ContainerBase


class BrowserHistory(ContainerBase):
    
    class Node:
        def __init__(self, url, prev=None, next=None):
            self.url = url
            self.prev = prev
            self.next = next

    def __init__(self):
        self.first = None
        self.current = None
        self.tamaño = 0

    def contains(self, url):
        current = self.first
        while current != None:
            if current.url == url:
                return True
            
            current = current.next
        return False

    def visit(self, url):
        nuevo = self.Node(url)
        
        if self.first == None:
            self.first = nuevo
            self.current = nuevo
            self.tamaño += 1
            return

        if self.current.next == None:
            self.current.next = nuevo
            nuevo.prev = self.current
            self.current = nuevo
            self.tamaño += 1
            return
        else:
            auxiliar = self.current.next

            while auxiliar != None:
                self.tamaño -= 1
                auxiliar = auxiliar.next

            self.current.next = nuevo
            nuevo.prev = self.current
            self.current = nuevo
            self.tamaño += 1
            return

    def back(self):
        if self.current == None:
            return False

        if self.current.prev == None:
            return False
        else:
            self.current = self.current.prev
            return True

    def forward(self):
        if self.current == None:
            return False

        if self.current.next == None:
            return False
        else:
            self.current = self.current.next
            return True

    @property
    def current_url(self):
        if self.current == None:
            return None
        else:
            return self.current.url

    @property
    def size(self):
        return self.tamaño
