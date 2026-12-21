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
# jpackage org.allbinary.servlet
# jclass MagicalImageServlet extends HttpServlet
# jfield MagicalImageServlet logUtil commonStrings
global MagicalImageServlet__sinit = 0:i64
# jsig MagicalImageServlet__clinit -> i64
fn MagicalImageServlet__clinit ()
    returning i64
    if ((deref MagicalImageServlet__sinit) != 0:i64)
        return 0:i64
    MagicalImageServlet__sinit = 1:i64
    (HttpServlet__clinit)
    return 0:i64
# jsig MagicalImageServlet__initFields i64 -> i64
fn MagicalImageServlet__initFields (this)
    returning i64
    let this = (jI this)
    (MagicalImageServlet__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MagicalImageServlet__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MagicalImageServlet__init_0 i64 -> i64
fn MagicalImageServlet__init_0 (this)
    returning i64
    let this = (jI this)
    (HttpServlet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MagicalImageServlet__initFields this)
# jsig MagicalImageServlet__new_0 -> i64
fn MagicalImageServlet__new_0 ()
    returning i64
    (MagicalImageServlet__clinit)
    local this : i64 = (jnew (deref jcid_MagicalImageServlet) (deref jsize_MagicalImageServlet))
    (MagicalImageServlet__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MagicalImageServlet__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn MagicalImageServlet__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    let p_response = (jI p_response)
    local l_request : i64 = p_request
    local l_response : i64 = p_response
    local l_inputStream : i64 = 0:i64
    loop ()
        (jm_init_1__hO__xHttpServletRequest (BlisketServletUtil__s_getInstance_0) (deref l_request))
        if ((deref jexc) != 0:i64)
            break;
        local l_requestURI : i64 = (jm_getRequestURI_0 (deref l_request))
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (AbFile__s_createAbFile_1__hS (jr_concat (URLGLOBALS__s_getWebappPath_0) (deref l_requestURI)))
        if ((deref jexc) != 0:i64)
            break;
        l_inputStream = (jm_getFileAnyWhere_1__hO__xAbFile (CloudStreamUtil__s_getInstance_0) (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_outputStream : i64 = (ByteArrayOutputStream__new_1 8000:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_byteArray : i64 = (jm_getByteArray_3__hOOA__xInputStream_ByteArrayOutputStream_byteA (StreamUtil__s_getInstance_0) (deref l_inputStream) (deref l_outputStream) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setContentType_1__hS (deref l_response) (jr_str "image/jpeg;charset=utf-8"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_1__hA__xbyteA (jm_getOutputStream_0 (deref l_response)) (deref l_byteArray))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (MagicalImageServlet__uget_logUtil this) (jgetf_EXCEPTION (MagicalImageServlet__uget_commonStrings this)) this (jr_str "processRequest()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local jsave_N71279 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hU (StreamUtil__s_getInstance_0) (jm_getOutputStream_0 (deref l_response)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_close_1__hO__xInputStream (StreamUtil__s_getInstance_0) (deref l_inputStream))))
        (jm_sendError_1__hU (deref l_response) (HttpServletResponse__sget_SC_NOT_FOUND))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N71279)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MagicalImageServlet__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn MagicalImageServlet__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
# jsig MagicalImageServlet__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn MagicalImageServlet__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
# jsig MagicalImageServlet__m_getServletInfo_0 i64 -> i64
fn MagicalImageServlet__m_getServletInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Serves Up Image From Local or Cloud")

