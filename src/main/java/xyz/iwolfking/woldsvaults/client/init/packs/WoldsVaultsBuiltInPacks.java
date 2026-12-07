package xyz.iwolfking.woldsvaults.client.init.packs;

import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.forgespi.locating.IModFile;
import net.minecraftforge.resource.PathResourcePack;

import java.nio.file.Path;

@Mod.EventBusSubscriber(modid = "woldsvaults", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class WoldsVaultsBuiltInPacks {

    @SubscribeEvent
    public static void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            IModFile modFile = ModList.get().getModFileById("woldsvaults").getFile();
            Path resourcePath = modFile.findResource("overrides");

            event.addRepositorySource((packConsumer, packConstructor) -> {
                Pack pack = Pack.create(
                        "woldsvaults:lang_overrides",
                        true,
                        () -> new PathResourcePack("woldsvaults_overrides", resourcePath),
                        packConstructor,
                        Pack.Position.TOP,
                        PackSource.BUILT_IN
                );
                if (pack != null) {
                    packConsumer.accept(pack);
                }
            });
        }
    }
}