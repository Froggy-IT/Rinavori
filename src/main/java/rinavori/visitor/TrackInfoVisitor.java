package rinavori.visitor;
import rinavori.music.Track;
import rinavori.music.Playlist;
public class TrackInfoVisitor implements MusicVisitor{
    @Override
    public void visitTrack(Track track){
        System.out.println("play" + track.getTitle() + " — " + track.getArtist());
    }
    @Override
    public void visitPlaylist(Playlist playlist){
        System.out.println("Playlist:" + playlist.getName());
        playlist.getTracks().forEach(this::visitTrack);
    }
}
