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
# jclass XmlOptionItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
global XmlOptionItemsRequestHelperFactory__sinit = 0:i64
global XmlOptionItemsRequestHelperFactory__sv_CLASSNAME = 0:i64
# jsig XmlOptionItemsRequestHelperFactory__sget_CLASSNAME -> i64
fn XmlOptionItemsRequestHelperFactory__sget_CLASSNAME ()
    returning i64
    (XmlOptionItemsRequestHelperFactory__clinit)
    return (deref XmlOptionItemsRequestHelperFactory__sv_CLASSNAME)
# jsig XmlOptionItemsRequestHelperFactory__sset_CLASSNAME i64 -> i64
fn XmlOptionItemsRequestHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemsRequestHelperFactory__clinit)
    XmlOptionItemsRequestHelperFactory__sv_CLASSNAME = v
    return v
global XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME = 0:i64
# jsig XmlOptionItemsRequestHelperFactory__sget_FACTORYNAME -> i64
fn XmlOptionItemsRequestHelperFactory__sget_FACTORYNAME ()
    returning i64
    (XmlOptionItemsRequestHelperFactory__clinit)
    return (deref XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME)
# jsig XmlOptionItemsRequestHelperFactory__sset_FACTORYNAME i64 -> i64
fn XmlOptionItemsRequestHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemsRequestHelperFactory__clinit)
    XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME = v
    return v
# jsig XmlOptionItemsRequestHelperFactory__clinit -> i64
fn XmlOptionItemsRequestHelperFactory__clinit ()
    returning i64
    if ((deref XmlOptionItemsRequestHelperFactory__sinit) != 0:i64)
        return 0:i64
    XmlOptionItemsRequestHelperFactory__sinit = 1:i64
    (Object__clinit)
    XmlOptionItemsRequestHelperFactory__sv_CLASSNAME = (jr_str "admin.taghelpers.XmlOptionItemsRequestHelper")
    XmlOptionItemsRequestHelperFactory__sv_FACTORYNAME = (jr_str "XmlOptionHelperFactory")
    return 0:i64
# jsig XmlOptionItemsRequestHelperFactory__initFields i64 -> i64
fn XmlOptionItemsRequestHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XmlOptionItemsRequestHelperFactory__init_0 i64 -> i64
fn XmlOptionItemsRequestHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelperFactory__initFields this)
    return 0:i64
# jsig XmlOptionItemsRequestHelperFactory__new_0 -> i64
fn XmlOptionItemsRequestHelperFactory__new_0 ()
    returning i64
    (XmlOptionItemsRequestHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_XmlOptionItemsRequestHelperFactory) (deref jsize_XmlOptionItemsRequestHelperFactory))
    (XmlOptionItemsRequestHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlOptionItemsRequestHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn XmlOptionItemsRequestHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (XmlOptionItemsRequestHelperFactory__uget_FACTORYNAME this) (XmlOptionItemsRequestHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_pageContext))

