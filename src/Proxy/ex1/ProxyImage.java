package Proxy.ex1;

// 대리인
public class ProxyImage implements Image{
    private RealImage realImage; //사장
    private String fileName;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    //메서드 호출 시 , 사장 호출
    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }

        realImage.display();
    }

    // 부가 기능 제공 - 파일명
    @Override
    public String getFileName() {
        return fileName;
    }
    
    // 파일 확장자 분리
    public String getFileExtension() {
        int lastIndex = fileName.lastIndexOf('.');
        if (lastIndex == -1) {
            return "";
        }
        return fileName.substring(lastIndex + 1);
    }

    
}
