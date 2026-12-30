package inherithence;
class Dad{
	int money=2000;
	void showmoney(){
		System.out.println("Dad has rs."+money);
	
	}
}
class Son extends Dad{
	void usemoney() {
		System.out.println("Son is using the money:");
	}
}
public class Singleinheritance1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s=new Son();
		s.showmoney();
		s.usemoney();
	}

}
