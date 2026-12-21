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
# jpackage admin.taghelpers
# jclass DownloadItemsHelperFactory extends TagHelperFactory
# jfield DownloadItemsHelperFactory logUtil
global DownloadItemsHelperFactory__sinit = 0:i64
# jsig DownloadItemsHelperFactory__clinit -> i64
fn DownloadItemsHelperFactory__clinit ()
    returning i64
    if ((deref DownloadItemsHelperFactory__sinit) != 0:i64)
        return 0:i64
    DownloadItemsHelperFactory__sinit = 1:i64
    (TagHelperFactory__clinit)
    return 0:i64
# jsig DownloadItemsHelperFactory__initFields i64 -> i64
fn DownloadItemsHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadItemsHelperFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsHelperFactory__init_0 i64 -> i64
fn DownloadItemsHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (TagHelperFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsHelperFactory__initFields this)
    return 0:i64
# jsig DownloadItemsHelperFactory__new_0 -> i64
fn DownloadItemsHelperFactory__new_0 ()
    returning i64
    (DownloadItemsHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_DownloadItemsHelperFactory) (deref jsize_DownloadItemsHelperFactory))
    (DownloadItemsHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadItemsHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn DownloadItemsHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        return (DownloadItemsHelper__new_2 (deref l_hashMap) (deref l_pageContext))

