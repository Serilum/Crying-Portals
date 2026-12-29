package com.serilum.cryingportals.data;

import com.serilum.cryingportals.util.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class Constants {
	public static final TagKey<Block> PORTAL_FRAME = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "portal_frame"));
}
