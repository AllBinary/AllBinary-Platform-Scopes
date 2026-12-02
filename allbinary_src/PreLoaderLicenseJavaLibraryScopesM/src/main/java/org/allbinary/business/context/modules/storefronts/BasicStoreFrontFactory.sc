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
# jpackage org.allbinary.business.context.modules.storefronts
# jclass BasicStoreFrontFactory extends Object
# jfield BasicStoreFrontFactory logUtil
global BasicStoreFrontFactory__sinit = 0:i64
global BasicStoreFrontFactory__sv_instance = 0:i64
# jsig BasicStoreFrontFactory__sget_instance -> i64
fn BasicStoreFrontFactory__sget_instance ()
    returning i64
    (BasicStoreFrontFactory__clinit)
    return (deref BasicStoreFrontFactory__sv_instance)
# jsig BasicStoreFrontFactory__sset_instance i64 -> i64
fn BasicStoreFrontFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicStoreFrontFactory__clinit)
    BasicStoreFrontFactory__sv_instance = v
    return v
# jsig BasicStoreFrontFactory__clinit -> i64
fn BasicStoreFrontFactory__clinit ()
    returning i64
    if ((deref BasicStoreFrontFactory__sinit) != 0:i64)
        return 0:i64
    BasicStoreFrontFactory__sinit = 1:i64
    (Object__clinit)
    BasicStoreFrontFactory__sv_instance = (BasicStoreFrontFactory__new_0)
    return 0:i64
# jsig BasicStoreFrontFactory__initFields i64 -> i64
fn BasicStoreFrontFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicStoreFrontFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicStoreFrontFactory__s_getInstance_0 -> i64
fn BasicStoreFrontFactory__s_getInstance_0 ()
    returning i64
    (BasicStoreFrontFactory__clinit)
    return (BasicStoreFrontFactory__sget_instance)
# jsig BasicStoreFrontFactory__init_0 i64 -> i64
fn BasicStoreFrontFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFrontFactory__initFields this)
    return 0:i64
# jsig BasicStoreFrontFactory__new_0 -> i64
fn BasicStoreFrontFactory__new_0 ()
    returning i64
    (BasicStoreFrontFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicStoreFrontFactory) (deref jsize_BasicStoreFrontFactory))
    (BasicStoreFrontFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicStoreFrontFactory__m_getInstance_1__pS i64 i64 -> i64
fn BasicStoreFrontFactory__m_getInstance_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    loop ()
        local l_storeFronts : i64 = (BasicStoreFrontsEntity__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getStoreFrontInterface_1__hS (deref l_storeFronts) (deref l_storeName))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (BasicStoreFrontFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

