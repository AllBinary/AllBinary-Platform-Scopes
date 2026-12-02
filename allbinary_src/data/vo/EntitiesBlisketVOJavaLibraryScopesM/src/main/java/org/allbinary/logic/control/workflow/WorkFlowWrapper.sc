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
# jclass WorkFlowWrapper extends Object implements WorkFlowInterface
# jfield WorkFlowWrapper logUtil commonStrings anyType
global WorkFlowWrapper__sinit = 0:i64
# jsig WorkFlowWrapper__clinit -> i64
fn WorkFlowWrapper__clinit ()
    returning i64
    if ((deref WorkFlowWrapper__sinit) != 0:i64)
        return 0:i64
    WorkFlowWrapper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WorkFlowWrapper__initFields i64 -> i64
fn WorkFlowWrapper__initFields (this)
    returning i64
    let this = (jI this)
    (WorkFlowWrapper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowWrapper__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowWrapper__init_1 i64 i64 -> i64
fn WorkFlowWrapper__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowWrapper__initFields this)
    (WorkFlowWrapper__uset_anyType this (deref l_anyType))
    return 0:i64
# jsig WorkFlowWrapper__new_1 i64 -> i64
fn WorkFlowWrapper__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (WorkFlowWrapper__clinit)
    local this : i64 = (jnew (deref jcid_WorkFlowWrapper) (deref jsize_WorkFlowWrapper))
    (WorkFlowWrapper__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkFlowWrapper__m_getWorkFlowObject_0 i64 -> i64
fn WorkFlowWrapper__m_getWorkFlowObject_0 (this)
    returning i64
    let this = (jI this)
    return (WorkFlowWrapper__uget_anyType this)
# jsig WorkFlowWrapper__m_getName_0 i64 -> i64
fn WorkFlowWrapper__m_getName_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (WorkFlowWrapper__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "getName") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (WorkFlowWrapper__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Reflection Exception")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowWrapper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowWrapper__uget_commonStrings this)) this (jr_str "getName()") (deref l_e))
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
# jsig WorkFlowWrapper__m_getStoreName_0 i64 -> i64
fn WorkFlowWrapper__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (WorkFlowWrapper__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jr_str "getStoreName") 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (WorkFlowWrapper__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Reflection Exception")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowWrapper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowWrapper__uget_commonStrings this)) this (jr_str "getStoreName()") (deref l_e))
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
# jsig WorkFlowWrapper__m_process_0 i64 -> i64
fn WorkFlowWrapper__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_helperClass : i64 = (jr_classNameOf (WorkFlowWrapper__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_helperClass) (jgetf_PROCESS (WorkFlowWrapper__uget_commonStrings this)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (WorkFlowWrapper__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Reflection Exception")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowWrapper__uget_logUtil this) (jgetf_EXCEPTION (WorkFlowWrapper__uget_commonStrings this)) this (jgetf_PROCESS (WorkFlowWrapper__uget_commonStrings this)) (deref l_e))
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

