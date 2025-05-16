public class Item {
    private String name;
    private String description;
    private String effect; // e.g., heal, unlock
    private int weight;
    private long cooldownMillis;
    private long lastUsed = 0;

    public Item(String name, String description, String effect, int weight, long cooldownMillis) {
        this.name = name;
        this.description = description;
        this.effect = effect;
        this.weight = weight;
        this.cooldownMillis = cooldownMillis;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getEffect() {
        return effect;
    }

    public int getWeight() {
        return weight;
    }

    public long getCooldownMillis() {
        return cooldownMillis;
    }

    public boolean canUse() {
        return (System.currentTimeMillis() - lastUsed) >= cooldownMillis;
    }

    public void applyEffect(Player player) {
        if (!canUse()) {
            System.out.println("This item is still on cooldown.");
            return;
        }
        switch (effect.toLowerCase()) {
            case "heal":
                int healAmount = 20;
                player.modifyHealth(healAmount);
                System.out.println("You feel rejuvenated! Health increased by " + healAmount + ".");
                break;
            case "unlock":
                System.out.println("This item might unlock something important...");
                break;
            default:
                System.out.println("The item doesn't seem to do anything special.");
        }
        lastUsed = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return name + ": " + description + " (Effect: " + effect + ", Weight: " + weight + ")";
    }
}
