package moe.paring.createlogisticsbackport.ponder;

import com.simibubi.create.foundation.ponder.PonderRegistrationHelper;
import moe.paring.createlogisticsbackport.registry.ExtraBlocks;


public class PonderIndex {
    static final PonderRegistrationHelper HELPER = new PonderRegistrationHelper("postproduction_backported");

    public static void register() {
        HELPER.forComponents(ExtraBlocks.PACKAGER)
                .addStoryBoard("high_logistics/packager", PackagerScenes::packager)
                .addStoryBoard("high_logistics/packager_address", PackagerScenes::packagerAddress);
        HELPER.forComponents(ExtraBlocks.FACTORY_GAUGE)
                .addStoryBoard("high_logistics/factory_gauge_restocker", FactoryGaugeScenes::restocker)
                .addStoryBoard("high_logistics/factory_gauge_recipe", FactoryGaugeScenes::recipe)
                .addStoryBoard("high_logistics/factory_gauge_crafting", FactoryGaugeScenes::crafting)
                .addStoryBoard("high_logistics/factory_gauge_links", FactoryGaugeScenes::links);
        HELPER.forComponents(ExtraBlocks.REPACKAGER)
                .addStoryBoard("high_logistics/repackager", RepackagerScenes::repackager);
        HELPER.forComponents(ExtraBlocks.CHAIN_CONVEYOR)
                .addStoryBoard("high_logistics/chain_conveyor", FrogAndConveyorScenes::conveyor);
        HELPER.forComponents(ExtraBlocks.PACKAGE_FROGPORT)
                .addStoryBoard("high_logistics/package_frogport", FrogAndConveyorScenes::frogPort);
        HELPER.forComponents(ExtraBlocks.PACKAGE_POSTBOXES.toArray())
                .addStoryBoard("high_logistics/package_postbox", PostboxScenes::postbox);
        HELPER.forComponents(ExtraBlocks.REDSTONE_REQUESTER)
                .addStoryBoard("high_logistics/redstone_request",RequesterAndShopScenes::requester);
        HELPER.forComponents(ExtraBlocks.STOCK_LINK)
                .addStoryBoard("high_logistics/stock_link", StockLinkScenes::stockLink);
        HELPER.forComponents(ExtraBlocks.STOCK_TICKER)
                .addStoryBoard("high_logistics/stock_ticker", StockTickerScenes::stockTicker)
                .addStoryBoard("high_logistics/stock_ticker_address", StockTickerScenes::stockTickerAddress);
        HELPER.forComponents(ExtraBlocks.TABLE_CLOTHS.toArray())
                .addStoryBoard("high_logistics/table_cloth", TableClothScenes::tableCloth);
        HELPER.forComponents(ExtraBlocks.ANDESITE_TABLE_CLOTH, ExtraBlocks.BRASS_TABLE_CLOTH, ExtraBlocks.COPPER_TABLE_CLOTH)
                .addStoryBoard("high_logistics/table_cloth", TableClothScenes::tableCloth);

    }
}