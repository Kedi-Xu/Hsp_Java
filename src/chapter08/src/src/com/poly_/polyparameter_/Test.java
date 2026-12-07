package src.com.poly_.polyparameter_;

public class Test {
    public static void main(String[] args){
        Worker tom = new Worker("Tom", 2900);
        Manager kate = new Manager("Kate", 10000, 5000);
        Test test = new Test();
        test.showEmpAnnual(tom);
        test.showEmpAnnual(kate);
        test.testWork(tom);
        test.testWork(kate);

    }
        public void showEmpAnnual(Employee e){
        System.out.println(e.getAnnual());
        }

        public void testWork(Employee e){
        if(e instanceof Worker){
            ((Worker) e).work();
        }else if(e instanceof Manager){
            ((Manager)e).manage();
        }else{
            System.out.println("不做处理");
        }
        }

}
