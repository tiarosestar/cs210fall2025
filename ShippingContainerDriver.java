public class ShippingContainerDriver {
    public static void main(String[] args){
        ShippingContainer<Camera> myCamera = new ShippingContainer<>(new Camera(2.4), 5.0);
        ShippingContainer<Drone> myDrone = new ShippingContainer<>(new Drone(6.8), 10.0);
        
        System.out.println(myCamera.getContent().toString());
        System.out.println(myDrone.getContent().toString());
    }
}
