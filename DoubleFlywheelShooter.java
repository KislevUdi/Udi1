public class DoubleFlywheelShooter extends BaseShooter {
    
    public DoubleFlywheelShooter() {
        System.out.println("DoubleFlywheelShooter constructor called");
    }

    @Override
    public void setVelocityAndAngle(double velocity, double angle) {
        System.out.println("Velocity: " + velocity + ", Angle: " + angle + " class=" + this.getClass().getSimpleName());
    }

}
