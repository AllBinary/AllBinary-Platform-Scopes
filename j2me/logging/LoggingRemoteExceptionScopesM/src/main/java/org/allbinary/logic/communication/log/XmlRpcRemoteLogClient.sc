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
# jpackage org.allbinary.logic.communication.log
# jclass XmlRpcRemoteLogClient extends XmlRpcAbeClient
# jfield XmlRpcRemoteLogClient noCrypt
global XmlRpcRemoteLogClient__sinit = 0:i64
# jsig XmlRpcRemoteLogClient__clinit -> i64
fn XmlRpcRemoteLogClient__clinit ()
    returning i64
    if ((deref XmlRpcRemoteLogClient__sinit) != 0:i64)
        return 0:i64
    XmlRpcRemoteLogClient__sinit = 1:i64
    (XmlRpcAbeClient__clinit)
    return 0:i64
# jsig XmlRpcRemoteLogClient__initFields i64 -> i64
fn XmlRpcRemoteLogClient__initFields (this)
    returning i64
    let this = (jI this)
    (XmlRpcRemoteLogClient__uset_noCrypt this (NoCrypt__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcRemoteLogClient__init_1 i64 i64 -> i64
fn XmlRpcRemoteLogClient__init_1 (this p_clientInfo)
    returning i64
    let this = (jI this)
    let p_clientInfo = (jI p_clientInfo)
    local l_clientInfo : i64 = p_clientInfo
    (XmlRpcAbeClient__init_2 this (deref l_clientInfo) (jr_str "SSLLogServ.logUtil"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcRemoteLogClient__initFields this)
    return 0:i64
# jsig XmlRpcRemoteLogClient__new_1 i64 -> i64
fn XmlRpcRemoteLogClient__new_1 (p_clientInfo)
    returning i64
    let p_clientInfo = (jI p_clientInfo)
    (XmlRpcRemoteLogClient__clinit)
    local this : i64 = (jnew (deref jcid_XmlRpcRemoteLogClient) (deref jsize_XmlRpcRemoteLogClient))
    (XmlRpcRemoteLogClient__init_1 (deref this) p_clientInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlRpcRemoteLogClient__m_get_1__pO__xAny i64 i64 -> i64
fn XmlRpcRemoteLogClient__m_get_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    loop ()
        local l_param : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_serverUrl : i64 = (jm_getLicenseServer_1__hI (XmlRpcRemoteLogClient__u_getClientInfo_0 this) (jm_getServer_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = (jm_lastIndexOf_1__hS (deref l_serverUrl) (jr_str "/"))
        if ((deref jexc) != 0:i64)
            break;
        l_serverUrl = (jr_concat (jm_substring_2__hII (deref l_serverUrl) 0:i64 (ji ((deref l_index) + 1:i64))) (jr_str "logservssl.php"))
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
        (jm_add_1__hO__xABHashtable (deref l_param) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_executeWithCrypt_3__hUOO (deref l_xmlRpcClient) (jm_getRemoteMethod_0 this) (deref l_param) (XmlRpcRemoteLogClient__uget_noCrypt this))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (jr_concat (jr_concat (jgetf_RESULT_ (CommonLabels__s_getInstance_0)) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))) (jm_toString_0 (deref l_result))))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jr_println (jr_str "IOException Trying Other Servers"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_startsWith_1__hU (jm_getMessage_0 (deref l_e)) (XmlRpcRemoteLogClient__uget_HOST_NOT_RESOLVED this))))
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        else
            (jthrow (Exception__new_1 (XmlRpcRemoteLogClient__uget_HOST_NOT_RESOLVED_MSG this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_XmlRpcException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

