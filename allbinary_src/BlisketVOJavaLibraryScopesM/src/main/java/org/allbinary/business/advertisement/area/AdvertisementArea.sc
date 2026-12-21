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
# jpackage org.allbinary.business.advertisement.area
# jclass AdvertisementArea extends Object implements AdvertisementAreaInterface
# jfield AdvertisementArea name storeName description advertisementAreaConstraintsInterface campaign
global AdvertisementArea__sinit = 0:i64
# jsig AdvertisementArea__clinit -> i64
fn AdvertisementArea__clinit ()
    returning i64
    if ((deref AdvertisementArea__sinit) != 0:i64)
        return 0:i64
    AdvertisementArea__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementArea__initFields i64 -> i64
fn AdvertisementArea__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementArea__init_1 i64 i64 -> i64
fn AdvertisementArea__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementArea__initFields this)
    (AdvertisementArea__uset_name this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (AdvertisementAreaData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementArea__uset_storeName this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementArea__uset_description this (jm_get_1__hS (deref l_hashMap) (jgetf_DESCRIPTION (AdvertisementAreaData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_constraintsDomString : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_CONSTRAINTS (AdvertisementAreaData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_constraintsDomString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementArea__uset_advertisementAreaConstraintsInterface this (AdvertisementAreaConstraints__new_1 (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementArea__uset_campaign this (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (AdvertisementCampaignData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementArea__new_1 i64 -> i64
fn AdvertisementArea__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (AdvertisementArea__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementArea) (deref jsize_AdvertisementArea))
    (AdvertisementArea__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementArea__m_getName_0 i64 -> i64
fn AdvertisementArea__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementArea__uget_name this)
# jsig AdvertisementArea__m_getStoreName_0 i64 -> i64
fn AdvertisementArea__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementArea__uget_storeName this)
# jsig AdvertisementArea__m_getDescription_0 i64 -> i64
fn AdvertisementArea__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementArea__uget_description this)
# jsig AdvertisementArea__m_getConstraints_0 i64 -> i64
fn AdvertisementArea__m_getConstraints_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementArea__uget_advertisementAreaConstraintsInterface this)
# jsig AdvertisementArea__m_getCampaign_0 i64 -> i64
fn AdvertisementArea__m_getCampaign_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementArea__uget_campaign this)
# jsig AdvertisementArea__m_setName_1__pS i64 i64 -> i64
fn AdvertisementArea__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (AdvertisementArea__uset_name this (deref l_name))
    return 0:i64
# jsig AdvertisementArea__m_setStoreName_1__pS i64 i64 -> i64
fn AdvertisementArea__m_setStoreName_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    (AdvertisementArea__uset_storeName this (deref l_storeName))
    return 0:i64
# jsig AdvertisementArea__m_setDescription_1__pS i64 i64 -> i64
fn AdvertisementArea__m_setDescription_1__pS (this p_description)
    returning i64
    let this = (jI this)
    let p_description = (jI p_description)
    local l_description : i64 = p_description
    (AdvertisementArea__uset_description this (deref l_description))
    return 0:i64
# jsig AdvertisementArea__m_setConstraints_1__pO__xAdvertisementAreaConstraintsInterface i64 i64 -> i64
fn AdvertisementArea__m_setConstraints_1__pO__xAdvertisementAreaConstraintsInterface (this p_advertisementConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_advertisementConstraintsInterface = (jI p_advertisementConstraintsInterface)
    local l_advertisementConstraintsInterface : i64 = p_advertisementConstraintsInterface
    (AdvertisementArea__uset_advertisementAreaConstraintsInterface this (AdvertisementArea__uget_advertisementAreaConstraintsInterface this))
    return 0:i64
# jsig AdvertisementArea__m_setCampaign_1__pS i64 i64 -> i64
fn AdvertisementArea__m_setCampaign_1__pS (this p_campaign)
    returning i64
    let this = (jI this)
    let p_campaign = (jI p_campaign)
    local l_campaign : i64 = p_campaign
    (AdvertisementArea__uset_campaign this (deref l_campaign))
    return 0:i64

