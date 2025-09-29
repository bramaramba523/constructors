package NewPack;

public class studentconstructor {
int id;
String name;
public studentconstructor(int i, String n)// parameterized constructor
{
	id=i;
	name=n;

}
void display()
{
	System.out.println(id+""+name);
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
studentconstructor sc=new studentconstructor(101,"kumar");
studentconstructor sc=new studentconstructor(101,"kanaya");
studentconstructor sc=new studentconstructor(101,"amma");
	}

}
