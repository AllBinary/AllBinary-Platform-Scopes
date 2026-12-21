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
# jpackage org.allbinary.logic.communication.xmlrpc
# jclass XmlRpcAbeClient extends Object
# jfield XmlRpcAbeClient logUtil commonStrings remoteMethod clientInfo client server start maxServers isDone START_SERVER TRYING SEP CLIENT_INFO RESULT INVALID EXCEPTION_IN_CLIENT SERVER_REPORTED_ERROR UNKNOWN_ERROR TRYING_OTHER_SERVERS HOST_NOT_RESOLVED_MSG HOST_NOT_RESOLVED myRandomFactory
global XmlRpcAbeClient__sinit = 0:i64
global XmlRpcAbeClient__sv_isOnline = 0:i64
# jsig XmlRpcAbeClient__sget_isOnline -> i64
fn XmlRpcAbeClient__sget_isOnline ()
    returning i64
    (XmlRpcAbeClient__clinit)
    return (deref XmlRpcAbeClient__sv_isOnline)
# jsig XmlRpcAbeClient__sset_isOnline i64 -> i64
fn XmlRpcAbeClient__sset_isOnline (v)
    returning i64
    let v = (jI v)
    (XmlRpcAbeClient__clinit)
    XmlRpcAbeClient__sv_isOnline = v
    return v
# jsig XmlRpcAbeClient__clinit -> i64
fn XmlRpcAbeClient__clinit ()
    returning i64
    if ((deref XmlRpcAbeClient__sinit) != 0:i64)
        return 0:i64
    XmlRpcAbeClient__sinit = 1:i64
    (Object__clinit)
    XmlRpcAbeClient__sv_isOnline = 1:i64
    return 0:i64
