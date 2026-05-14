package adapter.ex2;

 class USB {
    void connectWithUsbCable(String data) {
        System.out.println("Display via USB : "+data);
    }
}

 class HBMI {
    void connectionHdmiCable(int resolution) {
        System.out.println("Displaying via HDMI with resolution : "+resolution);
    }
}

class VGA {
    void connectWithVgaCable(boolean highQuality) {
        System.out.println(
                "Displaying via VGA with high quality: " + highQuality
        );

    }
}
