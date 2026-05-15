package Proxy.ex1;
//비용이 많이 드는 작업의 결과를 캐싱하는 용도로도 이 패턴 사용 가능
public class Main {
    public static void main(String[] args) {
        ProxyImage image = new ProxyImage("test_image.jpg");
        System.out.println("file name : "+image.getFileName());
        System.out.println("file extension : " + image.getFileExtension());

        image.display(); // 비서를 통해 사장 호출 및 사장 메서드 실행
        image.display();
    }
}
