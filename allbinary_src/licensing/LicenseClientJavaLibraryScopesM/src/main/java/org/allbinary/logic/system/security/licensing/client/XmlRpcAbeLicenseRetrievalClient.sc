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
# jpackage org.allbinary.logic.system.security.licensing.client
# jclass XmlRpcAbeLicenseRetrievalClient extends XmlRpcAbeClient
# jfield XmlRpcAbeLicenseRetrievalClient logUtil
global XmlRpcAbeLicenseRetrievalClient__sinit = 0:i64
# jsig XmlRpcAbeLicenseRetrievalClient__clinit -> i64
fn XmlRpcAbeLicenseRetrievalClient__clinit ()
    returning i64
    if ((deref XmlRpcAbeLicenseRetrievalClient__sinit) != 0:i64)
        return 0:i64
    XmlRpcAbeLicenseRetrievalClient__sinit = 1:i64
    (XmlRpcAbeClient__clinit)
    return 0:i64
# jsig XmlRpcAbeLicenseRetrievalClient__initFields i64 -> i64
fn XmlRpcAbeLicenseRetrievalClient__initFields (this)
    returning i64
    let this = (jI this)
    (XmlRpcAbeLicenseRetrievalClient__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcAbeLicenseRetrievalClient__init_1 i64 i64 -> i64
fn XmlRpcAbeLicenseRetrievalClient__init_1 (this p_clientInfo)
    returning i64
    let this = (jI this)
    let p_clientInfo = (jI p_clientInfo)
    local l_clientInfo : i64 = p_clientInfo
    (XmlRpcAbeClient__init_2 this (deref l_clientInfo) (jr_str "LicServ.getLicense"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeLicenseRetrievalClient__initFields this)
    return 0:i64
# jsig XmlRpcAbeLicenseRetrievalClient__new_1 i64 -> i64
fn XmlRpcAbeLicenseRetrievalClient__new_1 (p_clientInfo)
    returning i64
    let p_clientInfo = (jI p_clientInfo)
    (XmlRpcAbeLicenseRetrievalClient__clinit)
    local this : i64 = (jnew (deref jcid_XmlRpcAbeLicenseRetrievalClient) (deref jsize_XmlRpcAbeLicenseRetrievalClient))
    (XmlRpcAbeLicenseRetrievalClient__init_1 (deref this) p_clientInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlRpcAbeLicenseRetrievalClient__m_get_2__pOO__xAny_CryptInterface i64 i64 i64 -> i64
fn XmlRpcAbeLicenseRetrievalClient__m_get_2__pOO__xAny_CryptInterface (this p_anyType p_cryptInterface)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_cryptInterface = (jI p_cryptInterface)
    local l_anyType : i64 = p_anyType
    local l_cryptInterface : i64 = p_cryptInterface
    loop ()
        local l_server : i64 = (jm_getLicenseServer_1__hI (XmlRpcAbeLicenseRetrievalClient__u_getClientInfo_0 this) (jm_getServer_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (XmlRpcAbeLicenseRetrievalClient__uget_TRYING this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_getServer_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (XmlRpcAbeLicenseRetrievalClient__uget_SEP this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_server))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (jr_concat (jgetf_START_LABEL (CommonLabels__s_getInstance_0)) (jm_toString_0 (deref l_stringBuffer))) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_param : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_xmlRpcClient : i64 = (XmlRpcClient__new_1 (deref l_server))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setClient_1__hO__xXmlRpcClient this (deref l_xmlRpcClient))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setBasicAuthentication_2__hSS (deref l_xmlRpcClient) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashtable : i64 = (jm_toHashtable_0 (jm_getClientInfo_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (jr_concat (jr_strOf (XmlRpcAbeLicenseRetrievalClient__uget_CLIENT_INFO this)) (jm_toString_0 (deref l_hashtable))) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xABHashtable (deref l_param) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_executeWithCrypt_3__hUOO (deref l_xmlRpcClient) (jm_getRemoteMethod_0 this) (deref l_param) (deref l_cryptInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (jr_concat (jr_strOf (XmlRpcAbeLicenseRetrievalClient__uget_RESULT this)) (jm_toString_0 (deref l_result))) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_resultHashtable : i64 = (deref l_result)
        if (jt (jnot (AbeClientLicense__s_hasRequiredKeys_1__hO__xABHashtable (deref l_resultHashtable))))
            (jm_putF_3__hUOS (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (XmlRpcAbeLicenseRetrievalClient__uget_INVALID this) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        local l_abeLicenseInterface : i64 = (AbeClientLicense__new_1 (deref l_resultHashtable))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (jr_concat (jgetf_END (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)) (jm_toString_0 (deref l_stringBuffer))) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (XmlRpcAbeLicenseRetrievalClient__uset_isOnline this 1:i64)
        return (deref l_abeLicenseInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hUOSU (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (XmlRpcAbeLicenseRetrievalClient__uget_EXCEPTION_IN_CLIENT this) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (jr_concat (jr_strOf (XmlRpcAbeLicenseRetrievalClient__uget_TRYING_OTHER_SERVERS this)) (jm_getStackTrace_1__hU (ExceptionUtil__s_getInstance_0) (deref l_e))) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_startsWith_1__hU (jm_getMessage_0 (deref l_e)) (XmlRpcAbeLicenseRetrievalClient__uget_HOST_NOT_RESOLVED this))))
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        else
            (XmlRpcAbeLicenseRetrievalClient__uset_isOnline this 0:i64)
            (jthrow (Exception__new_1 (XmlRpcAbeLicenseRetrievalClient__uget_HOST_NOT_RESOLVED_MSG this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_XmlRpcException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hUOSU (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (XmlRpcAbeLicenseRetrievalClient__uget_SERVER_REPORTED_ERROR this) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hUOSU (XmlRpcAbeLicenseRetrievalClient__uget_logUtil this) (XmlRpcAbeLicenseRetrievalClient__uget_UNKNOWN_ERROR this) this (jgetf_GET (XmlRpcAbeLicenseRetrievalClient__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return (jm_tryAnother_1__hO__xAny this (deref l_anyType))
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

