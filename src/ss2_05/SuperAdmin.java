package ss2_05;

public class SuperAdmin implements AdminActions, UserActions{

    @Override
    public void logActivity(String activity){
        AdminActions.super.logActivity(activity);
    }
}
