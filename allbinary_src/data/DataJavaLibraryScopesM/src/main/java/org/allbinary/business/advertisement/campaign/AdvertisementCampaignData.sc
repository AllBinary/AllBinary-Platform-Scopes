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
# jpackage org.allbinary.business.advertisement.campaign
# jclass AdvertisementCampaignData extends Object
# jfield AdvertisementCampaignData NAME DESCRIPTION CONFIG
global AdvertisementCampaignData__sinit = 0:i64
global AdvertisementCampaignData__sv_instance = 0:i64
# jsig AdvertisementCampaignData__sget_instance -> i64
fn AdvertisementCampaignData__sget_instance ()
    returning i64
    (AdvertisementCampaignData__clinit)
    return (deref AdvertisementCampaignData__sv_instance)
# jsig AdvertisementCampaignData__sset_instance i64 -> i64
fn AdvertisementCampaignData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdvertisementCampaignData__clinit)
    AdvertisementCampaignData__sv_instance = v
    return v
# jsig AdvertisementCampaignData__clinit -> i64
fn AdvertisementCampaignData__clinit ()
    returning i64
    if ((deref AdvertisementCampaignData__sinit) != 0:i64)
        return 0:i64
    AdvertisementCampaignData__sinit = 1:i64
    (Object__clinit)
    AdvertisementCampaignData__sv_instance = (AdvertisementCampaignData__new_0)
    return 0:i64
# jsig AdvertisementCampaignData__initFields i64 -> i64
fn AdvertisementCampaignData__initFields (this)
    returning i64
    let this = (jI this)
    (AdvertisementCampaignData__uset_NAME this (jr_str "ADVERTISEMENTCAMPAIGN_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaignData__uset_DESCRIPTION this (jr_str "ADVERTISEMENTCAMPAIGN_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaignData__uset_CONFIG this (jr_str "ADVERTISEMENTCAMPAIGN_CONFIG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaignData__s_getInstance_0 -> i64
fn AdvertisementCampaignData__s_getInstance_0 ()
    returning i64
    (AdvertisementCampaignData__clinit)
    return (AdvertisementCampaignData__sget_instance)
# jsig AdvertisementCampaignData__init_0 i64 -> i64
fn AdvertisementCampaignData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaignData__initFields this)
    return 0:i64
# jsig AdvertisementCampaignData__new_0 -> i64
fn AdvertisementCampaignData__new_0 ()
    returning i64
    (AdvertisementCampaignData__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementCampaignData) (deref jsize_AdvertisementCampaignData))
    (AdvertisementCampaignData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

