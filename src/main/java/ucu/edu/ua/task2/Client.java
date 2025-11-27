package ucu.edu.ua.task2;

class Client {
    private static int counter = 0;
    private int id;
    private String name;
    private int age;
    private Gender sex;

    public Client(String name, int age, Gender sex) {
        this.id = counter++;
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public int getId() {
        
        return id; 
    }
    
    public String getName() {
        
        return name; 
    }

    public int getAge() {
         return age;
    }

    public Gender getSex() {
         return sex; 
    }
}