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
# jclass UploadFileServlet extends HttpServlet
# jfield UploadFileServlet logUtil commonStrings requestHashMap fileName
global UploadFileServlet__sinit = 0:i64
# jsig UploadFileServlet__clinit -> i64
fn UploadFileServlet__clinit ()
    returning i64
    if ((deref UploadFileServlet__sinit) != 0:i64)
        return 0:i64
    UploadFileServlet__sinit = 1:i64
    (HttpServlet__clinit)
    return 0:i64
# jsig UploadFileServlet__initFields i64 -> i64
fn UploadFileServlet__initFields (this)
    returning i64
    let this = (jI this)
    (UploadFileServlet__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UploadFileServlet__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UploadFileServlet__init_0 i64 -> i64
fn UploadFileServlet__init_0 (this)
    returning i64
    let this = (jI this)
    (HttpServlet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UploadFileServlet__initFields this)
# jsig UploadFileServlet__new_0 -> i64
fn UploadFileServlet__new_0 ()
    returning i64
    (UploadFileServlet__clinit)
    local this : i64 = (jnew (deref jcid_UploadFileServlet) (deref jsize_UploadFileServlet))
    (UploadFileServlet__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UploadFileServlet__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn UploadFileServlet__m_processRequest_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    let p_response = (jI p_response)
    local l_request : i64 = p_request
    local l_response : i64 = p_response
    local l_isError : i64 = 0:i64
    local l_inputStream : i64 = 0:i64
    loop ()
        (jm_init_1__hO__xHttpServletRequest (BlisketServletUtil__s_getInstance_0) (deref l_request))
        if ((deref jexc) != 0:i64)
            break;
        (UploadFileServlet__uset_requestHashMap this (jm_toHashMap_0 (MultipartRequestParams__new_1 (deref l_request))))
        if ((deref jexc) != 0:i64)
            break;
        local l_filePath : i64 = (jm_get_1__hS (UploadFileServlet__uget_requestHashMap this) (jgetf_UPLOAD_TO_FILE_PATH (FileUploadData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_filePath) == 0:i64)))
            l_isError = 1:i64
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
                (jm_saveFile_1__hS this (deref l_filePath))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setContentType_1__hS (deref l_response) (jr_str "text/plain"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_write_1__hU (jm_getOutputStream_0 (deref l_response)) (jm_getBytes_0 (jr_str "OK!")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                l_isError = 1:i64
                (jm_sendError_2__hUS (deref l_response) (HttpServletResponse__sget_SC_UNAUTHORIZED) (jr_str "You are not Authorized"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            l_isError = 1:i64
            (jm_sendError_2__hUS (deref l_response) (HttpServletResponse__sget_SC_UNAUTHORIZED) (jr_str "Please Login"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UploadFileServlet__uget_logUtil this) (jgetf_EXCEPTION (UploadFileServlet__uget_commonStrings this)) this (jr_str "processRequest()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        l_isError = 1:i64
        (jm_sendError_1__hU (deref l_response) (HttpServletResponse__sget_SC_NOT_FOUND))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N73499 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jnot (deref l_isError)))
        (jm_close_1__hU (StreamUtil__s_getInstance_0) (jm_getOutputStream_0 (deref l_response)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_close_1__hO__xInputStream (StreamUtil__s_getInstance_0) (deref l_inputStream))))
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73499)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UploadFileServlet__m_saveFile_1__pS i64 i64 -> i64
fn UploadFileServlet__m_saveFile_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_fileOutputStream : i64 = 0:i64
    loop ()
        local l_fileItem : i64 = (jm_get_1__hS (UploadFileServlet__uget_requestHashMap this) (jgetf_FILE_DATA (FileUploadData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_fileItem) != 0:i64))) and (jt (jb ((jm_getSize_0 (deref l_fileItem)) > 1:i64))))))
            (UploadFileServlet__uset_fileName this (jm_generateFileName_1__hS (HttpRequestUtil__s_getInstance_0) (jm_getName_0 (deref l_fileItem))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jm_endsWith_1__hS (deref l_filePath) (jr_str "/"))) or (jt (jm_endsWith_1__hS (deref l_filePath) (jr_str "\\"))))))
                l_filePath = (jr_concat (deref l_filePath) (UploadFileServlet__uget_fileName this))
                _;
            local l_file : i64 = (AbFile__s_createAbFile_1__hS (jr_concat (URLGLOBALS__s_getWebappPath_0) (deref l_filePath)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Uploaded File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (UploadFileServlet__uget_fileName this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " New File: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (UploadFileServlet__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "saveFile()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (HttpFileUploadUtil__s_log_1__hO__xFileItem (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_byteArray : i64 = (jm_get_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isFile_0 (deref l_file)))
                (jm_delete_0 (deref l_file))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_createNewFile_0 (deref l_file))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_fileOutputStream = (AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            (jm_write_1__hA__xbyteA (deref l_fileOutputStream) (deref l_byteArray))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    local jsave_N74692 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_fileOutputStream) != 0:i64)))
        (jm_close_0 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N74692)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UploadFileServlet__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn UploadFileServlet__m_doGet_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
# jsig UploadFileServlet__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse i64 i64 i64 -> i64
fn UploadFileServlet__m_doPost_2__pOO__xHttpServletRequest_HttpServletResponse (this p_request p_response)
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
# jsig UploadFileServlet__m_getServletInfo_0 i64 -> i64
fn UploadFileServlet__m_getServletInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Upload Cloud Files")

