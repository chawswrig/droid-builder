public class Droid {

    String name;
    int batteryLevel;

    public Droid(String name, int batteryLevel){
        this.name = name;
        this.batteryLevel = batteryLevel;
    }

    public void completeTask(String task){
        if(this.batteryLevel > 1){
            this.batteryLevel--;
            System.out.println("Currently completing chore: " + task);
        } else {
            System.out.println("Using last remaining strength to plug in charger");
            this.batteryLevel = 100;
        }
        

    }

    public void stateBatteryLevel(){
        System.out.println("Battery level is " + this.batteryLevel + "%");
    }

    public static void main(String[] args){
        Droid droid = new Droid("Chase", 100);
        droid.stateBatteryLevel();
        droid.completeTask("Exist againt my will");
        droid.stateBatteryLevel();

        for (int i = 1; i <= 100; i++){
            droid.completeTask("Exist");
            droid.stateBatteryLevel();
        }
    }
}
