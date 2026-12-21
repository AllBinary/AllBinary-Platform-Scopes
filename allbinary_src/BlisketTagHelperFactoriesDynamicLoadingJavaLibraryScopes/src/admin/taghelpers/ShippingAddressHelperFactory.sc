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
# jclass ShippingAddressHelperFactory extends Object implements TagHelperFactoryInterface
global ShippingAddressHelperFactory__sinit = 0:i64
global ShippingAddressHelperFactory__sv_CLASSNAME = 0:i64
# jsig ShippingAddressHelperFactory__sget_CLASSNAME -> i64
fn ShippingAddressHelperFactory__sget_CLASSNAME ()
    returning i64
    (ShippingAddressHelperFactory__clinit)
    return (deref ShippingAddressHelperFactory__sv_CLASSNAME)
# jsig ShippingAddressHelperFactory__sset_CLASSNAME i64 -> i64
fn ShippingAddressHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (ShippingAddressHelperFactory__clinit)
    ShippingAddressHelperFactory__sv_CLASSNAME = v
    return v
global ShippingAddressHelperFactory__sv_FACTORYNAME = 0:i64
# jsig ShippingAddressHelperFactory__sget_FACTORYNAME -> i64
fn ShippingAddressHelperFactory__sget_FACTORYNAME ()
    returning i64
    (ShippingAddressHelperFactory__clinit)
    return (deref ShippingAddressHelperFactory__sv_FACTORYNAME)
# jsig ShippingAddressHelperFactory__sset_FACTORYNAME i64 -> i64
fn ShippingAddressHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (ShippingAddressHelperFactory__clinit)
    ShippingAddressHelperFactory__sv_FACTORYNAME = v
    return v
# jsig ShippingAddressHelperFactory__clinit -> i64
fn ShippingAddressHelperFactory__clinit ()
    returning i64
    if ((deref ShippingAddressHelperFactory__sinit) != 0:i64)
        return 0:i64
    ShippingAddressHelperFactory__sinit = 1:i64
    (Object__clinit)
    ShippingAddressHelperFactory__sv_CLASSNAME = (jr_str "admin.taghelpers.ShippingAddressHelper")
    ShippingAddressHelperFactory__sv_FACTORYNAME = (jr_str "ShippingAddressHelperFactory")
    return 0:i64
# jsig ShippingAddressHelperFactory__initFields i64 -> i64
fn ShippingAddressHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShippingAddressHelperFactory__init_0 i64 -> i64
fn ShippingAddressHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingAddressHelperFactory__initFields this)
    return 0:i64
# jsig ShippingAddressHelperFactory__new_0 -> i64
fn ShippingAddressHelperFactory__new_0 ()
    returning i64
    (ShippingAddressHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShippingAddressHelperFactory) (deref jsize_ShippingAddressHelperFactory))
    (ShippingAddressHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingAddressHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn ShippingAddressHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (ShippingAddressHelperFactory__uget_FACTORYNAME this) (ShippingAddressHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_pageContext))

