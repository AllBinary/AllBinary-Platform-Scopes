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
# jpackage org.allbinary.business.advertisement.search
# jclass AdvertisementSearchData extends Object
# jfield AdvertisementSearchData TITLE PRICE RELEVANCY POPULARITY
global AdvertisementSearchData__sinit = 0:i64
global AdvertisementSearchData__sv_instance = 0:i64
# jsig AdvertisementSearchData__sget_instance -> i64
fn AdvertisementSearchData__sget_instance ()
    returning i64
    (AdvertisementSearchData__clinit)
    return (deref AdvertisementSearchData__sv_instance)
# jsig AdvertisementSearchData__sset_instance i64 -> i64
fn AdvertisementSearchData__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdvertisementSearchData__clinit)
    AdvertisementSearchData__sv_instance = v
    return v
# jsig AdvertisementSearchData__clinit -> i64
fn AdvertisementSearchData__clinit ()
    returning i64
    if ((deref AdvertisementSearchData__sinit) != 0:i64)
        return 0:i64
    AdvertisementSearchData__sinit = 1:i64
    (Object__clinit)
    AdvertisementSearchData__sv_instance = (AdvertisementSearchData__new_0)
    return 0:i64
# jsig AdvertisementSearchData__initFields i64 -> i64
fn AdvertisementSearchData__initFields (this)
    returning i64
    let this = (jI this)
    (AdvertisementSearchData__uset_TITLE this (jr_str "AFFILIATE_TITLE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementSearchData__uset_PRICE this (jr_str "AFFILIATE_PRICE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementSearchData__uset_RELEVANCY this (jr_str "AFFILIATE_RELEVANCY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementSearchData__uset_POPULARITY this (jr_str "AFFILIATE_POPULARITY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementSearchData__s_getInstance_0 -> i64
fn AdvertisementSearchData__s_getInstance_0 ()
    returning i64
    (AdvertisementSearchData__clinit)
    return (AdvertisementSearchData__sget_instance)
# jsig AdvertisementSearchData__init_0 i64 -> i64
fn AdvertisementSearchData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementSearchData__initFields this)
    return 0:i64
# jsig AdvertisementSearchData__new_0 -> i64
fn AdvertisementSearchData__new_0 ()
    returning i64
    (AdvertisementSearchData__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementSearchData) (deref jsize_AdvertisementSearchData))
    (AdvertisementSearchData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

