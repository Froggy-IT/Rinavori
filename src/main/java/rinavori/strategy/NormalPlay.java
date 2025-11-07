package rinavori.strategy;
import rinavori.music.Playlist;
public class NormalPlay implements PlayStrategy{
    @Override
    public void play(Playlist playlist){
        playlist.getTracks().forEach(track ->
                System.out.println("playing" + track.getTitle()));
    }
}
