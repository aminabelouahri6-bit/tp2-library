
	package library;

	import static org.junit.jupiter.api.Assertions.*;

	import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;

	class LibraryTest {

	    private static final String ISBN = "978-0-00-000001-1";
	    private static final LocalDate DAY =
	            LocalDate.of(2026, 10, 1);

	    private Library library;

	    @BeforeEach
	    void setUp() {

	        library = new Library();

	        library.addBook(
	            new Book(ISBN, "Software Engineering", 2016)
	        );

	        library.addCopy(ISBN, "C-001");

	        library.registerMember(
	            new Member("M-01", "First member")
	        );
	    }

	    // Test 1: Lending makes the copy unavailable
	    @Test
	    void lendingMakesTheCopyUnavailable() {

	        Loan loan = library.lend("M-01", "C-001", DAY);

	        assertFalse(library.findCopy("C-001").isAvailable());

	        assertEquals(DAY.plusDays(14), loan.getDueDate());
	    }

	    // Test 2: Returning makes the copy available
	    @Test
	    void returningMakesTheCopyAvailable() {

	        library.lend("M-01", "C-001", DAY);

	        library.returnCopy("C-001", DAY.plusDays(5));

	        assertTrue(library.findCopy("C-001").isAvailable());
	    }

	    // Test 3: Unknown ISBN
	    @Test
	    void unknownISBNIsRejected() {

	        assertThrows(IllegalArgumentException.class, () -> {
	            library.addCopy("UNKNOWN", "C-002");
	        });
	    }

	    // Test 4: Unknown copy number
	    @Test
	    void unknownCopyIsRejected() {

	        assertThrows(IllegalArgumentException.class, () -> {
	            library.findCopy("UNKNOWN");
	        });
	    }

	    // Test 5: Unknown member number
	    @Test
	    void unknownMemberIsRejected() {

	        assertThrows(IllegalArgumentException.class, () -> {
	            library.findMember("UNKNOWN");
	        });
	    }

	    // Test 6: An unavailable copy cannot be lent
	    @Test
	    void unavailableCopyCannotBeLent() {

	        library.lend("M-01", "C-001", DAY);

	        assertThrows(IllegalStateException.class, () -> {
	            library.lend("M-01", "C-001", DAY);
	        });
	    }

	    // Test 7: A member cannot have more than 5 open loans
	    @Test
	    void memberCannotHaveMoreThanFiveLoans() {

	        library.addCopy(ISBN, "C-002");
	        library.addCopy(ISBN, "C-003");
	        library.addCopy(ISBN, "C-004");
	        library.addCopy(ISBN, "C-005");
	        library.addCopy(ISBN, "C-006");

	        library.lend("M-01", "C-001", DAY);
	        library.lend("M-01", "C-002", DAY);
	        library.lend("M-01", "C-003", DAY);
	        library.lend("M-01", "C-004", DAY);
	        library.lend("M-01", "C-005", DAY);

	        assertThrows(IllegalStateException.class, () -> {
	            library.lend("M-01", "C-006", DAY);
	        });
	    }

@Test
void searchByTitleFindsBook() {
    List<Book> result =
            library.searchByTitle("Software");

    assertEquals(1, result.size());
    assertEquals("Software Engineering",
            result.get(0).getTitle());
}

@Test
void searchByTitleIgnoresCase() {
    List<Book> result =
            library.searchByTitle("SOFTWARE");

    assertEquals(1, result.size());
}

	}


