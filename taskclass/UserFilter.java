package taskclass;

public interface UserFilter {
    User[] filterUser(User[] users);
}

class EcoUserFilter implements UserFilter {
    private int maxIntake;

    public EcoUserFilter(int maxIntake) {
        this.maxIntake = maxIntake;
    }

    @Override
    public User[] filterUser(User[] users) {
        int ecoUserIndex = 0;
        User[] ecoUser = new User[users.length];
        for (User user : users) {
            if (maxIntake > (user.getWaterCountDay() + user.getWaterCountNight()) &&
                    maxIntake > user.getGasCount() &&
                    maxIntake > (user.getElectroCountDay() + user.getElectroCountNight())) {
                ecoUser[ecoUserIndex++] = user;
            }
        }
        return ecoUser;
    }
}
