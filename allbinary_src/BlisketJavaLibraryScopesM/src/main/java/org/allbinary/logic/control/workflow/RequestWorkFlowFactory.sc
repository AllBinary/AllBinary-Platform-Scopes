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
# jclass RequestWorkFlowFactory extends Object
global RequestWorkFlowFactory__sinit = 0:i64
# jsig RequestWorkFlowFactory__clinit -> i64
fn RequestWorkFlowFactory__clinit ()
    returning i64
    if ((deref RequestWorkFlowFactory__sinit) != 0:i64)
        return 0:i64
    RequestWorkFlowFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RequestWorkFlowFactory__initFields i64 -> i64
fn RequestWorkFlowFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RequestWorkFlowFactory__init_0 i64 -> i64
fn RequestWorkFlowFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RequestWorkFlowFactory__initFields this)
    return 0:i64
# jsig RequestWorkFlowFactory__new_0 -> i64
fn RequestWorkFlowFactory__new_0 ()
    returning i64
    (RequestWorkFlowFactory__clinit)
    local this : i64 = (jnew (deref jcid_RequestWorkFlowFactory) (deref jsize_RequestWorkFlowFactory))
    (RequestWorkFlowFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RequestWorkFlowFactory__s_getInstance_4__pOOOO i64 i64 i64 i64 -> i64
fn RequestWorkFlowFactory__s_getInstance_4__pOOOO (p_request p_response p_servletConfig p_servletContext)
    returning i64
    let p_request = (jI p_request)
    let p_response = (jI p_response)
    let p_servletConfig = (jI p_servletConfig)
    let p_servletContext = (jI p_servletContext)
    (RequestWorkFlowFactory__clinit)
    local l_request : i64 = p_request
    local l_response : i64 = p_response
    local l_servletConfig : i64 = p_servletConfig
    local l_servletContext : i64 = p_servletContext
    local l_httpRequest : i64 = (deref l_request)
    local l_requestCommand : i64 = (jm_getPathInfo_0 (deref l_httpRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_indexOf_1__hS (deref l_requestCommand) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_substring_2__hII (deref l_requestCommand) 0:i64 (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_requestName : i64 = (jm_substring_2__hII (deref l_requestCommand) (deref l_index) (jm_length_0 (deref l_requestCommand)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_2__hSS (jm_create2_0 (WorkFlowEntityFactory__s_getInstance_0)) (deref l_requestName) (deref l_storeName))
# jsig RequestWorkFlowFactory__s_getInstance_2__pOO i64 i64 -> i64
fn RequestWorkFlowFactory__s_getInstance_2__pOO (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (RequestWorkFlowFactory__clinit)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    local l_workFlowName : i64 = (jm_getParameter_1__hS (jm_getRequest_0 (deref l_pageContext)) (jgetf_NAME (WorkFlowData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_weblisketSession : i64 = (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_getStoreName_0 (deref l_weblisketSession))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_2__hSS (jm_create2_0 (WorkFlowEntityFactory__s_getInstance_0)) (deref l_workFlowName) (deref l_storeName))

