from sequenceofints import SequenceOfInts


sequence = SequenceOfInts()
# DESCOMENTE LO QUE LE INTERESE
#------------------------------
# Añadir elementos al principio y al final
sequence.add_first(20)
sequence.add_first(10)
sequence.add_last(40)
#
print("Secuencia inicial:", sequence) # |->10->20->40->None
print("Tamaño:", sequence.size) # 3
#
## Insertar 30 en la posición 2
sequence.add_at(30, 2)
print("Después de add_at(30, 2):", sequence) # |->10->20->30->40->None
#
## Una posición negativa provoca la inserción al principio
sequence.add_at(5, -3)
#
print("Después de add_at(5, -3):", sequence) # |->5->10->20->30->40->None
#
## Una posición superior al tamaño provoca la inserción al final
sequence.add_at(50, 100)
#
print("Después de add_at(50, 100):", sequence) # |->5->10->20->30->40->50->None
print("Tamaño actual:", sequence.size) # 6
#
## Comprobar el principio de la secuencia
print(sequence.start_with([5, 10, 20])) # True
print(sequence.start_with([5, 20])) # False
print(sequence.start_with([])) # True
print(sequence.start_with([5, 10, 20, 30, 40, 50, 60])) # False
#
## Recortar la secuencia
sequence.size = 3
#
print("Después de establecer size = 3:", sequence) # |->5->10->20->None
print("Nuevo tamaño:", sequence.size) # 3
# Recorrerla mediante el generador
print("Mostrado mediante generador:")
for number in sequence:
    print("Elemento:", number)
