from containerbase import ContainerBase


class Song:
    def __init__(self, title, artist, duration):
        self.title = title
        self.artist = artist
        self.duration = duration

    def __str__(self):
        return f"{self.title} - {self.artist}: {self.duration} s"


class Playlist(ContainerBase):

    
    class Node:
        def __init__(self, value, next=None):
            self.value = value
            self.next = next

    def __init__(self):
        self.first = None
        self.last = None
        self.tiempo_total = 0        

    def add_song(self, song):
        nuevo = self.Node(song)
        if self.first == None:
            self.first = nuevo
            self.last = nuevo
        else:
            self.last.next = nuevo
            self.last = nuevo

    def get_song(self, position):
        current = self.first
        
        if current == None:
            return None

        i = 0
        while current != None:
            if i == position:
                return current.value
            
            current = current.next
            i += 1
        return None

    def play_song(self, position):
        current = self.first
        anterior = None
        
        if current == None:
            return None
        
        i = 0
        while current != None:
            if i == position:
                if current == self.first:
                    self.first = current.next
                else:
                    anterior.next = current.next

                if current == self.last:
                    self.last = anterior

                
                self.tiempo_total += current.value.duration
                return current.value
            
            anterior = current
            current = current.next
            i += 1
        
        return None

    @property
    def duration_left(self):
        current = self.first
        i = 0
        
        while current != None:
            i += current.value.duration
            current = current.next
        
        return i

    @property
    def duration_played(self):
        return self.tiempo_total
