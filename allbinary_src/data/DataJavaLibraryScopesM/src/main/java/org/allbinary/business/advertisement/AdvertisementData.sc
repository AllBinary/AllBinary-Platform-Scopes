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
# jpackage org.allbinary.business.advertisement
# jclass AdvertisementData extends Object
# jfield AdvertisementData NAME DESCRIPTION
global AdvertisementData__sinit = 0:i64
global AdvertisementData__sv_instance = 0:i64
# jsig AdvertisementData__sget_instance -> i64
fn AdvertisementData__sget_instance ()
    returning i64
    (AdvertisementData__clinit)
    return (deref AdvertisementData__sv_instance)
# jsig AdvertisementData__sset_instance i64 -> i64
fn AdvertisementData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdvertisementData__clinit)
    AdvertisementData__sv_instance = v
    return v
# jsig AdvertisementData__clinit -> i64
fn AdvertisementData__clinit ()
    returning i64
    if ((deref AdvertisementData__sinit) != 0:i64)
        return 0:i64
    AdvertisementData__sinit = 1:i64
    (Object__clinit)
    AdvertisementData__sv_instance = (AdvertisementData__new_0)
    return 0:i64
# jsig AdvertisementData__initFields i64 -> i64
fn AdvertisementData__initFields (this)
    returning i64
    let this = (jI this)
    (AdvertisementData__uset_NAME this (jr_str "ADVERTISEMENT_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementData__uset_DESCRIPTION this (jr_str "ADVERTISEMENT_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementData__s_getInstance_0 -> i64
fn AdvertisementData__s_getInstance_0 ()
    returning i64
    (AdvertisementData__clinit)
    return (AdvertisementData__sget_instance)
# jsig AdvertisementData__init_0 i64 -> i64
fn AdvertisementData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementData__initFields this)
    return 0:i64
# jsig AdvertisementData__new_0 -> i64
fn AdvertisementData__new_0 ()
    returning i64
    (AdvertisementData__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementData) (deref jsize_AdvertisementData))
    (AdvertisementData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

