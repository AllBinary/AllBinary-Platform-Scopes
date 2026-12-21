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
# jpackage org.allbinary.servlet.file
# jclass DownloadFileServlet extends HttpServlet
# jfield DownloadFileServlet logUtil commonStrings DOWNLOAD DEFAULT_BUFFER_SIZE
global DownloadFileServlet__sinit = 0:i64
# jsig DownloadFileServlet__clinit -> i64
fn DownloadFileServlet__clinit ()
    returning i64
    if ((deref DownloadFileServlet__sinit) != 0:i64)
        return 0:i64
    DownloadFileServlet__sinit = 1:i64
    (HttpServlet__clinit)
    return 0:i64
# jsig DownloadFileServlet__initFields i64 -> i64
fn DownloadFileServlet__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadFileServlet__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadFileServlet__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadFileServlet__uset_DOWNLOAD this (jr_str "download"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadFileServlet__uset_DEFAULT_BUFFER_SIZE this 16384:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadFileServlet__init_0 i64 -> i64
fn DownloadFileServlet__init_0 (this)
    returning i64
    let this = (jI this)
    (HttpServlet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DownloadFileServlet__initFields this)
# jsig DownloadFileServlet__new_0 -> i64
fn DownloadFileServlet__new_0 ()
    returning i64
    (DownloadFileServlet__clinit)
    local this : i64 = (jnew (deref jcid_DownloadFileServlet) (deref jsize_DownloadFileServlet))
    (DownloadFileServlet__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadFileServlet__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn DownloadFileServlet__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
        local l_requestPath : i64 = (jm_getRequestURI_0 (deref l_request))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_requestPath) == 0:i64)))
            (jm_sendError_1__hU (deref l_response) (HttpServletResponse__sget_SC_NOT_FOUND))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_beginIndex : i64 = (jm_indexOf_1__hS (deref l_requestPath) (DownloadFileServlet__uget_DOWNLOAD this))
        if ((deref jexc) != 0:i64)
            break;
        local l_filePath : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_beginIndex) >= 0:i64)))
            l_filePath = (jm_substring_1__hI (deref l_requestPath) (ji ((deref l_beginIndex) + (jm_length_0 (DownloadFileServlet__uget_DOWNLOAD this)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_sendError_1__hU (deref l_response) (HttpServletResponse__sget_SC_NOT_FOUND))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_file : i64 = (AbFile__s_createAbFile_1__hS (jr_concat (URLGLOBALS__s_getWebappPath_0) (deref l_filePath)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_exists_0 (deref l_file))))
            (jm_sendError_1__hU (deref l_response) (HttpServletResponse__sget_SC_NOT_FOUND))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_authenticationHelper : i64 = (jm_getInstance_2__hOO__xHashMap_HttpServletRequest (AuthenticationHelperFactory__new_0) (deref l_hashMap) (deref l_request))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isAuthenticated_0 (deref l_authenticationHelper)))
            if (jt (jm_isAuthorized_2__hOS__xAuthenticationHelper_String (AuthenticationHelperUtil__s_getInstance_0) (deref l_authenticationHelper) (deref l_filePath)))
                l_inputStream = (jm_getFile_1__hO__xAbFile (CloudStreamUtil__s_getInstance_0) (deref l_file))
                if ((deref jexc) != 0:i64)
                    break;
                local l_contentType : i64 = (jm_getMimeType_1__hS (DownloadFileServlet__u_getServletContext_0 this) (jm_getName_0 (deref l_file)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_contentType) == 0:i64)))
                    l_contentType = (jr_str "application/octet-stream")
                    _;
                (jm_reset_0 (deref l_response))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setBufferSize_1__hI (deref l_response) (DownloadFileServlet__uget_DEFAULT_BUFFER_SIZE this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setContentType_1__hS (deref l_response) (deref l_contentType))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setHeader_2__hSS (deref l_response) (jr_str "Content-Length") (jr_strOfLong (jm_length_0 (deref l_file))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "attachment; filename=\""))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_file)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_QUOTE (CommonSeps__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setHeader_2__hSS (deref l_response) (jr_str "Content-Disposition") (jm_toString_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_get_3__hOUA (StreamUtil__s_getInstance_0) (deref l_inputStream) (jm_getOutputStream_0 (deref l_response)) (jr_newArray 16348:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_sendError_2__hUS (deref l_response) (HttpServletResponse__sget_SC_UNAUTHORIZED) (jr_str "You are not Authorized"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_sendError_2__hUS (deref l_response) (HttpServletResponse__sget_SC_UNAUTHORIZED) (jr_str "Please Login"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadFileServlet__uget_logUtil this) (jgetf_EXCEPTION (DownloadFileServlet__uget_commonStrings this)) this (jr_str "processRequest()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_sendError_1__hU (deref l_response) (HttpServletResponse__sget_SC_NOT_FOUND))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N72801 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hU (StreamUtil__s_getInstance_0) (jm_getOutputStream_0 (deref l_response)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_close_1__hO__xInputStream (StreamUtil__s_getInstance_0) (deref l_inputStream))))
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N72801)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadFileServlet__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn DownloadFileServlet__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
# jsig DownloadFileServlet__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn DownloadFileServlet__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
# jsig DownloadFileServlet__m_getServletInfo_0 i64 -> i64
fn DownloadFileServlet__m_getServletInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Serves Up Cloud Files")

