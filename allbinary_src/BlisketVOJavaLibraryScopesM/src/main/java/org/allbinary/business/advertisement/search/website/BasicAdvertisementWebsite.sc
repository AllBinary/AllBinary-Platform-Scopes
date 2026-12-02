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
# jpackage org.allbinary.business.advertisement.search.website
# jclass BasicAdvertisementWebsite extends Object implements AdvertisementWebsiteInterface
# jfield BasicAdvertisementWebsite websiteId
global BasicAdvertisementWebsite__sinit = 0:i64
# jsig BasicAdvertisementWebsite__clinit -> i64
fn BasicAdvertisementWebsite__clinit ()
    returning i64
    if ((deref BasicAdvertisementWebsite__sinit) != 0:i64)
        return 0:i64
    BasicAdvertisementWebsite__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicAdvertisementWebsite__initFields i64 -> i64
fn BasicAdvertisementWebsite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicAdvertisementWebsite__init_1 i64 i64 -> i64
fn BasicAdvertisementWebsite__init_1 (this p_websiteId)
    returning i64
    let this = (jI this)
    let p_websiteId = (jI p_websiteId)
    local l_websiteId : i64 = p_websiteId
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAdvertisementWebsite__initFields this)
    (BasicAdvertisementWebsite__uset_websiteId this (deref l_websiteId))
    return 0:i64
# jsig BasicAdvertisementWebsite__new_1 i64 -> i64
fn BasicAdvertisementWebsite__new_1 (p_websiteId)
    returning i64
    let p_websiteId = (jI p_websiteId)
    (BasicAdvertisementWebsite__clinit)
    local this : i64 = (jnew (deref jcid_BasicAdvertisementWebsite) (deref jsize_BasicAdvertisementWebsite))
    (BasicAdvertisementWebsite__init_1 (deref this) p_websiteId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicAdvertisementWebsite__m_toString_0 i64 -> i64
fn BasicAdvertisementWebsite__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAdvertisementWebsite__uget_websiteId this)

