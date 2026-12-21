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
# jclass MultipartRequestParams extends RequestParams
# jfield MultipartRequestParams logUtil special
global MultipartRequestParams__sinit = 0:i64
# jsig MultipartRequestParams__clinit -> i64
fn MultipartRequestParams__clinit ()
    returning i64
    if ((deref MultipartRequestParams__sinit) != 0:i64)
        return 0:i64
    MultipartRequestParams__sinit = 1:i64
    (RequestParams__clinit)
    return 0:i64
# jsig MultipartRequestParams__initFields i64 -> i64
fn MultipartRequestParams__initFields (this)
    returning i64
    let this = (jI this)
    (MultipartRequestParams__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipartRequestParams__uset_special this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParams__init_1 i64 i64 -> i64
fn MultipartRequestParams__init_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (RequestParams__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipartRequestParams__initFields this)
    (jm_processMultipartRequest_1__hO__xHttpServletRequest this (deref l_request))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParams__new_1 i64 -> i64
fn MultipartRequestParams__new_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (MultipartRequestParams__clinit)
    local this : i64 = (jnew (deref jcid_MultipartRequestParams) (deref jsize_MultipartRequestParams))
    (MultipartRequestParams__init_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipartRequestParams__init_b_1 i64 i64 -> i64
fn MultipartRequestParams__init_b_1 (this p_pageContext)
    returning i64
    let this = (jI this)
    let p_pageContext = (jI p_pageContext)
    local l_pageContext : i64 = p_pageContext
    (RequestParams__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipartRequestParams__initFields this)
    (jm_processMultipartRequest_1__hO__xHttpServletRequest this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParams__new_b_1 i64 -> i64
fn MultipartRequestParams__new_b_1 (p_pageContext)
    returning i64
    let p_pageContext = (jI p_pageContext)
    (MultipartRequestParams__clinit)
    local this : i64 = (jnew (deref jcid_MultipartRequestParams) (deref jsize_MultipartRequestParams))
    (MultipartRequestParams__init_b_1 (deref this) p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipartRequestParams__m_setSpecial_0 i64 -> i64
fn MultipartRequestParams__m_setSpecial_0 (this)
    returning i64
    let this = (jI this)
    (MultipartRequestParams__uset_special this 1:i64)
    return 0:i64
# jsig MultipartRequestParams__m_processMultipartRequest_1__pO__xHttpServletRequest i64 i64 -> i64
fn MultipartRequestParams__m_processMultipartRequest_1__pO__xHttpServletRequest (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    loop ()
        local l_specialRequest : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_multipartRequestList : i64 = (jm_getFileItemStreamList_1__hO__xHttpServletRequest (AbFileUploadFactory__s_getInstance_0) (deref l_request))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_multipartRequestList) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (MultipartRequestParams__uget_logUtil this) (jr_concat (jr_str "FileItem List Size: ") (jr_strOfLong (jm_size_0 (deref l_multipartRequestList)))) this (jr_str "processMultipartRequest()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_fileItemArray : i64 = (jm_toArray_0 (deref l_multipartRequestList))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jr_alen (deref l_fileItemArray))
            local l_index : i64 = 0:i64
            local jfirst_N79245 : bool = true
            loop ()
                if (not (deref jfirst_N79245))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N79245 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_fileItem : i64 = (jr_aget (deref l_fileItemArray) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                local l_name : i64 = (jm_getName_0 (deref l_fileItem))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_name)))
                    (jm_put_2__hUS (deref l_specialRequest) (jm_getFieldName_0 (deref l_fileItem)) (jm_getString_0 (deref l_fileItem)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_put_2__hUO (deref l_specialRequest) (jm_getFieldName_0 (deref l_fileItem)) (deref l_fileItem))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (MultipartRequestParams__uget_logUtil this) (jr_concat (jr_str "Special Request Data: ") (jm_toString_0 (deref l_specialRequest))) this (jr_str "processMultipartRequest()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_setSpecial_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setMap_1__hO__xHashMap this (deref l_specialRequest))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_InvalidContentTypeException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (MultipartRequestParams__uget_logUtil this) (jr_str "Using Normal RequestParams") this (jr_str "processMultipartRequest()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (RequestParams__m_setMap_1__hU this (jm_getParameterMap_0 (deref l_request)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUESTERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (MultipartRequestParams__uget_logUtil this) (jr_str "Should Not Occur") this (jr_str "processMultipartRequest()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (RequestParams__m_setMap_1__hU this (jm_getParameterMap_0 (deref l_request)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipartRequestParams__m_toHashMap_0 i64 -> i64
fn MultipartRequestParams__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    if (jt (MultipartRequestParams__uget_special this))
        return (jm_getMap_0 this)
    else
        return (RequestParams__m_toHashMap_0 this)

