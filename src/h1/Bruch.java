package h1;

public class Bruch {

	int zaehler;
	int nenner;
	
public Bruch(int zaehler, int nenner) {
	if (nenner == 0) {
		throw new IllegalArgumentException("Der Nenner darf nicht 0 sein");
	} else {
		this.nenner = nenner;
		this.zaehler = zaehler;
		shorten();
		
	}
}

private int ggT(int x, int y) {
	x = Math.abs(x);
	y = Math.abs(y);
	while (y!= 0) {
		int r1 = x%y;
		x = y;
		y = r1;	
	}
return x;
}


public void shorten() {
	if (this.zaehler == 0) {
		this.nenner = 1;
		return;
		
	}
	int kuerzer= ggT(this.zaehler, this.nenner);
	this.zaehler = this.zaehler/kuerzer;
	this.nenner = this.nenner/kuerzer;
	
	if(this.nenner <0) {
		this.zaehler = -this.zaehler;
		this.nenner = -this.nenner;
	}
	
	
}

public boolean hasSameValueAs(Bruch b) {
	return this.zaehler ==b.zaehler && this.nenner ==b.nenner;
}

public String toString() {
    return this.zaehler + "/" + this.nenner;
}

}
