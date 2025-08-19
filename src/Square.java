public class Square {

	private int squareEdge;
	
	
	public void setSquareEdge(int squareEdge) {
		this.squareEdge = squareEdge;
	}
	public int getSquareEdge() {
		return squareEdge;
	}
	public int calculateArea(int squareArea) {
		return squareArea = squareEdge * squareEdge;
	}
	
	public void printSquare() {
		for(int i = 0; i<squareEdge; i++) {
			for(int j = 0; j<squareEdge; j++) {
				System.out.print(" * ");
			}
			System.out.println(" ");
		}
	}
	
	
}
