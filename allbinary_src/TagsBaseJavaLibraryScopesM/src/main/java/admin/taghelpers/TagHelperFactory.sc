#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass TagHelperFactory extends Object implements TagHelperFactoryInterface
# jfield TagHelperFactory commonStrings
global TagHelperFactory__sinit = 0:i64
# jsig TagHelperFactory__clinit -> i64
fn TagHelperFactory__clinit ()
    returning i64
    if ((deref TagHelperFactory__sinit) != 0:i64)
        return 0:i64
    TagHelperFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TagHelperFactory__initFields i64 -> i64
fn TagHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TagHelperFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TagHelperFactory__init_0 i64 -> i64
fn TagHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TagHelperFactory__initFields this)
# jsig TagHelperFactory__new_0 -> i64
fn TagHelperFactory__new_0 ()
    returning i64
    (TagHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_TagHelperFactory) (deref jsize_TagHelperFactory))
    (TagHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TagHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn TagHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

