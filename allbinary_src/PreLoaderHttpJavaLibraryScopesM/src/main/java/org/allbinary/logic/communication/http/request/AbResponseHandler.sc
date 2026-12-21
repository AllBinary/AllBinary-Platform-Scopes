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
# jpackage org.allbinary.logic.communication.http.request
# jclass AbResponseHandler extends Object
# jfield AbResponseHandler logUtil
global AbResponseHandler__sinit = 0:i64
# jsig AbResponseHandler__clinit -> i64
fn AbResponseHandler__clinit ()
    returning i64
    if ((deref AbResponseHandler__sinit) != 0:i64)
        return 0:i64
    AbResponseHandler__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbResponseHandler__initFields i64 -> i64
fn AbResponseHandler__initFields (this)
    returning i64
    let this = (jI this)
    (AbResponseHandler__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbResponseHandler__init_0 i64 -> i64
fn AbResponseHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbResponseHandler__initFields this)
    return 0:i64
# jsig AbResponseHandler__new_0 -> i64
fn AbResponseHandler__new_0 ()
    returning i64
    (AbResponseHandler__clinit)
    local this : i64 = (jnew (deref jcid_AbResponseHandler) (deref jsize_AbResponseHandler))
    (AbResponseHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbResponseHandler__s_sendJspTagRedirect_2__pOO i64 i64 -> i64
fn AbResponseHandler__s_sendJspTagRedirect_2__pOO (p_pageContext p_e)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_e = (jI p_e)
    (AbResponseHandler__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_e : i64 = p_e
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Jsp Tag Exception") (jr_str "AbResponseHandler") (jr_str "sendJspRedirect()") (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AbResponseHandler__s_sendRedirect_2__hOS__xPageContext_String (deref l_pageContext) (jgetf_ERRORPAGE (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e2 : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LICENSINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Exception in Redirect Handling") (jr_str "AbResponseHandler") (jr_str "sendJspRedirect") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (JspTagException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbResponseHandler__s_sendServletRedirect_2__pOO i64 i64 -> i64
fn AbResponseHandler__s_sendServletRedirect_2__pOO (p_pageContext p_e)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_e = (jI p_e)
    (AbResponseHandler__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_e : i64 = p_e
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Jsp Tag Exception") (jr_str "AbResponseHandler") (jr_str "sendJspRedirect()") (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AbResponseHandler__s_sendRedirect_2__hOS__xPageContext_String (deref l_pageContext) (jgetf_ERRORPAGE (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e2 : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LICENSINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Exception in Redirect Handling") (jr_str "AbResponseHandler") (jr_str "sendJspRedirect") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (ServletException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbResponseHandler__s_sendJspTagLicensingRedirect_2__pOO i64 i64 -> i64
fn AbResponseHandler__s_sendJspTagLicensingRedirect_2__pOO (p_pageContext p_e)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_e = (jI p_e)
    (AbResponseHandler__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_e : i64 = p_e
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Licensing Exception") (jr_str "AbResponseHandler") (jr_str "sendJspTagLicensingRedirect()") (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AbResponseHandler__s_sendRedirect_2__hOS__xPageContext_String (deref l_pageContext) (jgetf_LICENSEERRORPAGE (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e2 : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LICENSINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Exception in Redirect Handling") (jr_str "AbResponseHandler") (jr_str "sendJspTagLicensingRedirect") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (JspTagException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbResponseHandler__s_sendServletLicensingRedirect_2__pOO i64 i64 -> i64
fn AbResponseHandler__s_sendServletLicensingRedirect_2__pOO (p_pageContext p_e)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_e = (jI p_e)
    (AbResponseHandler__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_e : i64 = p_e
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Licensing Exception") (jr_str "AbResponseHandler") (jr_str "sendServletLicensingRedirect()") (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AbResponseHandler__s_sendRedirect_2__hOS__xPageContext_String (deref l_pageContext) (jgetf_LICENSEERRORPAGE (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e2 : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LICENSINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSO__xString_String_String_Exception (deref l_logUtil) (jr_str "Exception in Redirect Handling") (jr_str "AbResponseHandler") (jr_str "sendServletLicensingRedirect") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (ServletException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbResponseHandler__s_sendRedirect_2__pOS i64 i64 -> i64
fn AbResponseHandler__s_sendRedirect_2__pOS (p_pageContext p_page)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_page = (jI p_page)
    (AbResponseHandler__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_page : i64 = p_page
    local l_request : i64 = (jm_getRequest_0 (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_response : i64 = (jm_getResponse_0 (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_requestDispatcher : i64 = (jm_getRequestDispatcher_1__hS (deref l_request) (deref l_page))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isCommitted_0 (deref l_response)))
        (jm_sendRedirect_1__hS (deref l_response) (deref l_page))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        loop ()
            (jm_forward_2__hOO__xHttpServletRequest_HttpServletResponse (deref l_requestDispatcher) (deref l_request) (deref l_response))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_print_1__hS (jm_getOut_0 (deref l_pageContext)) (jr_concat (jr_str "Error: ") (deref l_page)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

