package src.com.extend.Exercise03;

public class Computer {
    private String cpu;//cpu型号
    private int hardDisk;//硬盘容量
    private int memory;//内存容量

    public int getHardDisk() {
        return hardDisk;
    }

    public int getMemory() {
        return memory;
    }

    public String getCpu() {
        return cpu;
    }

    public Computer(String cpu, int hardDisk, int memory) {
        this.cpu = cpu;
        this.hardDisk = hardDisk;
        this.memory = memory;
    }

    public String getDetails(){
        return "CPU=" + cpu + "hardDisk=" + hardDisk + "memory=" + memory;
    }
}
