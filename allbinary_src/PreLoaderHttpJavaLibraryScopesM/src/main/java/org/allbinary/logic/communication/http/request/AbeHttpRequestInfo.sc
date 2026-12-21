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
# jclass AbeHttpRequestInfo extends Object
# jfield AbeHttpRequestInfo NAME abeHttpRequestInfoData commonSeps httpUserAgent remoteAddress remoteHost remoteHostByAddr remotePort requestedFilePath
global AbeHttpRequestInfo__sinit = 0:i64
# jsig AbeHttpRequestInfo__clinit -> i64
fn AbeHttpRequestInfo__clinit ()
    returning i64
    if ((deref AbeHttpRequestInfo__sinit) != 0:i64)
        return 0:i64
    AbeHttpRequestInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbeHttpRequestInfo__initFields i64 -> i64
fn AbeHttpRequestInfo__initFields (this)
    returning i64
    let this = (jI this)
    (AbeHttpRequestInfo__uset_NAME this (jr_str "AbeHttpRequestInfo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_abeHttpRequestInfoData this (AbeHttpRequestInfoData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeHttpRequestInfo__init_1 i64 i64 -> i64
fn AbeHttpRequestInfo__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__initFields this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_httpUserAgent this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_HTTP_USER_AGENT (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remoteAddress this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_REMOTE_ADDRESS (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remoteHost this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_REMOTE_HOST (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remoteHostByAddr this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_REMOTE_HOST_BY_ADDRESS (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remotePort this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_REMOTE_PORT (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_requestedFilePath this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashMap) (jgetf_REQUEST_FILE_PATH (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeHttpRequestInfo__new_1 i64 -> i64
fn AbeHttpRequestInfo__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (AbeHttpRequestInfo__clinit)
    local this : i64 = (jnew (deref jcid_AbeHttpRequestInfo) (deref jsize_AbeHttpRequestInfo))
    (AbeHttpRequestInfo__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeHttpRequestInfo__init_b_1 i64 i64 -> i64
fn AbeHttpRequestInfo__init_b_1 (this p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_httpServletRequest : i64 = p_httpServletRequest
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__initFields this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_httpUserAgent this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    local l_enumuration : i64 = (jm_getHeaderNames_0 (deref l_httpServletRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_hasMoreElements_0 (deref l_enumuration)))
            local l_key : i64 = (jm_nextElement_0 (deref l_enumuration))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jm_getHeader_1__hS (deref l_httpServletRequest) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_indexOf_1__hS (deref l_key) (jr_str "user")) >= 0:i64)))
                (AbeHttpRequestInfo__uset_httpUserAgent this (jr_concat (jr_concat (jr_concat (jr_str "key: ") (deref l_key)) (jr_str " value: ")) (deref l_value)))
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remoteHostByAddr this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    (AbeHttpRequestInfo__uset_remoteAddress this (jm_getRemoteAddr_0 (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remoteHost this (jm_getRemoteHost_0 (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_requestedFilePath this (jm_getServletPath_0 (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeHttpRequestInfo__uset_remotePort this (jr_strOfLong (jm_getRemotePort_0 (deref l_httpServletRequest))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeHttpRequestInfo__new_b_1 i64 -> i64
fn AbeHttpRequestInfo__new_b_1 (p_httpServletRequest)
    returning i64
    let p_httpServletRequest = (jI p_httpServletRequest)
    (AbeHttpRequestInfo__clinit)
    local this : i64 = (jnew (deref jcid_AbeHttpRequestInfo) (deref jsize_AbeHttpRequestInfo))
    (AbeHttpRequestInfo__init_b_1 (deref this) p_httpServletRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeHttpRequestInfo__m_toHashMap_0 i64 -> i64
fn AbeHttpRequestInfo__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_HTTP_USER_AGENT (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)) (AbeHttpRequestInfo__uget_httpUserAgent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_REMOTE_ADDRESS (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)) (AbeHttpRequestInfo__uget_remoteAddress this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_REMOTE_HOST (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)) (AbeHttpRequestInfo__uget_remoteHost this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_REMOTE_HOST_BY_ADDRESS (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)) (AbeHttpRequestInfo__uget_remoteHostByAddr this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_REMOTE_PORT (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)) (AbeHttpRequestInfo__uget_remotePort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_REQUEST_FILE_PATH (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this)) (AbeHttpRequestInfo__uget_requestedFilePath this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig AbeHttpRequestInfo__m_toVector_0 i64 -> i64
fn AbeHttpRequestInfo__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (AbeHttpRequestInfo__uget_httpUserAgent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (AbeHttpRequestInfo__uget_remoteAddress this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (AbeHttpRequestInfo__uget_remoteHost this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (AbeHttpRequestInfo__uget_remoteHostByAddr this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (AbeHttpRequestInfo__uget_remotePort this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (AbeHttpRequestInfo__uget_requestedFilePath this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig AbeHttpRequestInfo__m_toString_0 i64 -> i64
fn AbeHttpRequestInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (AbeHttpRequestInfo__uget_NAME this)) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (jgetf_HTTP_USER_AGENT (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this))) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (AbeHttpRequestInfo__uget_httpUserAgent this)) (jgetf_SPACE (AbeHttpRequestInfo__uget_commonSeps this))) (jgetf_REMOTE_ADDRESS (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this))) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (AbeHttpRequestInfo__uget_remoteAddress this)) (jgetf_SPACE (AbeHttpRequestInfo__uget_commonSeps this))) (jgetf_REMOTE_HOST (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this))) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (AbeHttpRequestInfo__uget_remoteHost this)) (jgetf_SPACE (AbeHttpRequestInfo__uget_commonSeps this))) (jgetf_REMOTE_HOST_BY_ADDRESS (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this))) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (AbeHttpRequestInfo__uget_remoteHostByAddr this)) (jgetf_SPACE (AbeHttpRequestInfo__uget_commonSeps this))) (jgetf_REMOTE_PORT (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this))) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (AbeHttpRequestInfo__uget_remotePort this)) (jgetf_SPACE (AbeHttpRequestInfo__uget_commonSeps this))) (jgetf_REQUEST_FILE_PATH (AbeHttpRequestInfo__uget_abeHttpRequestInfoData this))) (jgetf_COLON_SEP (AbeHttpRequestInfo__uget_commonSeps this))) (AbeHttpRequestInfo__uget_requestedFilePath this)))

