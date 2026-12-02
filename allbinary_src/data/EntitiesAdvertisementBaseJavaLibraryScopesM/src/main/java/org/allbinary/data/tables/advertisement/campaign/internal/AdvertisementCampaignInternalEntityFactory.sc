#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.data.tables.advertisement.campaign.internal
# jclass AdvertisementCampaignInternalEntityFactory extends Object
global AdvertisementCampaignInternalEntityFactory__sinit = 0:i64
global AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME = 0:i64
# jsig AdvertisementCampaignInternalEntityFactory__sget_CLASSNAME -> i64
fn AdvertisementCampaignInternalEntityFactory__sget_CLASSNAME ()
    returning i64
    (AdvertisementCampaignInternalEntityFactory__clinit)
    return (deref AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME)
# jsig AdvertisementCampaignInternalEntityFactory__sset_CLASSNAME i64 -> i64
fn AdvertisementCampaignInternalEntityFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (AdvertisementCampaignInternalEntityFactory__clinit)
    AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME = v
    return v
# jsig AdvertisementCampaignInternalEntityFactory__clinit -> i64
fn AdvertisementCampaignInternalEntityFactory__clinit ()
    returning i64
    if ((deref AdvertisementCampaignInternalEntityFactory__sinit) != 0:i64)
        return 0:i64
    AdvertisementCampaignInternalEntityFactory__sinit = 1:i64
    (Object__clinit)
    AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME = (jr_str "org.allbinary.data.tables.AdvertisementCampaignEntity")
    return 0:i64
# jsig AdvertisementCampaignInternalEntityFactory__initFields i64 -> i64
fn AdvertisementCampaignInternalEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementCampaignInternalEntityFactory__init_0 i64 -> i64
fn AdvertisementCampaignInternalEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaignInternalEntityFactory__initFields this)
    return 0:i64
# jsig AdvertisementCampaignInternalEntityFactory__new_0 -> i64
fn AdvertisementCampaignInternalEntityFactory__new_0 ()
    returning i64
    (AdvertisementCampaignInternalEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementCampaignInternalEntityFactory) (deref jsize_AdvertisementCampaignInternalEntityFactory))
    (AdvertisementCampaignInternalEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementCampaignInternalEntityFactory__s_getInstance_0 -> i64
fn AdvertisementCampaignInternalEntityFactory__s_getInstance_0 ()
    returning i64
    (AdvertisementCampaignInternalEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (AdvertisementCampaignInternalEntity__new_0)

