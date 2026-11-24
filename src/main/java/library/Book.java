
	package library;

	import java.util.Objects;

	public class Book {

	    private String ISBN;
	    private String title;
	    private int year;

	    public Book(String ISBN, String title, int year) {
	        this.ISBN = ISBN;
	        this.title = title;
	        this.year = year;
	    }

	    public String getISBN() {
	        return ISBN;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public int getYear() {
	        return year;
	    }

	    @Override
	    public boolean equals(Object obj) {
	        if (this == obj)
	            return true;

	        if (obj == null || getClass() != obj.getClass())
	            return false;

	        Book other = (Book) obj;

	        return Objects.equals(ISBN, other.ISBN);
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(ISBN);
	    }
	}


