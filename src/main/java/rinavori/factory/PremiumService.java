package rinavori.factory;

public class PremiumService implements StreamingService{
    @Override
    public void play(){
        System.out.println("Premium Service:without ad and you can listen music with high quality.");
    }
}
