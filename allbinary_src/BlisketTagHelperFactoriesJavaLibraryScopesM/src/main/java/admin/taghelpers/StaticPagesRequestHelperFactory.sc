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
# jclass StaticPagesRequestHelperFactory extends TagHelperFactory
# jfield StaticPagesRequestHelperFactory logUtil
global StaticPagesRequestHelperFactory__sinit = 0:i64
# jsig StaticPagesRequestHelperFactory__clinit -> i64
fn StaticPagesRequestHelperFactory__clinit ()
    returning i64
    if ((deref StaticPagesRequestHelperFactory__sinit) != 0:i64)
        return 0:i64
    StaticPagesRequestHelperFactory__sinit = 1:i64
    (TagHelperFactory__clinit)
    return 0:i64
# jsig StaticPagesRequestHelperFactory__initFields i64 -> i64
fn StaticPagesRequestHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StaticPagesRequestHelperFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesRequestHelperFactory__init_0 i64 -> i64
fn StaticPagesRequestHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (TagHelperFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesRequestHelperFactory__initFields this)
    return 0:i64
# jsig StaticPagesRequestHelperFactory__new_0 -> i64
fn StaticPagesRequestHelperFactory__new_0 ()
    returning i64
    (StaticPagesRequestHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_StaticPagesRequestHelperFactory) (deref jsize_StaticPagesRequestHelperFactory))
    (StaticPagesRequestHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticPagesRequestHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn StaticPagesRequestHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        return (StaticPagesRequestHelper__new_2 (deref l_hashMap) (deref l_pageContext))

