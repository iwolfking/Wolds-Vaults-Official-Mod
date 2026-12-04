package xyz.iwolfking.woldsvaults.events;

public enum WoldActiveFlags {
    IS_REAVING_ATTACKING,
    IS_ECHOING_ATTACKING,
    IS_USING_SAFER_SPACE,
    IS_UNLUCKY_ATTACK,
    IS_FANG_ATTACKING,
    IS_PROC_FANG_ATTACKING,
    IS_NO_KNOCKBACK_DAMAGE,
    FIRE_ELEMENT_ATTACK,
    ICE_ELEMENT_ATTACK,
    POISON_ELEMENT_ATTACK,
    LIGHTNING_ELEMENT_ATTACK,
    IS_AOE2_ATTACK,
    IS_TRUE_DAMAGE,
    IS_SCEPTER_CAST_ATTACKING,
    IS_DERIVED_ATTACKING,
    IS_LIGHTNING_FIEND_ATTACKING,
    IS_LIGHTNING_CHAINING,
    IS_MELEE_ATTACKING,
    IS_EXPLOSION_ATTACKING,
    IS_LIGHTNING_ATTACKING;

    private final ThreadLocal<Integer> activeReferences = ThreadLocal.withInitial(() -> 0);

    public boolean isSet() {
        return this.activeReferences.get() > 0;
    }

    public synchronized void runIfNotSet(Runnable run) {
        if (!this.isSet()) {
            this.push();

            try {
                run.run();
            } finally {
                this.pop();
            }
        }
    }

    public synchronized void runWithFlag(Runnable run) {
        this.push();
        try {
            run.run();
        } finally {
            this.pop();
        }
    }

    public synchronized void maybeRunWithFlag(boolean bool, Runnable run) {
        if(bool)
            this.runWithFlag(run);
        else
            run.run();
    }

    public synchronized void push() {
        this.activeReferences.set(this.activeReferences.get() + 1);
    }
    public synchronized void pop() {
        this.activeReferences.set(this.activeReferences.get() - 1);
    }

    public synchronized void trySet(boolean goalState) {
        if(goalState)
            this.tryPush();
        else
            this.tryPop();
    }

    public synchronized boolean tryPush() {
        if (this.isSet())
            return false;
        this.push();
        return true;
    }

    public synchronized boolean tryPop() {
        if (!this.isSet())
            return false;
        this.pop();
        return true;
    }
}