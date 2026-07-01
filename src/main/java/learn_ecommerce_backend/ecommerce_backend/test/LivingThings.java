package learn_ecommerce_backend.ecommerce_backend.test;

public interface LivingThings {

    public boolean canFly();

    default boolean canBreath(){
        return true;
    }
}
