abstract class vehicle{
    private String make;
    private int year;
    private String model;
    
    public vehicle(int year , String make , String model){
        this.year =year;
        this.make =make;
        this.model =model;
    }
    
    public abstract void drive();
}


class car extends vehicle{
    private int numdoors;
    
    public car(int year, String make , String model , int numdoors){
        super(year , make , model);
        this.numdoors =numdoors;
        
    }
    
    @Override
    public void drive(){
        System.out.println("driving car.....");
    }
    
    public int getnumdoor(){return numdoors;}
}

class truck extends vehicle{
    private int payloadcapacity;
    
    public truck(int year, String make , String model , int payloadcapacity){
        super(year , make , model);
        this.payloadcapacity =payloadcapacity;
        
    }
    
    @Override
    public void drive(){
        System.out.println("driving truck.....");
    }
    
    public int payloadcapacity(){return payloadcapacity;}
}

public class polymorphism1{
    public static void main(String[] args){
        vehicle c = new car(2008 , "f-150" , "toyota" , 4);
        vehicle t = new truck(2012 , "cammery" , "Ford" , 140);
        
        c.drive();
        t.drive();
        
        

        
    
    }
}

