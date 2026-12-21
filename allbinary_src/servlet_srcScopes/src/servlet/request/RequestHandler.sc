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
# jpackage servlet.request
# jclass RequestHandler extends HttpServlet
# jfield RequestHandler logUtil
global RequestHandler__sinit = 0:i64
# jsig RequestHandler__clinit -> i64
fn RequestHandler__clinit ()
    returning i64
    if ((deref RequestHandler__sinit) != 0:i64)
        return 0:i64
    RequestHandler__sinit = 1:i64
    (HttpServlet__clinit)
    return 0:i64
# jsig RequestHandler__initFields i64 -> i64
fn RequestHandler__initFields (this)
    returning i64
    let this = (jI this)
    (RequestHandler__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestHandler__init_0 i64 -> i64
fn RequestHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (HttpServlet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RequestHandler__initFields this)
# jsig RequestHandler__new_0 -> i64
fn RequestHandler__new_0 ()
    returning i64
    (RequestHandler__clinit)
    local this : i64 = (jnew (deref jcid_RequestHandler) (deref jsize_RequestHandler))
    (RequestHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RequestHandler__m_init_1__pO__xServletConfig i64 i64 -> i64
fn RequestHandler__m_init_1__pO__xServletConfig (this p_config)
    returning i64
    let this = (jI this)
    let p_config = (jI p_config)
    local l_config : i64 = p_config
    (HttpServlet__m_init_1__hO__xServletConfig this (deref l_config))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestHandler__m_destroy_0 i64 -> i64
fn RequestHandler__m_destroy_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RequestHandler__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn RequestHandler__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    let p_response = (jI p_response)
    local l_request : i64 = p_request
    local l_response : i64 = p_response
    loop ()
        (jm_setContentType_1__hS (deref l_response) (jr_str "text/html"))
        if ((deref jexc) != 0:i64)
            break;
        local l_out : i64 = (jm_getWriter_0 (deref l_response))
        if ((deref jexc) != 0:i64)
            break;
        local l_workflowInterface : i64 = (RequestWorkFlowFactory__s_getInstance_4__hOOUU (deref l_request) (deref l_response) (jm_getServletConfig_0 this) (jm_getServletContext_0 this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_workflowInterface) != 0:i64)))
            (jm_print_1__hU (deref l_out) (jm_process_0 (deref l_workflowInterface)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_flush_0 (deref l_out))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_out))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SERVLETERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RequestHandler__uget_logUtil this) (jr_str "Servlet LicensingException") this (jr_str "processRequest()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_sendRedirect_1__hU (deref l_response) (jgetf_LICENSEERRORPAGE (jgetf_URLGLOBALS (jgetf_globals (RequestHandler__uget_abcs this)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SERVLETERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (RequestHandler__uget_logUtil this) (jr_str "Servlet Exception") this (jr_str "processRequest()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_sendRedirect_1__hU (deref l_response) (jgetf_ERRORPAGE (jgetf_URLGLOBALS (jgetf_globals (RequestHandler__uget_abcs this)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestHandler__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn RequestHandler__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    let p_response = (jI p_response)
    local l_request : i64 = p_request
    local l_response : i64 = p_response
    (jm_processRequest_2__hOO__xHttpServletRequest_HttpServletResponse this (deref l_request) (deref l_response))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestHandler__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn RequestHandler__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    let p_response = (jI p_response)
    local l_request : i64 = p_request
    local l_response : i64 = p_response
    (jm_processRequest_2__hOO__xHttpServletRequest_HttpServletResponse this (deref l_request) (deref l_response))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RequestHandler__m_getServletInfo_0 i64 -> i64
fn RequestHandler__m_getServletInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "WorkFlow Request Handler")

