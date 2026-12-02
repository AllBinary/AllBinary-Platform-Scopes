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
# jclass AdvertisementAreaData extends Object
# jfield AdvertisementAreaData NAME DESCRIPTION CONSTRAINTS
global AdvertisementAreaData__sinit = 0:i64
global AdvertisementAreaData__sv_instance = 0:i64
# jsig AdvertisementAreaData__sget_instance -> i64
fn AdvertisementAreaData__sget_instance ()
    returning i64
    (AdvertisementAreaData__clinit)
    return (deref AdvertisementAreaData__sv_instance)
# jsig AdvertisementAreaData__sset_instance i64 -> i64
fn AdvertisementAreaData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdvertisementAreaData__clinit)
    AdvertisementAreaData__sv_instance = v
    return v
# jsig AdvertisementAreaData__clinit -> i64
fn AdvertisementAreaData__clinit ()
    returning i64
    if ((deref AdvertisementAreaData__sinit) != 0:i64)
        return 0:i64
    AdvertisementAreaData__sinit = 1:i64
    (Object__clinit)
    AdvertisementAreaData__sv_instance = (AdvertisementAreaData__new_0)
    return 0:i64
# jsig AdvertisementAreaData__initFields i64 -> i64
fn AdvertisementAreaData__initFields (this)
    returning i64
    let this = (jI this)
    (AdvertisementAreaData__uset_NAME this (jr_str "ADVERTISEMENT_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreaData__uset_DESCRIPTION this (jr_str "ADVERTISEMENT_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreaData__uset_CONSTRAINTS this (jr_str "ADVERTISEMENT_CONSTRAINTS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementAreaData__s_getInstance_0 -> i64
fn AdvertisementAreaData__s_getInstance_0 ()
    returning i64
    (AdvertisementAreaData__clinit)
    return (AdvertisementAreaData__sget_instance)
# jsig AdvertisementAreaData__init_0 i64 -> i64
fn AdvertisementAreaData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreaData__initFields this)
    return 0:i64
# jsig AdvertisementAreaData__new_0 -> i64
fn AdvertisementAreaData__new_0 ()
    returning i64
    (AdvertisementAreaData__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementAreaData) (deref jsize_AdvertisementAreaData))
    (AdvertisementAreaData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

