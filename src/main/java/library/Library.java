
	package library;

	import java.time.LocalDate;
	import java.util.ArrayList;
	import java.util.HashMap;
	import java.util.Map;
	import java.util.ArrayList;
	import java.util.List;
	public class Library {

	    private Map<String, Book> books;
	    private Map<String, Copy> copies;
	    private Map<String, Member> members;
	    private ArrayList<Loan> loans;

	    // Constructor
	    public Library() {
	        books = new HashMap<>();
	        copies = new HashMap<>();
	        members = new HashMap<>();
	        loans = new ArrayList<>();
	    }

	    // Add a book
	    public void addBook(Book book) {
	        books.put(book.getISBN(), book);
	    }

	    // Add a copy of a book
	    public void addCopy(String ISBN, String inventoryNumber) {

	        Book book = books.get(ISBN);

	        if (book == null) {
	            throw new IllegalArgumentException("Unknown ISBN");
	        }

	        if (copies.containsKey(inventoryNumber)) {
	            throw new IllegalArgumentException("Unknown or duplicate copy number");
	        }

	        Copy copy = new Copy(inventoryNumber, book);
	        copies.put(inventoryNumber, copy);
	    }

	    // Register a member
	    public void registerMember(Member member) {
	        members.put(member.getNumber(), member);
	    }

	    // Find a copy
	    public Copy findCopy(String inventoryNumber) {

	        Copy copy = copies.get(inventoryNumber);

	        if (copy == null) {
	            throw new IllegalArgumentException("Unknown copy number");
	        }

	        return copy;
	    }

	    // Find a member
	    public Member findMember(String memberNumber) {

	        Member member = members.get(memberNumber);

	        if (member == null) {
	            throw new IllegalArgumentException("Unknown member number");
	        }

	        return member;
	    }

	    // Lend a copy
	    public Loan lend(String memberNumber,
	                     String inventoryNumber,
	                     LocalDate today) {

	        Member member = findMember(memberNumber);
	        Copy copy = findCopy(inventoryNumber);

	        if (!copy.isAvailable()) {
	            throw new IllegalStateException("Copy is not available");
	        }

	        int count = 0;

	        for (Loan loan : loans) {
	            if (loan.isOpen()
	                    && loan.getMember().getNumber().equals(memberNumber)) {
	                count++;
	            }
	        }

	        if (count >= 5) {
	            throw new IllegalStateException("Member has 5 active loans");
	        }

	        Loan loan = new Loan(member, copy, today);

	        loans.add(loan);
	        copy.setAvailable(false);

	        return loan;
	    }

	    // Return a copy
	    public Loan returnCopy(String inventoryNumber, LocalDate today) {

	        Copy copy = findCopy(inventoryNumber);

	        if (copy.isAvailable()) {
	            throw new IllegalStateException("Copy is already available");
	        }

	        for (Loan loan : loans) {

	            if (loan.getCopy().getInventoryNumber().equals(inventoryNumber)
	                    && loan.isOpen()) {

	                loan.setReturnDate(today);
	                copy.setAvailable(true);

	                return loan;
	            }
	        }

	        throw new IllegalStateException("No active loan found");
	    }

public List<Book> searchByTitle(String keyword) {
    List<Book> result = new ArrayList<>();

    for (Book book : books.values()) {
        if (book.getTitle().toLowerCase()
                .contains(keyword.toLowerCase())) {
            result.add(book);
        }
    }

    return result;
}

	}


