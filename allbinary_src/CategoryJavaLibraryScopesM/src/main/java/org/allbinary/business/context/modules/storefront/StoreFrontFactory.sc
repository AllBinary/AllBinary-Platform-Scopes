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
# jpackage org.allbinary.business.context.modules.storefront
# jclass StoreFrontFactory extends Object
global StoreFrontFactory__sinit = 0:i64
# jsig StoreFrontFactory__clinit -> i64
fn StoreFrontFactory__clinit ()
    returning i64
    if ((deref StoreFrontFactory__sinit) != 0:i64)
        return 0:i64
    StoreFrontFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontFactory__initFields i64 -> i64
fn StoreFrontFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontFactory__init_0 i64 -> i64
fn StoreFrontFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontFactory__initFields this)
    return 0:i64
# jsig StoreFrontFactory__new_0 -> i64
fn StoreFrontFactory__new_0 ()
    returning i64
    (StoreFrontFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontFactory) (deref jsize_StoreFrontFactory))
    (StoreFrontFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontFactory__s_getInstance_1__pS i64 -> i64
fn StoreFrontFactory__s_getInstance_1__pS (p_storeName)
    returning i64
    let p_storeName = (jI p_storeName)
    (StoreFrontFactory__clinit)
    local l_storeName : i64 = p_storeName
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_storeFronts : i64 = (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getStoreFrontInterface_1__hS (deref l_storeFronts) (deref l_storeName))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "StoreFrontFactory") (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

