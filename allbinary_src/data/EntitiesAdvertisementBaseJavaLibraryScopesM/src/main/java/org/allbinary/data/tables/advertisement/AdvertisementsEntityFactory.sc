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
# jpackage org.allbinary.data.tables.advertisement
# jclass AdvertisementsEntityFactory extends Object
global AdvertisementsEntityFactory__sinit = 0:i64
global AdvertisementsEntityFactory__sv_CLASSNAME = 0:i64
# jsig AdvertisementsEntityFactory__sget_CLASSNAME -> i64
fn AdvertisementsEntityFactory__sget_CLASSNAME ()
    returning i64
    (AdvertisementsEntityFactory__clinit)
    return (deref AdvertisementsEntityFactory__sv_CLASSNAME)
# jsig AdvertisementsEntityFactory__sset_CLASSNAME i64 -> i64
fn AdvertisementsEntityFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (AdvertisementsEntityFactory__clinit)
    AdvertisementsEntityFactory__sv_CLASSNAME = v
    return v
# jsig AdvertisementsEntityFactory__clinit -> i64
fn AdvertisementsEntityFactory__clinit ()
    returning i64
    if ((deref AdvertisementsEntityFactory__sinit) != 0:i64)
        return 0:i64
    AdvertisementsEntityFactory__sinit = 1:i64
    (Object__clinit)
    AdvertisementsEntityFactory__sv_CLASSNAME = (jr_str "org.allbinary.data.tables.AdvertisementEntity")
    return 0:i64
# jsig AdvertisementsEntityFactory__initFields i64 -> i64
fn AdvertisementsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementsEntityFactory__init_0 i64 -> i64
fn AdvertisementsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementsEntityFactory__initFields this)
    return 0:i64
# jsig AdvertisementsEntityFactory__new_0 -> i64
fn AdvertisementsEntityFactory__new_0 ()
    returning i64
    (AdvertisementsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementsEntityFactory) (deref jsize_AdvertisementsEntityFactory))
    (AdvertisementsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementsEntityFactory__s_getInstance_0 -> i64
fn AdvertisementsEntityFactory__s_getInstance_0 ()
    returning i64
    (AdvertisementsEntityFactory__clinit)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (AdvertisementsEntity__new_0)

