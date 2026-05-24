class Mammals{
    void mam(){
        System.out.println("inside mammals class");
    }
}

class Lion extends Mammals{
    void roar(){
        System.out.println("inside lion class");
    }
}

class Human extends Mammals{
    void hum(){
        System.out.println("inside human class");
    }
}
class Main{
    public static void main(String args[]){
        Lion obj= new Lion();
        //obj.hum();
        obj.roar();
        obj.mam();
    }
}