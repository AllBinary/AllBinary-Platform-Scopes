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
# jpackage taghelpers
# jclass StoreTagWorkFlowHelper extends TagHelper
# jfield StoreTagWorkFlowHelper logUtil abeClientInformation storeWorkFlowInterface
global StoreTagWorkFlowHelper__sinit = 0:i64
# jsig StoreTagWorkFlowHelper__clinit -> i64
fn StoreTagWorkFlowHelper__clinit ()
    returning i64
    if ((deref StoreTagWorkFlowHelper__sinit) != 0:i64)
        return 0:i64
    StoreTagWorkFlowHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig StoreTagWorkFlowHelper__initFields i64 -> i64
fn StoreTagWorkFlowHelper__initFields (this)
    returning i64
    let this = (jI this)
    (StoreTagWorkFlowHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreTagWorkFlowHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreTagWorkFlowHelper__init_2 i64 i64 i64 -> i64
fn StoreTagWorkFlowHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreTagWorkFlowHelper__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreTagWorkFlowHelper__uget_logUtil this) (jr_concat (jr_str "Properties: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "StoreTagWorkFlowHelper()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (StoreTagWorkFlowHelper__uset_storeWorkFlowInterface this (jm_getInstance_3__hOOO (StoreTagWorkFlowFactory__s_getInstance_0) (StoreTagWorkFlowHelper__uget_abeClientInformation this) (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreTagWorkFlowHelper__new_2 i64 i64 -> i64
fn StoreTagWorkFlowHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (StoreTagWorkFlowHelper__clinit)
    local this : i64 = (jnew (deref jcid_StoreTagWorkFlowHelper) (deref jsize_StoreTagWorkFlowHelper))
    (StoreTagWorkFlowHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreTagWorkFlowHelper__m_process_0 i64 -> i64
fn StoreTagWorkFlowHelper__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreTagWorkFlowHelper__uget_logUtil this) (jr_str "Process") this (jgetf_PROCESS (StoreTagWorkFlowHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_process_0 (StoreTagWorkFlowHelper__uget_storeWorkFlowInterface this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to process workflow: ")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreTagWorkFlowHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreTagWorkFlowHelper__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

