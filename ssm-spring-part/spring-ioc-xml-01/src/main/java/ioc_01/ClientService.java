package ioc_01;

//通过工厂方法调用对象
public class ClientService {
    private static ClientService clientService = new ClientService();
    private  ClientService(){}

    public static ClientService createInstance(){
        return clientService;
    }
}
