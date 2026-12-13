public class FullTimeStudent extends Student{

    FullTimeStudent(String id, String name, int modulesCompleted, double accountBalance){
        super(id, name, modulesCompleted, accountBalance);

    }

    @Override
     public int calculateCredits(){
        int factor = 30;
        return modulesCompleted * factor;
    }

    @Override
    public double calculateNewBalance(){

        if ( accountBalance < 3000 && calculateCredits() < 50){
            return accountBalance;
        } else if (accountBalance < 3000 && calculateCredits() >= 50) {
            return accountBalance * (1 + 0.08);
        }else{
            return accountBalance * (1 + 0.16);
        }

    }

    @Override
    public String makeReport(){
        return String.format("Full-time student {%n"
                + "id: %s%n"
                + "name: %s%n"
                + "credits: %d%n"
                + "balance: R%.2f%n"
                + "}%n",id,name,calculateCredits(),calculateNewBalance());
    }


}
