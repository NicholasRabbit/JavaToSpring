public class ImmutableStringTest {

	public static void main(String[] args) {
		String a = "Hello";
		String b = a + "!";

		System.out.println("a: " + a);
		System.out.println("b: " + b);
		// Do a and b have the same value of reference?
		// They have distinct values. Thus, a is immutable here. 
		System.out.printf("a is 0x%x\n", a.hashCode());
		System.out.printf("b is 0x%x\n", b.hashCode());

		StringBuilder s1 = new StringBuilder("Hello");
		StringBuilder s2 = s1.append("!");
		// Do s1 and s2 have the same value?
		// They have the same values.
		System.out.printf("s1 is 0x%x\n", s1.hashCode());
		System.out.printf("s2 is 0x%x\n", s2.hashCode());


	}


}
