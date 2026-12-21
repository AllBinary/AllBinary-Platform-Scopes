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
# jclass AdvertisementCampaign extends Object implements AdvertisementCampaignInterface
# jfield AdvertisementCampaign hashMap
global AdvertisementCampaign__sinit = 0:i64
# jsig AdvertisementCampaign__clinit -> i64
fn AdvertisementCampaign__clinit ()
    returning i64
    if ((deref AdvertisementCampaign__sinit) != 0:i64)
        return 0:i64
    AdvertisementCampaign__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementCampaign__initFields i64 -> i64
fn AdvertisementCampaign__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementCampaign__init_1 i64 i64 -> i64
fn AdvertisementCampaign__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaign__initFields this)
    (AdvertisementCampaign__uset_hashMap this (deref l_hashMap))
    return 0:i64
# jsig AdvertisementCampaign__new_1 i64 -> i64
fn AdvertisementCampaign__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (AdvertisementCampaign__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementCampaign) (deref jsize_AdvertisementCampaign))
    (AdvertisementCampaign__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementCampaign__m_getComponent_0 i64 -> i64
fn AdvertisementCampaign__m_getComponent_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementCampaign__m_getName_0 i64 -> i64
fn AdvertisementCampaign__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_1__hS (AdvertisementCampaign__uget_hashMap this) (jgetf_NAME (AdvertisementCampaignData__s_getInstance_0)))
# jsig AdvertisementCampaign__m_setComponentName_1__pS i64 i64 -> i64
fn AdvertisementCampaign__m_setComponentName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_put_2__hSS (AdvertisementCampaign__uget_hashMap this) (DynamicObjectData__sget_NAME) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaign__m_setName_1__pS i64 i64 -> i64
fn AdvertisementCampaign__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_put_2__hSS (AdvertisementCampaign__uget_hashMap this) (jgetf_NAME (AdvertisementCampaignData__s_getInstance_0)) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaign__m_search_1__pO__xAdvertisementSearchInterface i64 i64 -> i64
fn AdvertisementCampaign__m_search_1__pO__xAdvertisementSearchInterface (this p_advertisementSearchInterface)
    returning i64
    let this = (jI this)
    let p_advertisementSearchInterface = (jI p_advertisementSearchInterface)
    local l_advertisementSearchInterface : i64 = p_advertisementSearchInterface
    return 0:i64

