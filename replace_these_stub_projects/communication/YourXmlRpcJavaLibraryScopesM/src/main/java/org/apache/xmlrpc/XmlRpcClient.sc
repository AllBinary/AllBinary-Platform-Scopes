# Generated Code Do Not Modify
# jpackage org.apache.xmlrpc
# jclass XmlRpcClient extends Object implements XmlRpcHandler
# jfield XmlRpcClient url
global XmlRpcClient__sinit = 0:i64
# jsig XmlRpcClient__clinit -> i64
fn XmlRpcClient__clinit ()
    returning i64
    if ((deref XmlRpcClient__sinit) != 0:i64)
        return 0:i64
    XmlRpcClient__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig XmlRpcClient__initFields i64 -> i64
fn XmlRpcClient__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XmlRpcClient__init_1 i64 i64 -> i64
fn XmlRpcClient__init_1 (this p_url)
    returning i64
    let this = (jI this)
    let p_url = (jI p_url)
    local l_url : i64 = p_url
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcClient__initFields this)
    (XmlRpcClient__uset_url this (URL__new_1 (deref l_url)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlRpcClient__new_1 i64 -> i64
fn XmlRpcClient__new_1 (p_url)
    returning i64
    let p_url = (jI p_url)
    (XmlRpcClient__clinit)
    local this : i64 = (jnew (deref jcid_XmlRpcClient) (deref jsize_XmlRpcClient))
    (XmlRpcClient__init_1 (deref this) p_url)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlRpcClient__m_getURL_0 i64 -> i64
fn XmlRpcClient__m_getURL_0 (this)
    returning i64
    let this = (jI this)
    return (XmlRpcClient__uget_url this)
# jsig XmlRpcClient__m_setBasicAuthentication_2__pSS i64 i64 i64 -> i64
fn XmlRpcClient__m_setBasicAuthentication_2__pSS (this p_user p_password)
    returning i64
    let this = (jI this)
    let p_user = (jI p_user)
    let p_password = (jI p_password)
    local l_user : i64 = p_user
    local l_password : i64 = p_password
    return 0:i64
# jsig XmlRpcClient__m_execute_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn XmlRpcClient__m_execute_2__pSO__xString_BasicArrayList (this p_method p_params)
    returning i64
    let this = (jI this)
    let p_method = (jI p_method)
    let p_params = (jI p_params)
    local l_method : i64 = p_method
    local l_params : i64 = p_params
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
# jsig XmlRpcClient__m_executeWithCrypt_3__pSOO__xString_BasicArrayList_CryptInterface i64 i64 i64 i64 -> i64
fn XmlRpcClient__m_executeWithCrypt_3__pSOO__xString_BasicArrayList_CryptInterface (this p_method p_params p_cryptInterface)
    returning i64
    let this = (jI this)
    let p_method = (jI p_method)
    let p_params = (jI p_params)
    let p_cryptInterface = (jI p_cryptInterface)
    local l_method : i64 = p_method
    local l_params : i64 = p_params
    local l_cryptInterface : i64 = p_cryptInterface
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))

