package business;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

import business.Stadt.Stadtfuehrung;

class StadtfuehrungTest {

//	@Test
//	void test() {
//		fail("Not yet implemented");
//	}

	@Test
	void test1() {

		Stadtfuehrung stadtfuehrung = new Stadtfuehrung("Neustadt", 22, "Gang Am Fluss ", 16,
				new String[] { "20251215", "20251216", "20261222" });
		BooleanSupplier br = () -> stadtfuehrung.getTitel().equals("Neustadt");
		assertTrue(br);
	}

	@Test
	void test2() {
		assertThrows(IllegalArgumentException.class,
				() -> new Stadtfuehrung("Neustadt", 22, "Gang Am Fluss", 16, null));
	}

}