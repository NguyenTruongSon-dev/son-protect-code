public class Bai4 {
    public static void main(String[] args) {
        System.out.println("--- KIEM TRA STUDENT ---");
        Student s1 = new Student("SV01", "Nguyen Van A", "CNTT1");
        System.out.println(s1);

        System.out.println("\n--- KIEM TRA BOOK ---");
        Book b1 = new Book("B01", "Lap trinh Java", "Tac gia X");
        System.out.println(b1);

        System.out.println("\n--- KIEM TRA LIBRARY CARD ---");
        LibraryCard card = new LibraryCard(123456L, "Nguyen Van A", 0);
        System.out.println("Ban đau: " + card);
        card.checkOut(3); // Mượn thêm 3 cuốn
        System.out.println("Sau khi muon: " + card);
    }
}

// 1. Lớp Student
class Student {
    private String stID;
    private String stName;
    private String stClass;

    public Student() {}

    public Student(String stID, String stName, String stClass) {
        this.stID = stID;
        this.stName = stName;
        this.stClass = stClass;
    }

    public Student(Student st) {
        this.stID = st.stID;
        this.stName = st.stName;
        this.stClass = st.stClass;
    }

    public String getStID() { return stID; }
    public String getStName() { return stName; }
    public String getStClass() { return stClass; }

    public void setStID(String id) { this.stID = id; }
    public void setStName(String name) { this.stName = name; }
    public void setStClass(String className) { this.stClass = className; }

    @Override
    public String toString() {
        return "Student[ID=" + stID + ", Name=" + stName + ", Class=" + stClass + "]";
    }
}

// 2. Lớp Book
class Book {
    private String boCode;
    private String boTitle;
    private String boAuthor;

    public Book() {}

    public Book(String boCode, String boTitle, String boAuthor) {
        this.boCode = boCode;
        this.boTitle = boTitle;
        this.boAuthor = boAuthor;
    }

    public Book(Book bo) {
        this.boCode = bo.boCode;
        this.boTitle = bo.boTitle;
        this.boAuthor = bo.boAuthor;
    }

    public String getBoCode() { return boCode; }
    public String getBoTitle() { return boTitle; }
    public String getBoAuthor() { return boAuthor; }

    public void setBoCode(String code) { this.boCode = code; }
    public void setBoTitle(String title) { this.boTitle = title; }
    public void setBoAuthor(String authorname) { this.boAuthor = authorname; }

    @Override
    public String toString() {
        return "Book[Code=" + boCode + ", Title=" + boTitle + ", Author=" + boAuthor + "]";
    }
}

// 3. Lớp LibraryCard
class LibraryCard {
    private long lbCode;
    private String owner;
    private int borrowCount;

    public LibraryCard() {}

    public LibraryCard(long lbCode, String owner, int borrowCount) {
        this.lbCode = lbCode;
        this.owner = owner;
        this.borrowCount = borrowCount;
    }

    public long getLbCode() { return lbCode; }
    public String getOwner() { return owner; }
    public int getBorrowCount() { return borrowCount; }

    public void setLbCode(long code) { this.lbCode = code; }
    public void setOwner(String owner) { this.owner = owner; }

    // Phương thức checkOut để tăng số lượng sách đã mượn
    public void checkOut(int num) {
        this.borrowCount += num;
    }

    @Override
    public String toString() {
        return "LibraryCard[Code=" + lbCode + ", Owner=" + owner + ", Borrowed=" + borrowCount + "]";
    }
}