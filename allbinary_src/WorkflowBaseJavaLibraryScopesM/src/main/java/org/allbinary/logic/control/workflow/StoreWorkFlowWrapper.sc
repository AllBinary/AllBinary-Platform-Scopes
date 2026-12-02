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
# jpackage org.allbinary.logic.control.workflow
# jclass StoreWorkFlowWrapper extends WorkFlowWrapper
# jfield StoreWorkFlowWrapper logUtil
global StoreWorkFlowWrapper__sinit = 0:i64
# jsig StoreWorkFlowWrapper__clinit -> i64
fn StoreWorkFlowWrapper__clinit ()
    returning i64
    if ((deref StoreWorkFlowWrapper__sinit) != 0:i64)
        return 0:i64
    StoreWorkFlowWrapper__sinit = 1:i64
    (WorkFlowWrapper__clinit)
    return 0:i64
# jsig StoreWorkFlowWrapper__initFields i64 -> i64
fn StoreWorkFlowWrapper__initFields (this)
    returning i64
    let this = (jI this)
    (StoreWorkFlowWrapper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreWorkFlowWrapper__init_1 i64 i64 -> i64
fn StoreWorkFlowWrapper__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (WorkFlowWrapper__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreWorkFlowWrapper__initFields this)
    return 0:i64
# jsig StoreWorkFlowWrapper__new_1 i64 -> i64
fn StoreWorkFlowWrapper__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (StoreWorkFlowWrapper__clinit)
    local this : i64 = (jnew (deref jcid_StoreWorkFlowWrapper) (deref jsize_StoreWorkFlowWrapper))
    (StoreWorkFlowWrapper__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreWorkFlowWrapper__m_getStoreName_0 i64 -> i64
fn StoreWorkFlowWrapper__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (jm_getWorkFlowObject_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "getStoreName") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hUN (deref l_method) (jm_getWorkFlowObject_0 this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Reflection Exception")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (StoreWorkFlowWrapper__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getStoreName()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (Exception__new_1 (deref l_error)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

