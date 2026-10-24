public class DigitalVideoDisc {
    // Thuộc tính lớp (Class member / static member) để đếm số lượng đĩa đã tạo
    private static int nbDigitalVideoDiscs = 0;

    // Thuộc tính thực thể (Instance members)
    private int id;
    private String title;
    private String category;
    private String director;
    private int length;
    private float cost;

    // Constructor 1: khởi tạo theo title
    public DigitalVideoDisc(String title) {
        this.title = title;
        updateId();
    }

    // Constructor 2: khởi tạo theo category, title, cost
    public DigitalVideoDisc(String category, String title, float cost) {
        this.category = category;
        this.title = title;
        this.cost = cost;
        updateId();
    }

    // Constructor 3: khởi tạo theo director, category, title, cost
    public DigitalVideoDisc(String director, String category, String title, float cost) {
        this.director = director;
        this.category = category;
        this.title = title;
        this.cost = cost;
        updateId();
    }

    // Constructor 4: khởi tạo đầy đủ tất cả thông tin
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        this.title = title;
        this.category = category;
        this.director = director;
        this.length = length;
        this.cost = cost;
        updateId();
    }

    // Hàm cập nhật ID tự động mỗi khi một đối tượng mới được tạo ra
    private void updateId() {
        nbDigitalVideoDiscs++;
        this.id = nbDigitalVideoDiscs;
    }

    // Getters cho tất cả thuộc tính (Encapsulation - Data hiding)
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDirector() {
        return director;
    }

    public int getLength() {
        return length;
    }

    public float getCost() {
        return cost;
    }

    // Setter tạm thời phục vụ cho phần kiểm thử ở Mục 10 (TestPassingParameter)
    public void setTitle(String title) {
        this.title = title;
    }
}