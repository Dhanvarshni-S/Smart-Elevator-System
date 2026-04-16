class ElevatorSystem{
    private int currentfloor=0;
    public synchronized void moveElevator(String ThreadName,int TargetFloor){
        System.out.println(ThreadName+"requesting elevator to "+TargetFloor);
        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e){
            System.out.println(ThreadName+" interrupted the execution!");
        }
        currentfloor=TargetFloor;
        System.out.println("Elevator moved to "+currentfloor);
    }
}
class FloorRequestThread extends Thread{
    ElevatorSystem elevator;
    FloorRequestThread(ElevatorSystem elevator){
        this.elevator=elevator;
        setName("FloorRequestThread");
    }
    public void run(){
        elevator.moveElevator(getName(),3);
    }
}
class ElevatorMovementThread extends Thread{
    ElevatorSystem elevator;
      ElevatorMovementThread(ElevatorSystem elevator){
        this.elevator=elevator;
        setName("ElevatorMovementThread");
      } 
      public void run(){
          elevator.moveElevator(getName(),7);
      }   
}
class DoorControlThread extends Thread{
    ElevatorSystem elevator;
    DoorControlThread(ElevatorSystem elevator){
        this.elevator=elevator;
        setName("DoorControlThread");
    }
    public void run(){
        System.out.println(getName()+"Door is opening!");
        try{
            Thread.sleep(1500);
        }
        catch(InterruptedException e){
            System.out.println(getName()+"is interrupted!");
        }
        System.out.println(getName()+"Door is closing!");
    }
}
class MaintenanceMonitorThread extends Thread{
    ElevatorSystem elevator;
    MaintenanceMonitorThread(ElevatorSystem elevator){
        this.elevator=elevator;
        setName("DoorControlThread");
    }
    public void run(){
        System.out.println(getName()+"Checking elevator safety systems!");
    }
}
public class SmartElevatorSimulation{
    public static void main(String[] args) {
        ElevatorSystem elevator=new ElevatorSystem();
        FloorRequestThread t1=new FloorRequestThread(elevator);
        ElevatorMovementThread t2=new ElevatorMovementThread(elevator);
        DoorControlThread t3=new DoorControlThread(elevator);
        MaintenanceMonitorThread t4=new MaintenanceMonitorThread(elevator);
        t1.setPriority(Thread.NORM_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t3.setPriority(Thread.NORM_PRIORITY);
        t4.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
