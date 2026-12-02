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
# jpackage org.allbinary.logic.system.security.licensing.registration
# jclass RegistrationConfiguration extends Object
# jfield RegistrationConfiguration registrationCode NAME
global RegistrationConfiguration__sinit = 0:i64
global RegistrationConfiguration__sv_SINGLETON = 0:i64
# jsig RegistrationConfiguration__sget_SINGLETON -> i64
fn RegistrationConfiguration__sget_SINGLETON ()
    returning i64
    (RegistrationConfiguration__clinit)
    return (deref RegistrationConfiguration__sv_SINGLETON)
# jsig RegistrationConfiguration__sset_SINGLETON i64 -> i64
fn RegistrationConfiguration__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RegistrationConfiguration__clinit)
    RegistrationConfiguration__sv_SINGLETON = v
    return v
# jsig RegistrationConfiguration__clinit -> i64
fn RegistrationConfiguration__clinit ()
    returning i64
    if ((deref RegistrationConfiguration__sinit) != 0:i64)
        return 0:i64
    RegistrationConfiguration__sinit = 1:i64
    (Object__clinit)
    RegistrationConfiguration__sv_SINGLETON = (RegistrationConfiguration__new_0)
    return 0:i64
# jsig RegistrationConfiguration__initFields i64 -> i64
fn RegistrationConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (RegistrationConfiguration__uset_registrationCode this (jr_str "No Registration Code"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RegistrationConfiguration__uset_NAME this (jr_str "registrationid"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RegistrationConfiguration__init_0 i64 -> i64
fn RegistrationConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RegistrationConfiguration__initFields this)
    return 0:i64
# jsig RegistrationConfiguration__new_0 -> i64
fn RegistrationConfiguration__new_0 ()
    returning i64
    (RegistrationConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_RegistrationConfiguration) (deref jsize_RegistrationConfiguration))
    (RegistrationConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RegistrationConfiguration__s_getInstance_0 -> i64
fn RegistrationConfiguration__s_getInstance_0 ()
    returning i64
    (RegistrationConfiguration__clinit)
    return (RegistrationConfiguration__sget_SINGLETON)
# jsig RegistrationConfiguration__m_read_0 i64 -> i64
fn RegistrationConfiguration__m_read_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RegistrationConfiguration__m_write_0 i64 -> i64
fn RegistrationConfiguration__m_write_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RegistrationConfiguration__m_toString_0 i64 -> i64
fn RegistrationConfiguration__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1 (jm_append_1__hS (StringMaker__new_0) (jr_str "Registration Code: ")) (jr_strOf (jm_getRegistrationCode_0 this))))
# jsig RegistrationConfiguration__m_setRegistrationCode_1__pS i64 i64 -> i64
fn RegistrationConfiguration__m_setRegistrationCode_1__pS (this p_registrationCode)
    returning i64
    let this = (jI this)
    let p_registrationCode = (jI p_registrationCode)
    local l_registrationCode : i64 = p_registrationCode
    (RegistrationConfiguration__uset_registrationCode this (deref l_registrationCode))
    return 0:i64
# jsig RegistrationConfiguration__m_getRegistrationCode_0 i64 -> i64
fn RegistrationConfiguration__m_getRegistrationCode_0 (this)
    returning i64
    let this = (jI this)
    return (RegistrationConfiguration__uget_registrationCode this)

