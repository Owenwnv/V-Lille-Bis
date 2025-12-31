package source.accessory;

import source.rentable.Rentable;

/**
 * Décorateur abstrait pour ajouter dynamiquement des accessoires
 * (panier, porte-bagages, etc.) à un objet louable.
 * <p>
 * Toutes les opérations sont déléguées à l'objet décoré, à l'exception
 * du calcul de prix qui est enrichi par {@link #extraPrice()}.
 */
public abstract class AccessoryDecorator implements Rentable {

    protected final Rentable odecorated;

    /**
     * Crée un nouveau décorateur d'accessoire autour d'un objet louable existant.
     *
     * @param odecorated l'objet à décorer (vélo avec ou sans autres accessoires)
     */
    protected AccessoryDecorator(Rentable odecorated){
        this.odecorated = odecorated;
    }

    @Override
    public String getId(){
        return odecorated.getId();
    }

    @Override
    public String getDescription() {
        return odecorated.getDescription();
    }

    @Override
    public boolean isRented(){
        return odecorated.isRented();
    }

    @Override
    public void setRented(boolean r){
        odecorated.setRented(r);
    }

    @Override
    public double getPrice() {
        return odecorated.getPrice() + extraPrice();
    }

    @Override
    public boolean isAvailableForRent() {
        return odecorated.isAvailableForRent();
    }

    @Override
    public void onRented() {
        odecorated.onRented();
    }

    @Override
    public void onStolen() {
        odecorated.onStolen();
    }

    /**
     * Propage l'écoulement d'un intervalle de temps à l'objet décoré.
     * <p>
     * Cette méthode permet de conserver le comportement métier d'origine
     * (usure, réparation, etc.) malgré la décoration.
     */
    public void onTimeIntervalPassed() {
        odecorated.onTimeIntervalPassed();
    }

    /**
     * Retourne le surcoût ajouté par cet accessoire au prix de l'objet décoré.
     *
     * @return le montant supplémentaire à ajouter au prix de base
     */
    protected abstract double extraPrice();
}
