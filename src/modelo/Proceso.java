package modelo;

public class Proceso {
    private String etiqueta;
    private int burstTime;
    private int arrivalTime;
    private int queue;
    private int priority;

    private int remainingTime;
    private int waitingTime = 0;
    private int completionTime = -1;
    private int responseTime = -1;
    private int turnaroundTime = 0;

    public Proceso(String etiqueta, int burstTime, int arrivalTime, int queue, int priority) {
        this.etiqueta = etiqueta;
        this.burstTime = burstTime;
        this.arrivalTime = arrivalTime;
        this.queue = queue;
        this.priority = priority;
        this.remainingTime = burstTime;
    }

    public String getEtiqueta() { return etiqueta; }
    public int getBurstTime() { return burstTime; }
    public int getArrivalTime() { return arrivalTime; }
    public int getQueue() { return queue; }
    public int getPriority() { return priority; }

    public int getRemainingTime() { return remainingTime; }
    public void setRemainingTime(int t) { remainingTime = t; }

    public int getWaitingTime() { return waitingTime; }
    public void setWaitingTime(int t) { waitingTime = t; }

    public int getCompletionTime() { return completionTime; }
    public void setCompletionTime(int t) { completionTime = t; }

    public int getResponseTime() { return responseTime; }
    public void setResponseTime(int t) { responseTime = t; }

    public int getTurnaroundTime() { return turnaroundTime; }
    public void setTurnaroundTime(int t) { turnaroundTime = t; }

    @Override
    public String toString() {
        return String.format("%s; BT=%d; AT=%d; Q=%d; Pr=%d; WT=%d; CT=%d; RT=%d; TAT=%d",
                etiqueta, burstTime, arrivalTime, queue, priority,
                waitingTime, completionTime, responseTime, turnaroundTime);
    }
}