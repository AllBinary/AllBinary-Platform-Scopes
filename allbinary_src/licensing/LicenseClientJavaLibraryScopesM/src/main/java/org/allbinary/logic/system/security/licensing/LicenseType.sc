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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LicenseType extends Object
# jfield LicenseType name
global LicenseType__sinit = 0:i64
# jsig LicenseType__clinit -> i64
fn LicenseType__clinit ()
    returning i64
    if ((deref LicenseType__sinit) != 0:i64)
        return 0:i64
    LicenseType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseType__initFields i64 -> i64
fn LicenseType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseType__init_1 i64 i64 -> i64
fn LicenseType__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseType__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseType__new_1 i64 -> i64
fn LicenseType__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (LicenseType__clinit)
    local this : i64 = (jnew (deref jcid_LicenseType) (deref jsize_LicenseType))
    (LicenseType__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseType__m_setName_1__pS i64 i64 -> i64
fn LicenseType__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (LicenseType__uset_name this (deref l_name))
    return 0:i64
# jsig LicenseType__m_getName_0 i64 -> i64
fn LicenseType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (LicenseType__uget_name this)

