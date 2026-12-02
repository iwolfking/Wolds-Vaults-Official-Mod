package xyz.iwolfking.woldsvaults.client.events;

import iskallia.vault.core.vault.ClientVaults;
import iskallia.vault.init.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.client.init.ModOptions;
import xyz.iwolfking.woldsvaults.config.forge.WoldsVaultsConfig;
import xyz.iwolfking.woldsvaults.client.events.music.VaultMusic;

@Mod.EventBusSubscriber(modid = WoldsVaults.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class MusicEvents {

    private static boolean isPlayingVaultMusic = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        var manager = mc.getMusicManager();
        var soundManager = mc.getSoundManager();

        boolean shouldPlay = shouldPlayVaultMusic();

        if (shouldPlay && !isPlayingVaultMusic) {
            manager.stopPlaying();
            manager.startPlaying(VaultMusic.VAULT_LOOP(getVaultTrack()));
            isPlayingVaultMusic = true;
        } else if (!shouldPlay && isPlayingVaultMusic) {
            manager.stopPlaying();
            soundManager.stop(null, net.minecraft.sounds.SoundSource.MUSIC);
            isPlayingVaultMusic = false;
        }
    }

    private static SoundEvent getVaultTrack() {
        return ModSounds.VAULT_AMBIENT_LOOP;
    }

    private static boolean shouldPlayVaultMusic() {
        return ModOptions.PLAY_VAULT_MUSIC.getValue() && ClientVaults.getActive().isPresent();
    }
}
