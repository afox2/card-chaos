public class Enemy extends Player{
    public Enemy(String name, int health) {
        super(name, health, new Deck(10));
        
    }

    Enemy(String name, int health, Deck deck) {
        super(name, health, deck);
    }

    public void useCard(Card card, Player player){
        spendEnergy(card.getEnergyCost());
        if(card.getType().equals(Card.Type.Damage)){
            attackAnimation();
            player.takeDamage(card.getPower()); //for now assume all damage is physical
            player.delayDamageAnimation(this);
        }
        else if(card.getType().equals(Card.Type.Health)){
            heal(card.getPower());
        }
        else if(card.getType().equals(Card.Type.Block)){
            addShield(card.getPower());
        }
    }
}
