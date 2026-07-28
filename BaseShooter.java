public abstract class BaseShooter {

    public BaseShooter() {
    }
    
    abstract public void setVelocityAndAngle(double velocity, double angle);

    public void shoot() {
        System.out.println("Shooting");
    }

    public void stop() {
        System.out.println("Stopping");
    }

    public boolean isReady() {
        return Math.random() < 0.05;
    }

    @Override
    public String toString() {
        return "BaseShooter";
    }
}
