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
# jclass AdvertisementCampaigns extends Object implements AdvertisementCampaignsInterface
# jfield AdvertisementCampaigns advertisementsVector
global AdvertisementCampaigns__sinit = 0:i64
# jsig AdvertisementCampaigns__clinit -> i64
fn AdvertisementCampaigns__clinit ()
    returning i64
    if ((deref AdvertisementCampaigns__sinit) != 0:i64)
        return 0:i64
    AdvertisementCampaigns__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementCampaigns__initFields i64 -> i64
fn AdvertisementCampaigns__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementCampaigns__init_1 i64 i64 -> i64
fn AdvertisementCampaigns__init_1 (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaigns__initFields this)
    (AdvertisementCampaigns__uset_advertisementsVector this (AdvertisementCampaigns__uget_advertisementsVector this))
    return 0:i64
# jsig AdvertisementCampaigns__new_1 i64 -> i64
fn AdvertisementCampaigns__new_1 (p_vector)
    returning i64
    let p_vector = (jI p_vector)
    (AdvertisementCampaigns__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementCampaigns) (deref jsize_AdvertisementCampaigns))
    (AdvertisementCampaigns__init_1 (deref this) p_vector)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementCampaigns__m_add_1__pO__xAdvertisementInterface i64 i64 -> i64
fn AdvertisementCampaigns__m_add_1__pO__xAdvertisementInterface (this p_advertisementInterface)
    returning i64
    let this = (jI this)
    let p_advertisementInterface = (jI p_advertisementInterface)
    local l_advertisementInterface : i64 = p_advertisementInterface
    (jm_add_1__hO__xAdvertisementInterface (AdvertisementCampaigns__uget_advertisementsVector this) (deref l_advertisementInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaigns__m_get_1__pI i64 i64 -> i64
fn AdvertisementCampaigns__m_get_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (AdvertisementCampaigns__uget_advertisementsVector this) (deref l_index))
# jsig AdvertisementCampaigns__m_size_0 i64 -> i64
fn AdvertisementCampaigns__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (AdvertisementCampaigns__uget_advertisementsVector this))
# jsig AdvertisementCampaigns__m_isEnabled_0 i64 -> i64
fn AdvertisementCampaigns__m_isEnabled_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig AdvertisementCampaigns__m_search_1__pO__xAdvertisementSearchInterface i64 i64 -> i64
fn AdvertisementCampaigns__m_search_1__pO__xAdvertisementSearchInterface (this p_advertisementSearchInterface)
    returning i64
    let this = (jI this)
    let p_advertisementSearchInterface = (jI p_advertisementSearchInterface)
    local l_advertisementSearchInterface : i64 = p_advertisementSearchInterface
    return 0:i64

