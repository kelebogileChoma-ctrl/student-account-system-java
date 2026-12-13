public class PartTimeStudent extends Student{

    PartTimeStudent(String id, String name, int modulesCompleted, double accountBalance){
        super(id, name, modulesCompleted, accountBalance);
    }

    @Override
    public int calculateCredits(){
        int factor = 15;
        return modulesCompleted * factor;
    }

    @Override
    public double calculateNewBalance(){
        if ( accountBalance < 5000 && calculateCredits() < 100){
            return accountBalance;
        } else if (accountBalance < 5000 && calculateCredits() >= 100) {
            return accountBalance * (1 + 0.05);
        }else{
            return accountBalance * (1 + 0.10);
        }
    }

    @Override
    public String makeReport(){
        return String.format("Part-time student {%n"
                + "id: %s%n"
                + "name: %s%n"
                + "credits: %d%n"
                + "balance: R%.2f%n"
                + "}%n",id,name,calculateCredits(),calculateNewBalance());
    }

}
