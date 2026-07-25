public class ShooterSubsystem {

    BaseShooter shooter;

    public ShooterSubsystem() {
        this.shooter = new DoubleFlywheelShooter();
    }

    public double[] getVelocityAndAngle() {
        return new double[]{Math.random() * 10 + 5, Math.random() * 30 + 35};
    }

    public void shoot() {
        double[] velocityAndAngle = getVelocityAndAngle();
        shooter.setVelocityAndAngle(velocityAndAngle[0], velocityAndAngle[1]);
        while(!shooter.isReady()) {
            System.out.println("Shooter is not ready, waiting...");
            try {
                Thread.sleep(100); // Wait for 1 second before checking again
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        shooter.shoot();
        try {
            Thread.sleep(1000); // Wait for 1 second before checking again
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        shooter.stop();    
    }

    public static void main(String[] args) {    
        ShooterSubsystem subsystem = new ShooterSubsystem();
        subsystem.shoot();    
    }
}
