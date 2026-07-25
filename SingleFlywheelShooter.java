public class SingleFlywheelShooter extends BaseShooter {
    
    public SingleFlywheelShooter() {
        System.out.println("SingleFlywheelShooter constructor called");
    }

    @Override
    public void setVelocityAndAngle(double velocity, double angle) {
        System.out.println("Velocity: " + velocity + ", Angle: " + angle + " class=" + this.getClass().getSimpleName());
    }

}
