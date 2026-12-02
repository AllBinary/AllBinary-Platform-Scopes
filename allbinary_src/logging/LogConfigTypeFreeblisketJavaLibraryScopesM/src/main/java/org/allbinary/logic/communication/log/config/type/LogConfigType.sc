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
# jpackage org.allbinary.logic.communication.log.config.type
# jclass LogConfigType extends Object
# jfield LogConfigType logUtil name description
global LogConfigType__sinit = 0:i64
global LogConfigType__sv_availableLogConfigTypes = 0:i64
# jsig LogConfigType__sget_availableLogConfigTypes -> i64
fn LogConfigType__sget_availableLogConfigTypes ()
    returning i64
    (LogConfigType__clinit)
    return (deref LogConfigType__sv_availableLogConfigTypes)
# jsig LogConfigType__sset_availableLogConfigTypes i64 -> i64
fn LogConfigType__sset_availableLogConfigTypes (v)
    returning i64
    let v = (jI v)
    (LogConfigType__clinit)
    LogConfigType__sv_availableLogConfigTypes = v
    return v
# jsig LogConfigType__clinit -> i64
fn LogConfigType__clinit ()
    returning i64
    if ((deref LogConfigType__sinit) != 0:i64)
        return 0:i64
    LogConfigType__sinit = 1:i64
    (Object__clinit)
    LogConfigType__sv_availableLogConfigTypes = (BasicArrayListD__new_0)
    return 0:i64
# jsig LogConfigType__initFields i64 -> i64
fn LogConfigType__initFields (this)
    returning i64
    let this = (jI this)
    (LogConfigType__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigType__init_2 i64 i64 i64 -> i64
fn LogConfigType__init_2 (this p_name p_description)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_description = (jI p_description)
    local l_name : i64 = p_name
    local l_description : i64 = p_description
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigType__initFields this)
    (LogConfigType__uset_name this (deref l_name))
    (LogConfigType__uset_description this (deref l_description))
    (jm_add_1__hO (LogConfigType__sget_availableLogConfigTypes) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigType__new_2 i64 i64 -> i64
fn LogConfigType__new_2 (p_name p_description)
    returning i64
    let p_name = (jI p_name)
    let p_description = (jI p_description)
    (LogConfigType__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigType) (deref jsize_LogConfigType))
    (LogConfigType__init_2 (deref this) p_name p_description)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogConfigType__m_getName_0 i64 -> i64
fn LogConfigType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (LogConfigType__uget_name this)
# jsig LogConfigType__m_getDescription_0 i64 -> i64
fn LogConfigType__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (LogConfigType__uget_description this)
# jsig LogConfigType__m_setName_1__pS i64 i64 -> i64
fn LogConfigType__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LogConfigType__uset_name this (deref l_value))
    return 0:i64
# jsig LogConfigType__m_setDescription_1__pS i64 i64 -> i64
fn LogConfigType__m_setDescription_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LogConfigType__uset_description this (deref l_value))
    return 0:i64

