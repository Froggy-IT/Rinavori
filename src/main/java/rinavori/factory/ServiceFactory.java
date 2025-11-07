package rinavori.factory;

public class ServiceFactory {
    public StreamingService getService(String type){
        if(type.equalsIgnoreCase("premium"))return new PremiumService();
        return new FreeService();
    }
}
