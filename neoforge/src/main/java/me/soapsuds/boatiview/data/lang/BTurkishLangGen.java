package me.soapsuds.boatiview.data.lang;

import me.soapsuds.boatiview.util.BTranslationKeys;
import net.minecraft.data.PackOutput;

public class BTurkishLangGen extends BEnglishLangGen {

    public BTurkishLangGen(PackOutput out) {
        super(out, "tr_tr");
    }

	@Override
	public void addTranslations() {
		//Configs
	    this.addConfigTranslations(BTranslationKeys.CONFIG_SHOW_HANDS, "Tekne Hareket Ederken Eşyaları Göster");
        this.addConfigTranslations(BTranslationKeys.CONFIG_WHITELIST_ITEMS, "Tekne Hareket Ederken Gösterilecek Eşyalar");
        //Config Name for Cloth Config mod used in the Fabric version and Config type (Client/Common/Server) in Neoforge
        this.addConfigTitleTranslation("Boat Item View");
        //Neoforge Config translations
        this.add(BTranslationKeys.CLIENT_CONFIG_TITLE, "Boat Item View İstemcisi");
        this.add(BTranslationKeys.CLIENT_CONFIG_SECTION, "İstemci ayarları");
        this.add(BTranslationKeys.CLIENT_CONFIG_SECTION_TITLE, "İstemci ayarları");
        this.addConfigComment(BTranslationKeys.CONFIG_SHOW_HANDS, "Tekne hareket ederken eldeki eşyanın görünüp görünmeyeceğini belirler.");
        this.addConfigComment(BTranslationKeys.CONFIG_WHITELIST_ITEMS, "Elde görünmeye devam edecek eşyalar. Bir mod kimliğinden sonra '*' eklersen o modun tüm eşyaları gösterilir. Örnek: 'modid:*'. '*' işaretinden önce mod kimliği yazmazsan tüm eşyalar gösterilir. Örnek: '*'");
	}
}
