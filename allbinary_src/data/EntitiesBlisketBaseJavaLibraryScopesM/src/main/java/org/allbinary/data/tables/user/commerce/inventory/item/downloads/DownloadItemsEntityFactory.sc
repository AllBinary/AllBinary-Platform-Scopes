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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.downloads
# jclass DownloadItemsEntityFactory extends Object
# jfield DownloadItemsEntityFactory logUtil
global DownloadItemsEntityFactory__sinit = 0:i64
global DownloadItemsEntityFactory__sv_instance = 0:i64
# jsig DownloadItemsEntityFactory__sget_instance -> i64
fn DownloadItemsEntityFactory__sget_instance ()
    returning i64
    (DownloadItemsEntityFactory__clinit)
    return (deref DownloadItemsEntityFactory__sv_instance)
# jsig DownloadItemsEntityFactory__sset_instance i64 -> i64
fn DownloadItemsEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (DownloadItemsEntityFactory__clinit)
    DownloadItemsEntityFactory__sv_instance = v
    return v
# jsig DownloadItemsEntityFactory__clinit -> i64
fn DownloadItemsEntityFactory__clinit ()
    returning i64
    if ((deref DownloadItemsEntityFactory__sinit) != 0:i64)
        return 0:i64
    DownloadItemsEntityFactory__sinit = 1:i64
    (Object__clinit)
    DownloadItemsEntityFactory__sv_instance = (DownloadItemsEntityFactory__new_0)
    return 0:i64
# jsig DownloadItemsEntityFactory__initFields i64 -> i64
fn DownloadItemsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadItemsEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsEntityFactory__s_getInstance_0 -> i64
fn DownloadItemsEntityFactory__s_getInstance_0 ()
    returning i64
    (DownloadItemsEntityFactory__clinit)
    return (DownloadItemsEntityFactory__sget_instance)
# jsig DownloadItemsEntityFactory__init_0 i64 -> i64
fn DownloadItemsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsEntityFactory__initFields this)
    return 0:i64
# jsig DownloadItemsEntityFactory__new_0 -> i64
fn DownloadItemsEntityFactory__new_0 ()
    returning i64
    (DownloadItemsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_DownloadItemsEntityFactory) (deref jsize_DownloadItemsEntityFactory))
    (DownloadItemsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadItemsEntityFactory__m_getDownloadItemsEntityInstance_0 i64 -> i64
fn DownloadItemsEntityFactory__m_getDownloadItemsEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (DownloadItemsEntity__new_0)

