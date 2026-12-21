#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.apache.xmlrpc
# jclass NullXmlRpcHandler extends Object implements XmlRpcHandler
global NullXmlRpcHandler__sinit = 0:i64
global NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER = 0:i64
# jsig NullXmlRpcHandler__sget_NULL_XML_RPC_HANDLER -> i64
fn NullXmlRpcHandler__sget_NULL_XML_RPC_HANDLER ()
    returning i64
    (NullXmlRpcHandler__clinit)
    return (deref NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER)
# jsig NullXmlRpcHandler__sset_NULL_XML_RPC_HANDLER i64 -> i64
fn NullXmlRpcHandler__sset_NULL_XML_RPC_HANDLER (v)
    returning i64
    let v = (jI v)
    (NullXmlRpcHandler__clinit)
    NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER = v
    return v
# jsig NullXmlRpcHandler__clinit -> i64
fn NullXmlRpcHandler__clinit ()
    returning i64
    if ((deref NullXmlRpcHandler__sinit) != 0:i64)
        return 0:i64
    NullXmlRpcHandler__sinit = 1:i64
    (Object__clinit)
    NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER = (NullXmlRpcHandler__new_0)
    return 0:i64
# jsig NullXmlRpcHandler__initFields i64 -> i64
fn NullXmlRpcHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullXmlRpcHandler__init_0 i64 -> i64
fn NullXmlRpcHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullXmlRpcHandler__initFields this)
# jsig NullXmlRpcHandler__new_0 -> i64
fn NullXmlRpcHandler__new_0 ()
    returning i64
    (NullXmlRpcHandler__clinit)
    local this : i64 = (jnew (deref jcid_NullXmlRpcHandler) (deref jsize_NullXmlRpcHandler))
    (NullXmlRpcHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullXmlRpcHandler__m_execute_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn NullXmlRpcHandler__m_execute_2__pSO__xString_BasicArrayList (this p_method p_params)
    returning i64
    let this = (jI this)
    let p_method = (jI p_method)
    let p_params = (jI p_params)
    local l_method : i64 = p_method
    local l_params : i64 = p_params
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))

