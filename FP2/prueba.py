from playlist import Playlist
from playlist import Song
s1 = Song("Numb", "Linkin Park", 185)
s2 = Song("Bohemian Rhapsody", "Queen", 354)
s3 = Song("Billie Jean", "Michael Jackson", 294)
pl = Playlist()
pl.add_song(s1)
pl.add_song(s2)
pl.add_song(s3)
print(pl)
# ➡[Numb - Linkin Park: 185 s]->[Bohemian Rhapsody - Queen: 354 s]->...
# [Billie Jean - Michael Jackson: 294 s]⬅->None
print(pl.get_song(1))
# Bohemian Rhapsody - Queen: 354 s
print(pl.duration_left)
# 833
print(pl)
# ➡[Numb - Linkin Park: 185 s]->[Bohemian Rhapsody - Queen: 354 s]->...
# [Billie Jean - Michael Jackson: 294 s]⬅->None
print(pl.play_song(2))
# Billie Jean - Michael Jackson: 294 s
print(pl.play_song(0))
# Numb - Linkin Park: 185 s]
print(pl.duration_left)
# 354
print(pl.duration_played)
# 479