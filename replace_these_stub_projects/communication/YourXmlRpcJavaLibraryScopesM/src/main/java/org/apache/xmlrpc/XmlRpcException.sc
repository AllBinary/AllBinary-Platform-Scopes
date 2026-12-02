# Generated Code Do Not Modify
# jpackage org.apache.xmlrpc
# jclass XmlRpcException extends Exception
global XmlRpcException__sinit = 0:i64
# jsig XmlRpcException__clinit -> i64
fn XmlRpcException__clinit ()
    returning i64
    if ((deref XmlRpcException__sinit) != 0:i64)
        return 0:i64
    XmlRpcException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig XmlRpcException__initFields i64 -> i64
fn XmlRpcException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XmlRpcException__init_2 i64 i64 i64 -> i64
fn XmlRpcException__init_2 (this p_code p_message)
    returning i64
    let this = (jI this)
    let p_code = (jI p_code)
    let p_message = (jI p_message)
    local l_code : i64 = p_code
    local l_message : i64 = p_message
    (Exception__init_1 this (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlRpcException__initFields this)
    return 0:i64
# jsig XmlRpcException__new_2 i64 i64 -> i64
fn XmlRpcException__new_2 (p_code p_message)
    returning i64
    let p_code = (jI p_code)
    let p_message = (jI p_message)
    (XmlRpcException__clinit)
    local this : i64 = (jnew (deref jcid_XmlRpcException) (deref jsize_XmlRpcException))
    (XmlRpcException__init_2 (deref this) p_code p_message)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

