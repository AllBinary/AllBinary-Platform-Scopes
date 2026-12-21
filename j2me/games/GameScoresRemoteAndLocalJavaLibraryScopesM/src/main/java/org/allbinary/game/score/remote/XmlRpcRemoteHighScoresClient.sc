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
# jpackage org.allbinary.game.score.remote
# jclass XmlRpcRemoteHighScoresClient extends XmlRpcAbeClient
# jfield XmlRpcRemoteHighScoresClient logUtil page
global XmlRpcRemoteHighScoresClient__sinit = 0:i64
# jsig XmlRpcRemoteHighScoresClient__clinit -> i64
fn XmlRpcRemoteHighScoresClient__clinit ()
    returning i64
    if ((deref XmlRpcRemoteHighScoresClient__sinit) != 0:i64)
        return 0:i64
    XmlRpcRemoteHighScoresClient__sinit = 1:i64
    (XmlRpcAbeClient__clinit)
    return 0:i64
# jsig XmlRpcRemoteHighScoresClient__initFields i64 -> i64
fn XmlRpcRemoteHighScoresClient__initFields (this)
    returning i64
    let this = (jI this)
    (XmlRpcRemoteHighScoresClient__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcRemoteHighScoresClient__init_3 i64 i64 i64 i64 -> i64
fn XmlRpcRemoteHighScoresClient__init_3 (this p_clientInfo p_page p_remoteMethod)
    returning i64
    let this = (jI this)
    let p_clientInfo = (jI p_clientInfo)
    let p_page = (jI p_page)
    let p_remoteMethod = (jI p_remoteMethod)
    local l_clientInfo : i64 = p_clientInfo
    local l_page : i64 = p_page
    local l_remoteMethod : i64 = p_remoteMethod
    (XmlRpcAbeClient__init_2 this (deref l_clientInfo) (deref l_remoteMethod))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcRemoteHighScoresClient__initFields this)
    (XmlRpcRemoteHighScoresClient__uset_page this (deref l_page))
    (jm_setServer_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcRemoteHighScoresClient__new_3 i64 i64 i64 -> i64
fn XmlRpcRemoteHighScoresClient__new_3 (p_clientInfo p_page p_remoteMethod)
    returning i64
    let p_clientInfo = (jI p_clientInfo)
    let p_page = (jI p_page)
    let p_remoteMethod = (jI p_remoteMethod)
    (XmlRpcRemoteHighScoresClient__clinit)
    local this : i64 = (jnew (deref jcid_XmlRpcRemoteHighScoresClient) (deref jsize_XmlRpcRemoteHighScoresClient))
    (XmlRpcRemoteHighScoresClient__init_3 (deref this) p_clientInfo p_page p_remoteMethod)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlRpcRemoteHighScoresClient__m_get_2__pOO__xAny_CryptInterface i64 i64 i64 -> i64
fn XmlRpcRemoteHighScoresClient__m_get_2__pOO__xAny_CryptInterface (this p_anyType p_cryptInterface)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_cryptInterface = (jI p_cryptInterface)
    local l_anyType : i64 = p_anyType
    local l_cryptInterface : i64 = p_cryptInterface
    loop ()
        local l_param : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_serverUrl : i64 = (jm_getLicenseServer_1__hI (XmlRpcRemoteHighScoresClient__u_getClientInfo_0 this) (jm_getServer_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = (String__m_lastIndexOfChar_1 (deref l_serverUrl) 47:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_serverUrl = (jr_concat (jm_substring_2__hII (deref l_serverUrl) 0:i64 (ji ((deref l_index) + 1:i64))) (XmlRpcRemoteHighScoresClient__uget_page this))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (XmlRpcRemoteHighScoresClient__uget_TRYING this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_getServer_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (XmlRpcRemoteHighScoresClient__uget_SEP this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_serverUrl))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (XmlRpcRemoteHighScoresClient__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET (XmlRpcRemoteHighScoresClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_xmlRpcClient : i64 = (XmlRpcClient__new_1 (deref l_serverUrl))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setClient_1__hO__xXmlRpcClient this (deref l_xmlRpcClient))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setBasicAuthentication_2__hSS (deref l_xmlRpcClient) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashtable : i64 = (deref l_anyType)
        (jm_putF_3__hSOS (XmlRpcRemoteHighScoresClient__uget_logUtil this) (jr_concat (jr_strOf (XmlRpcRemoteHighScoresClient__uget_CLIENT_INFO this)) (jm_toString_0 (deref l_hashtable))) this (jgetf_GET (XmlRpcRemoteHighScoresClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xABHashtable (deref l_param) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_executeWithCrypt_3__hUOO (deref l_xmlRpcClient) (jm_getRemoteMethod_0 this) (deref l_param) (deref l_cryptInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (XmlRpcRemoteHighScoresClient__uget_logUtil this) (jr_concat (jr_strOf (XmlRpcRemoteHighScoresClient__uget_RESULT this)) (jm_toString_0 (deref l_result))) this (jgetf_GET (XmlRpcRemoteHighScoresClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (XmlRpcRemoteHighScoresClient__uset_isOnline this 1:i64)
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (XmlRpcRemoteHighScoresClient__uget_logUtil this) (jr_concat (jr_strOf (XmlRpcRemoteHighScoresClient__uget_TRYING_OTHER_SERVERS this)) (jm_getStackTrace_1__hU (ExceptionUtil__s_getInstance_0) (deref l_e))) this (jgetf_GET (XmlRpcRemoteHighScoresClient__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_startsWith_1__hU (jm_getMessage_0 (deref l_e)) (XmlRpcRemoteHighScoresClient__uget_HOST_NOT_RESOLVED this))))
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        else
            (jthrow (Exception__new_1 (XmlRpcRemoteHighScoresClient__uget_HOST_NOT_RESOLVED_MSG this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_XmlRpcException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hUOSU (XmlRpcRemoteHighScoresClient__uget_logUtil this) (XmlRpcRemoteHighScoresClient__uget_SERVER_REPORTED_ERROR this) this (jgetf_GET (XmlRpcRemoteHighScoresClient__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hUOSU (XmlRpcRemoteHighScoresClient__uget_logUtil this) (XmlRpcRemoteHighScoresClient__uget_UNKNOWN_ERROR this) this (jgetf_GET (XmlRpcRemoteHighScoresClient__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

