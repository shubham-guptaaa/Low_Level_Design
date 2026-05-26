
interface TalkableRobot{
    void talk();
}

class Talk implements TalkableRobot{
    @Override
    public void talk(){
        System.out.println("Robot can talk");
    }
}

class NoTalk implements TalkableRobot{
    @Override
    public void talk(){
        System.out.println("Robot cannot talk");
    }
}

interface WalkableRobot{
    void walk();
}

class Walk implements WalkableRobot{
    @Override
    public void walk(){
        System.out.println("Robot can walk");
    }
}

class NoWalk implements WalkableRobot{
    @Override
    public void walk(){
        System.out.println("Robot cannot walk");
    }
}

interface FlyableRobot{
    void fly();
}

class Fly implements FlyableRobot{
    @Override
    public void fly(){
        System.out.println("Robot can fly");
    }
}

class NoFly implements FlyableRobot{
    @Override
    public void fly(){
        System.out.println("Robot cannot fly");
    }
}

abstract class Robot {
    protected WalkableRobot walkBehavior;
    protected TalkableRobot talkBehavior;
    protected FlyableRobot flyBehavior;

    public Robot(WalkableRobot w, TalkableRobot t, FlyableRobot f) {
        this.walkBehavior = w;
        this.talkBehavior = t;
        this.flyBehavior = f;
    }

    public void walk() {
        walkBehavior.walk();
    }

    public void talk() {
        talkBehavior.talk();
    }

    public void fly() {
        flyBehavior.fly();
    }

    public abstract void projection(); // Abstract method for subclasses
}

class CompanionRobot extends  Robot{
    public CompanionRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f){
        super(w,t,f);
    }

    @Override
    public void projection(){
        System.out.println("Companion Robot Projection Method");
    }
}

class WorkingRobot extends Robot{
    public WorkingRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f){
        super(w,t,f);
    }

    @Override
    public void projection(){
        System.out.println("Working Robot Projection Method");
    }
}


class strategyDesignPattern{
    public static void main(String[] args){
        Robot robot1 = new CompanionRobot(new Walk(), new Talk(), new Fly());
        robot1.walk();
        robot1.talk();
        robot1.fly();
        robot1.projection();

        System.out.println("------------------");

        Robot robot2 = new WorkingRobot(new Walk(), new NoTalk(), new NoFly());
        robot2.walk();
        robot2.talk();
        robot2.fly();
        robot2.projection();

    }
}