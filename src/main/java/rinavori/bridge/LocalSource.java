package rinavori.bridge;
public class LocalSource implements AudioSource{
    @Override
    public void load(String trackName){
        System.out.println("loading a track locally:"+trackName);
    }
}
