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
# jclass CategoryHelperFactory extends TagHelperFactory
# jfield CategoryHelperFactory logUtil
global CategoryHelperFactory__sinit = 0:i64
# jsig CategoryHelperFactory__clinit -> i64
fn CategoryHelperFactory__clinit ()
    returning i64
    if ((deref CategoryHelperFactory__sinit) != 0:i64)
        return 0:i64
    CategoryHelperFactory__sinit = 1:i64
    (TagHelperFactory__clinit)
    return 0:i64
# jsig CategoryHelperFactory__initFields i64 -> i64
fn CategoryHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryHelperFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryHelperFactory__init_0 i64 -> i64
fn CategoryHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (TagHelperFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryHelperFactory__initFields this)
    return 0:i64
# jsig CategoryHelperFactory__new_0 -> i64
fn CategoryHelperFactory__new_0 ()
    returning i64
    (CategoryHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryHelperFactory) (deref jsize_CategoryHelperFactory))
    (CategoryHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn CategoryHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        return (CategoryHelper__new_2 (deref l_hashMap) (deref l_pageContext))

