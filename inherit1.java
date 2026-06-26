class Animal{
    private int age;
    private String name;
    
    public Animal(String name , int age){
        this.name=name;
        this.age = age;
        
    }
    
    public int getage(){return age;}
    
    public String getname(){return name;}
    
    public void makesound(){
        System.out.println("sounds....");
    }

}



    class dog extends Animal{
    private String breed;
    
    public dog(String name , int age , String breed){
        super(name , age);
        this.breed = breed;
        
        
    }
    @Override
    public void makesound(){
        System.out.println("woof...barking");
    }
    }
    
    
    class cat extends Animal{
    private boolean isIndoor;
    
    public cat(String name , int age , boolean isIndoor){
        super(name , age);
        this.isIndoor = isindoor;
        
        
    }
    @Override
    public void makesound(){
        System.out.println("meow...meowing");
    }
    }
    
public class inherit1{
    public static void main(String[] args){
        dog d = new dog("mark" , 2 , "magrin");
        cat c = new cat("pinky" , 1 , true);
        
        System.out.println(c.getname());
        System.out.println(d.getname());
        
        System.out.println(c.getage());
        System.out.println(d.getage());
        
        System.out.println(c.makesound());

    



        
    }
}