# jsig XmlRpcAbeClient__initFields i64 -> i64
fn XmlRpcAbeClient__initFields (this)
    returning i64
    let this = (jI this)
    (XmlRpcAbeClient__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_client this (NullXmlRpcHandler__sget_NULL_XML_RPC_HANDLER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_START_SERVER this (jr_str "Start With Server #"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_TRYING this (jr_str "Trying Server #"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_SEP this (jgetf_COLON_SEP (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_CLIENT_INFO this (jr_str "Client Info: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_RESULT this (jr_concat (jgetf_RESULT_ (CommonLabels__s_getInstance_0)) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_INVALID this (jr_str "License data is Invalid Trying Other Servers"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_EXCEPTION_IN_CLIENT this (jr_str "Exception in client"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_SERVER_REPORTED_ERROR this (jr_str "Server reported error"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_UNKNOWN_ERROR this (jr_str "Unknown License Retrieval Failure"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_TRYING_OTHER_SERVERS this (jr_str "IOException Trying Other Servers"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_HOST_NOT_RESOLVED_MSG this (jr_str "Not Trying Again Since Host Unresolved"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_HOST_NOT_RESOLVED this (jr_str "Host is unresolved"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcAbeClient__init_2 i64 i64 i64 -> i64
fn XmlRpcAbeClient__init_2 (this p_clientInfo p_remoteMethod)
    returning i64
    let this = (jI this)
    let p_clientInfo = (jI p_clientInfo)
    let p_remoteMethod = (jI p_remoteMethod)
    local l_clientInfo : i64 = p_clientInfo
    local l_remoteMethod : i64 = p_remoteMethod
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcAbeClient__initFields this)
    (XmlRpcAbeClient__uset_remoteMethod this (deref l_remoteMethod))
    (XmlRpcAbeClient__uset_clientInfo this (deref l_clientInfo))
    if (jt (jb ((jm_getNumberOfLicenseServers_0 (deref l_clientInfo)) > 1:i64)))
        (XmlRpcAbeClient__uset_maxServers this (ji ((jm_getNumberOfLicenseServers_0 (deref l_clientInfo)) - 2:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (XmlRpcAbeClient__uset_start this (ji ((jm_getAbsoluteNextInt_1__hI (XmlRpcAbeClient__uget_myRandomFactory this) (XmlRpcAbeClient__uget_maxServers this)) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jm_getNumberOfLicenseServers_0 (deref l_clientInfo)) == 1:i64)))
            (XmlRpcAbeClient__uset_maxServers this 0:i64)
            (XmlRpcAbeClient__uset_start this 0:i64)
            _;
        _;
    (XmlRpcAbeClient__uset_isDone this 0:i64)
    (XmlRpcAbeClient__uset_server this (XmlRpcAbeClient__uget_start this))
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (XmlRpcAbeClient__uget_START_SERVER this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getServer_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (XmlRpcAbeClient__uget_SEP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getLicenseServer_1__hI (deref l_clientInfo) (jm_getServer_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (XmlRpcAbeClient__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_CONSTRUCTOR (XmlRpcAbeClient__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcAbeClient__new_2 i64 i64 -> i64
fn XmlRpcAbeClient__new_2 (p_clientInfo p_remoteMethod)
    returning i64
    let p_clientInfo = (jI p_clientInfo)
    let p_remoteMethod = (jI p_remoteMethod)
    (XmlRpcAbeClient__clinit)
    local this : i64 = (jnew (deref jcid_XmlRpcAbeClient) (deref jsize_XmlRpcAbeClient))
    (XmlRpcAbeClient__init_2 (deref this) p_clientInfo p_remoteMethod)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlRpcAbeClient__m_get_1__pO__xAny i64 i64 -> i64
fn XmlRpcAbeClient__m_get_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (XmlRpcAbeClient__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
# jsig XmlRpcAbeClient__m_tryAnother_1__pO__xAny i64 i64 -> i64
fn XmlRpcAbeClient__m_tryAnother_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((XmlRpcAbeClient__u_getServer_0 this) < (XmlRpcAbeClient__u_getMaxServers_0 this))))
        (jm_setServer_1__hI this (ji ((XmlRpcAbeClient__u_getServer_0 this) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setServer_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((XmlRpcAbeClient__u_getServer_0 this) != (XmlRpcAbeClient__u_getStart_0 this)))) and (jt (jnot (XmlRpcAbeClient__u_isIsDone_0 this))))))
        return (jm_get_1__hO__xAny this (deref l_anyType))
    else
        (jm_setIsDone_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jthrow (Exception__new_1 (jr_str "Tried All Servers But Still Failed")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcAbeClient__m_getClientInfo_0 i64 -> i64
fn XmlRpcAbeClient__m_getClientInfo_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_clientInfo this)
# jsig XmlRpcAbeClient__m_getClient_0 i64 -> i64
fn XmlRpcAbeClient__m_getClient_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_client this)
# jsig XmlRpcAbeClient__m_setClient_1__pO__xXmlRpcClient i64 i64 -> i64
fn XmlRpcAbeClient__m_setClient_1__pO__xXmlRpcClient (this p_client)
    returning i64
    let this = (jI this)
    let p_client = (jI p_client)
    local l_client : i64 = p_client
    (XmlRpcAbeClient__uset_client this (deref l_client))
    return 0:i64
# jsig XmlRpcAbeClient__m_getServer_0 i64 -> i64
fn XmlRpcAbeClient__m_getServer_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_server this)
# jsig XmlRpcAbeClient__m_setServer_1__pI i64 i64 -> i64
fn XmlRpcAbeClient__m_setServer_1__pI (this p_server)
    returning i64
    let this = (jI this)
    let p_server = (jI p_server)
    local l_server : i64 = p_server
    (XmlRpcAbeClient__uset_server this (deref l_server))
    return 0:i64
# jsig XmlRpcAbeClient__m_getStart_0 i64 -> i64
fn XmlRpcAbeClient__m_getStart_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_start this)
# jsig XmlRpcAbeClient__m_setStart_1__pI i64 i64 -> i64
fn XmlRpcAbeClient__m_setStart_1__pI (this p_start)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    local l_start : i64 = p_start
    (XmlRpcAbeClient__uset_start this (deref l_start))
    return 0:i64
# jsig XmlRpcAbeClient__m_getMaxServers_0 i64 -> i64
fn XmlRpcAbeClient__m_getMaxServers_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_maxServers this)
# jsig XmlRpcAbeClient__m_setMaxServers_1__pI i64 i64 -> i64
fn XmlRpcAbeClient__m_setMaxServers_1__pI (this p_maxServers)
    returning i64
    let this = (jI this)
    let p_maxServers = (jI p_maxServers)
    local l_maxServers : i64 = p_maxServers
    (XmlRpcAbeClient__uset_maxServers this (deref l_maxServers))
    return 0:i64
# jsig XmlRpcAbeClient__m_isIsDone_0 i64 -> i64
fn XmlRpcAbeClient__m_isIsDone_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_isDone this)
# jsig XmlRpcAbeClient__m_setIsDone_1__pZ i64 i64 -> i64
fn XmlRpcAbeClient__m_setIsDone_1__pZ (this p_isDone)
    returning i64
    let this = (jI this)
    let p_isDone = (jI p_isDone)
    local l_isDone : i64 = p_isDone
    (XmlRpcAbeClient__uset_isDone this (deref l_isDone))
    return 0:i64
# jsig XmlRpcAbeClient__m_getRemoteMethod_0 i64 -> i64
fn XmlRpcAbeClient__m_getRemoteMethod_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcAbeClient__uget_remoteMethod this)

