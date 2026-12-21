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
# jpackage org.osgi.framework
# jclass NullServiceReference extends Object
global NullServiceReference__sinit = 0:i64
# jsig NullServiceReference__clinit -> i64
fn NullServiceReference__clinit ()
    returning i64
    if ((deref NullServiceReference__sinit) != 0:i64)
        return 0:i64
    NullServiceReference__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NullServiceReference__initFields i64 -> i64
fn NullServiceReference__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullServiceReference__init_0 i64 -> i64
fn NullServiceReference__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullServiceReference__initFields this)
# jsig NullServiceReference__new_0 -> i64
fn NullServiceReference__new_0 ()
    returning i64
    (NullServiceReference__clinit)
    local this : i64 = (jnew (deref jcid_NullServiceReference) (deref jsize_NullServiceReference))
    (NullServiceReference__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullServiceReference__m_getProperty_1__pS i64 i64 -> i64
fn NullServiceReference__m_getProperty_1__pS (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
# jsig NullServiceReference__m_getPropertyKeys_0 i64 -> i64
fn NullServiceReference__m_getPropertyKeys_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getArrayInstance_0 (StringUtil__s_getInstance_0))
# jsig NullServiceReference__m_compareTo_1__pO__xAny i64 i64 -> i64
fn NullServiceReference__m_compareTo_1__pO__xAny (this p_o)
    returning i64
    let this = (jI this)
    let p_o = (jI p_o)
    local l_o : i64 = p_o
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

