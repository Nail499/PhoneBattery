public class Battery {
    public static void main(String[] args) {
        int battery = 100;

        while(battery > 0){
            System.out.println("Battery Level: " + battery);
            battery-=10;
        }
        System.out.println("Telefon sondu.Zehmet olmasa enerji yigin.");
    }
}
