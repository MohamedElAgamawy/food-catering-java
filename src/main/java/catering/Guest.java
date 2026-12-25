package catering;

/** Guests get 20% off. */
public final class Guest extends Customer {
    @Override
    protected double discount() {
        return 0.20;
    }
}
