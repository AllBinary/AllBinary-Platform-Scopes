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
# jpackage org.allbinary.logic.system.os
# jclass SystemProperties extends Object
# jfield SystemProperties OS_NAME OS_ARCH OS_VERSION USER_HOME
global SystemProperties__sinit = 0:i64
global SystemProperties__sv_instance = 0:i64
# jsig SystemProperties__sget_instance -> i64
fn SystemProperties__sget_instance ()
    returning i64
    (SystemProperties__clinit)
    return (deref SystemProperties__sv_instance)
# jsig SystemProperties__sset_instance i64 -> i64
fn SystemProperties__sset_instance (v)
    returning i64
    let v = (jI v)
    (SystemProperties__clinit)
    SystemProperties__sv_instance = v
    return v
# jsig SystemProperties__clinit -> i64
fn SystemProperties__clinit ()
    returning i64
    if ((deref SystemProperties__sinit) != 0:i64)
        return 0:i64
    SystemProperties__sinit = 1:i64
    (Object__clinit)
    SystemProperties__sv_instance = (SystemProperties__new_0)
    return 0:i64
# jsig SystemProperties__initFields i64 -> i64
fn SystemProperties__initFields (this)
    returning i64
    let this = (jI this)
    (SystemProperties__uset_OS_NAME this (jr_str "os.name"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemProperties__uset_OS_ARCH this (jr_str "os.arch"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemProperties__uset_OS_VERSION this (jr_str "os.version"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemProperties__uset_USER_HOME this (jr_str "user.home"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SystemProperties__s_getInstance_0 -> i64
fn SystemProperties__s_getInstance_0 ()
    returning i64
    (SystemProperties__clinit)
    return (SystemProperties__sget_instance)
# jsig SystemProperties__init_0 i64 -> i64
fn SystemProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SystemProperties__initFields this)
    return 0:i64
# jsig SystemProperties__new_0 -> i64
fn SystemProperties__new_0 ()
    returning i64
    (SystemProperties__clinit)
    local this : i64 = (jnew (deref jcid_SystemProperties) (deref jsize_SystemProperties))
    (SystemProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SystemProperties__m_getName_0 i64 -> i64
fn SystemProperties__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (System__s_getProperty_1__hS (SystemProperties__uget_OS_NAME this))
# jsig SystemProperties__m_getArch_0 i64 -> i64
fn SystemProperties__m_getArch_0 (this)
    returning i64
    let this = (jI this)
    return (System__s_getProperty_1__hS (SystemProperties__uget_OS_ARCH this))
# jsig SystemProperties__m_getVersion_0 i64 -> i64
fn SystemProperties__m_getVersion_0 (this)
    returning i64
    let this = (jI this)
    return (System__s_getProperty_1__hS (SystemProperties__uget_OS_VERSION this))
# jsig SystemProperties__m_getUserHomePath_0 i64 -> i64
fn SystemProperties__m_getUserHomePath_0 (this)
    returning i64
    let this = (jI this)
    return (System__s_getProperty_1__hS (SystemProperties__uget_USER_HOME this))

