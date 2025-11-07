package rinavori.strategy;
import rinavori.music.Playlist;
import java.util.Collections;
public class ShufflePlay implements PlayStrategy{
    @Override
    public void play(Playlist playlist){
        Collections.shuffle(playlist.getTracks());
        playlist.getTracks().forEach(track ->
                System.out.println("random" + track.getTitle()));
    }
}
