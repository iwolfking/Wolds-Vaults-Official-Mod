package xyz.iwolfking.woldsvaults.api.lib;

import xyz.iwolfking.vhapi.api.datagen.gen.AbstractLootTableProvider;

@FunctionalInterface
public interface LeveledPoolConfigurer {
    void configure(AbstractLootTableProvider.PoolBuilder pool, int level);
}
