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
# jclass XmlOptionItemsHelperFactory extends Object implements TagHelperFactoryInterface
global XmlOptionItemsHelperFactory__sinit = 0:i64
global XmlOptionItemsHelperFactory__sv_CLASSNAME = 0:i64
# jsig XmlOptionItemsHelperFactory__sget_CLASSNAME -> i64
fn XmlOptionItemsHelperFactory__sget_CLASSNAME ()
    returning i64
    (XmlOptionItemsHelperFactory__clinit)
    return (deref XmlOptionItemsHelperFactory__sv_CLASSNAME)
# jsig XmlOptionItemsHelperFactory__sset_CLASSNAME i64 -> i64
fn XmlOptionItemsHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemsHelperFactory__clinit)
    XmlOptionItemsHelperFactory__sv_CLASSNAME = v
    return v
global XmlOptionItemsHelperFactory__sv_FACTORYNAME = 0:i64
# jsig XmlOptionItemsHelperFactory__sget_FACTORYNAME -> i64
fn XmlOptionItemsHelperFactory__sget_FACTORYNAME ()
    returning i64
    (XmlOptionItemsHelperFactory__clinit)
    return (deref XmlOptionItemsHelperFactory__sv_FACTORYNAME)
# jsig XmlOptionItemsHelperFactory__sset_FACTORYNAME i64 -> i64
fn XmlOptionItemsHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (XmlOptionItemsHelperFactory__clinit)
    XmlOptionItemsHelperFactory__sv_FACTORYNAME = v
    return v
# jsig XmlOptionItemsHelperFactory__clinit -> i64
fn XmlOptionItemsHelperFactory__clinit ()
    returning i64
    if ((deref XmlOptionItemsHelperFactory__sinit) != 0:i64)
        return 0:i64
    XmlOptionItemsHelperFactory__sinit = 1:i64
    (Object__clinit)
    XmlOptionItemsHelperFactory__sv_CLASSNAME = (jr_str "admin.taghelpers.XmlOptionItemsHelper")
    XmlOptionItemsHelperFactory__sv_FACTORYNAME = (jr_str "XmlOptionHelperFactory")
    return 0:i64
# jsig XmlOptionItemsHelperFactory__initFields i64 -> i64
fn XmlOptionItemsHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XmlOptionItemsHelperFactory__init_0 i64 -> i64
fn XmlOptionItemsHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsHelperFactory__initFields this)
    return 0:i64
# jsig XmlOptionItemsHelperFactory__new_0 -> i64
fn XmlOptionItemsHelperFactory__new_0 ()
    returning i64
    (XmlOptionItemsHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_XmlOptionItemsHelperFactory) (deref jsize_XmlOptionItemsHelperFactory))
    (XmlOptionItemsHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlOptionItemsHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn XmlOptionItemsHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (XmlOptionItemsHelperFactory__uget_FACTORYNAME this) (XmlOptionItemsHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_pageContext))

