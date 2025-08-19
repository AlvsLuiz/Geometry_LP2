public class Circle {
	private double radius;
	public void setRadius(double radius) {
		this.radius = radius;
	}
	public double getRadius(double radius) {
		return radius;
	}
	public double circleArea(double circleArea) {
		return circleArea = 3.14 * this.radius*this.radius;
	}
	public void printCircle() {
		int radius = (int) this.radius;
		for (int y = -radius; y <= radius; y++) {
            for (int x = -radius; x <= radius; x++) {
                if (x * x + y * y <= radius * radius) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
	}
}