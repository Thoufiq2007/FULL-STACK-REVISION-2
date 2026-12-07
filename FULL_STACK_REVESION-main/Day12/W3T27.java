class W3T27 {

    static class Book {
        private String title;
        private String author;
        private boolean available;

        Book(String title, String author) {
            this.title = title;
            this.author = author;
            this.available = true;
        }

        public boolean isAvailable() {
            return available;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }

        public String getTitle() {
            return title;
        }

        public void displayBook() {
            System.out.println("Book Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Available: " + available);
        }
    }

    static class Member {
        private String name;

        Member(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class Library {

        void borrowBook(Book book, Member member) {
            if (book.isAvailable()) {
                book.setAvailable(false);
                System.out.println(member.getName() + " borrowed " + book.getTitle());
            } else {
                System.out.println("Book is already issued!");
            }
        }

        void returnBook(Book book, Member member) {
            if (!book.isAvailable()) {
                book.setAvailable(true);
                System.out.println(member.getName() + " returned " + book.getTitle());
            } else {
                System.out.println("Book is already available!");
            }
        }
    }

    public static void main(String[] args) {

        Book b = new Book("Java Programming", "James Gosling");

        Member m1 = new Member("Thoufiq");
        Member m2 = new Member("Rahul");

        Library library = new Library();

        b.displayBook();

        library.borrowBook(b, m1);
        library.borrowBook(b, m2);

        library.returnBook(b, m1);

        library.borrowBook(b, m2);

        b.displayBook();
    }
}