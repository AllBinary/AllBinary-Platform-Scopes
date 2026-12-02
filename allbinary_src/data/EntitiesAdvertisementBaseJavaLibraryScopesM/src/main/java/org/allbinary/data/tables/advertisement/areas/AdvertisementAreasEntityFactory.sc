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
# jpackage org.allbinary.data.tables.advertisement.areas
# jclass AdvertisementAreasEntityFactory extends Object
global AdvertisementAreasEntityFactory__sinit = 0:i64
global AdvertisementAreasEntityFactory__sv_CLASSNAME = 0:i64
# jsig AdvertisementAreasEntityFactory__sget_CLASSNAME -> i64
fn AdvertisementAreasEntityFactory__sget_CLASSNAME ()
    returning i64
    (AdvertisementAreasEntityFactory__clinit)
    return (deref AdvertisementAreasEntityFactory__sv_CLASSNAME)
# jsig AdvertisementAreasEntityFactory__sset_CLASSNAME i64 -> i64
fn AdvertisementAreasEntityFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (AdvertisementAreasEntityFactory__clinit)
    AdvertisementAreasEntityFactory__sv_CLASSNAME = v
    return v
# jsig AdvertisementAreasEntityFactory__clinit -> i64
fn AdvertisementAreasEntityFactory__clinit ()
    returning i64
    if ((deref AdvertisementAreasEntityFactory__sinit) != 0:i64)
        return 0:i64
    AdvertisementAreasEntityFactory__sinit = 1:i64
    (Object__clinit)
    AdvertisementAreasEntityFactory__sv_CLASSNAME = (jr_str "org.allbinary.data.tables.AdvertisementEntity")
    return 0:i64
# jsig AdvertisementAreasEntityFactory__initFields i64 -> i64
fn AdvertisementAreasEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementAreasEntityFactory__init_0 i64 -> i64
fn AdvertisementAreasEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreasEntityFactory__initFields this)
    return 0:i64
# jsig AdvertisementAreasEntityFactory__new_0 -> i64
fn AdvertisementAreasEntityFactory__new_0 ()
    returning i64
    (AdvertisementAreasEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementAreasEntityFactory) (deref jsize_AdvertisementAreasEntityFactory))
    (AdvertisementAreasEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementAreasEntityFactory__s_getInstance_0 -> i64
fn AdvertisementAreasEntityFactory__s_getInstance_0 ()
    returning i64
    (AdvertisementAreasEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (AdvertisementAreasEntity__new_0)

