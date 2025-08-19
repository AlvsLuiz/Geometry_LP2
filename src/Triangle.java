public class Triangle {
	private int triangleBase;
	private int triangleHeight;
	public void setBase(int tringleBase) {
		this.triangleBase = tringleBase;
	}
	public int getBase() {
		return triangleBase;
	}
	public void setHeight(int triangleHeight) {
		this.triangleHeight = triangleHeight;
	}
	public int getHeight(int triangleHeight) {
		return triangleHeight;
	}
	public double printArea() {
		double triangleArea = triangleBase * triangleHeight;
		return triangleArea;
	}
	public void printTriangle() {
		for (int i = 0; i<triangleHeight; i++) {
			for(int j = 0; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
