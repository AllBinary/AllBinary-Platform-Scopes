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
# jpackage org.allbinary.business.init
# jclass InitInfo2 extends Object
# jfield InitInfo2 directory
global InitInfo2__sinit = 0:i64
global InitInfo2__sv_instance = 0:i64
# jsig InitInfo2__sget_instance -> i64
fn InitInfo2__sget_instance ()
    returning i64
    (InitInfo2__clinit)
    return (deref InitInfo2__sv_instance)
# jsig InitInfo2__sset_instance i64 -> i64
fn InitInfo2__sset_instance (v)
    returning i64
    let v = (jI v)
    (InitInfo2__clinit)
    InitInfo2__sv_instance = v
    return v
# jsig InitInfo2__clinit -> i64
fn InitInfo2__clinit ()
    returning i64
    if ((deref InitInfo2__sinit) != 0:i64)
        return 0:i64
    InitInfo2__sinit = 1:i64
    (Object__clinit)
    InitInfo2__sv_instance = (InitInfo2__new_0)
    return 0:i64
# jsig InitInfo2__initFields i64 -> i64
fn InitInfo2__initFields (this)
    returning i64
    let this = (jI this)
    (InitInfo2__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo2__init_0 i64 -> i64
fn InitInfo2__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InitInfo2__initFields this)
# jsig InitInfo2__new_0 -> i64
fn InitInfo2__new_0 ()
    returning i64
    (InitInfo2__clinit)
    local this : i64 = (jnew (deref jcid_InitInfo2) (deref jsize_InitInfo2))
    (InitInfo2__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitInfo2__s_getInstance_0 -> i64
fn InitInfo2__s_getInstance_0 ()
    returning i64
    (InitInfo2__clinit)
    return (InitInfo2__sget_instance)
# jsig InitInfo2__m_isTestHtmlPathValid_1__pO__xAbPath i64 i64 -> i64
fn InitInfo2__m_isTestHtmlPathValid_1__pO__xAbPath (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (jm_create_1__hO__xAbPath (InitInfo2__uget_directory this) (deref l_value))
# jsig InitInfo2__m_isMainPathValid_1__pO__xAbPath i64 i64 -> i64
fn InitInfo2__m_isMainPathValid_1__pO__xAbPath (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (jm_create_1__hO__xAbPath (InitInfo2__uget_directory this) (deref l_value))

