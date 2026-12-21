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
# jclass PaymentGatewayHelperFactory extends Object implements TagHelperFactoryInterface
global PaymentGatewayHelperFactory__sinit = 0:i64
global PaymentGatewayHelperFactory__sv_CLASSNAME = 0:i64
# jsig PaymentGatewayHelperFactory__sget_CLASSNAME -> i64
fn PaymentGatewayHelperFactory__sget_CLASSNAME ()
    returning i64
    (PaymentGatewayHelperFactory__clinit)
    return (deref PaymentGatewayHelperFactory__sv_CLASSNAME)
# jsig PaymentGatewayHelperFactory__sset_CLASSNAME i64 -> i64
fn PaymentGatewayHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayHelperFactory__clinit)
    PaymentGatewayHelperFactory__sv_CLASSNAME = v
    return v
global PaymentGatewayHelperFactory__sv_FACTORYNAME = 0:i64
# jsig PaymentGatewayHelperFactory__sget_FACTORYNAME -> i64
fn PaymentGatewayHelperFactory__sget_FACTORYNAME ()
    returning i64
    (PaymentGatewayHelperFactory__clinit)
    return (deref PaymentGatewayHelperFactory__sv_FACTORYNAME)
# jsig PaymentGatewayHelperFactory__sset_FACTORYNAME i64 -> i64
fn PaymentGatewayHelperFactory__sset_FACTORYNAME (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayHelperFactory__clinit)
    PaymentGatewayHelperFactory__sv_FACTORYNAME = v
    return v
# jsig PaymentGatewayHelperFactory__clinit -> i64
fn PaymentGatewayHelperFactory__clinit ()
    returning i64
    if ((deref PaymentGatewayHelperFactory__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayHelperFactory__sinit = 1:i64
    (Object__clinit)
    PaymentGatewayHelperFactory__sv_CLASSNAME = (jr_str "admin.taghelpers.PaymentGatewayHelper")
    PaymentGatewayHelperFactory__sv_FACTORYNAME = (jr_str "PaymentGatewayFactory")
    return 0:i64
# jsig PaymentGatewayHelperFactory__initFields i64 -> i64
fn PaymentGatewayHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentGatewayHelperFactory__init_0 i64 -> i64
fn PaymentGatewayHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayHelperFactory__initFields this)
    return 0:i64
# jsig PaymentGatewayHelperFactory__new_0 -> i64
fn PaymentGatewayHelperFactory__new_0 ()
    returning i64
    (PaymentGatewayHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayHelperFactory) (deref jsize_PaymentGatewayHelperFactory))
    (PaymentGatewayHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext i64 i64 i64 -> i64
fn PaymentGatewayHelperFactory__m_getInstance_2__pOO__xHashMap_PageContext (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    return (HelperFactory__s_getInstance_4__hSSOO__xString_String_HashMap_PageContext (PaymentGatewayHelperFactory__uget_FACTORYNAME this) (PaymentGatewayHelperFactory__uget_CLASSNAME this) (deref l_hashMap) (deref l_pageContext))

