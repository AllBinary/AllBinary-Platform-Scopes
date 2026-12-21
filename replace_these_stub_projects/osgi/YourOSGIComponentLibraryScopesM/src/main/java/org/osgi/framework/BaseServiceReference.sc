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
# jclass BaseServiceReference extends Object implements ServiceReference
global BaseServiceReference__sinit = 0:i64
# jsig BaseServiceReference__clinit -> i64
fn BaseServiceReference__clinit ()
    returning i64
    if ((deref BaseServiceReference__sinit) != 0:i64)
        return 0:i64
    BaseServiceReference__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseServiceReference__initFields i64 -> i64
fn BaseServiceReference__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseServiceReference__init_0 i64 -> i64
fn BaseServiceReference__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseServiceReference__initFields this)
# jsig BaseServiceReference__new_0 -> i64
fn BaseServiceReference__new_0 ()
    returning i64
    (BaseServiceReference__clinit)
    local this : i64 = (jnew (deref jcid_BaseServiceReference) (deref jsize_BaseServiceReference))
    (BaseServiceReference__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseServiceReference__m_getProperty_1__pS i64 i64 -> i64
fn BaseServiceReference__m_getProperty_1__pS (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseServiceReference__m_getPropertyKeys_0 i64 -> i64
fn BaseServiceReference__m_getPropertyKeys_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseServiceReference__m_compareTo_1__pO__xAny i64 i64 -> i64
fn BaseServiceReference__m_compareTo_1__pO__xAny (this p_o)
    returning i64
    let this = (jI this)
    let p_o = (jI p_o)
    local l_o : i64 = p_o
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

