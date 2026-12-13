
public class VipMember extends PremiumMember {

    private boolean hasSteamAccess;

    public VipMember(int memberId, String name, String city,
                     double monthlyFee, int lockerNumber,
                     String trainerName, boolean hasSteamAccess) {

        super(memberId, name, city, monthlyFee + 400,
              lockerNumber, trainerName);

        this.hasSteamAccess = hasSteamAccess;
    }

    public boolean getHasSteamAccess() {
        return hasSteamAccess;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee() + 400;
    }

    @Override
    public String billLabel() {
        return "VIP Member: " + getName();
    }

    @Override
    public void showCard() {
        super.showCard();
        System.out.println("Steam Access: " + getHasSteamAccess());
    }
}
