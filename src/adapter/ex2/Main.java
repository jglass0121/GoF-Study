package adapter.ex2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        USB usb = new USB();
        HBMI hbmi = new HBMI();
        VGA vga = new VGA();
        List<DisplayAdapter> adapters = new ArrayList<>();
        adapters.add(new USBAdapter(usb, "Video data"));
        adapters.add(new HDMIAdapter(hbmi, 1000));
        adapters.add(new VGAAdapter(vga, true));

        for (DisplayAdapter adapter : adapters) {
            adapter.display();
        }
    }
}
