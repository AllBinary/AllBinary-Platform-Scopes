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
# jpackage org.allbinary.logic.system.security
# jclass AbKeys extends Object
# jfield AbKeys logUtil
global AbKeys__sinit = 0:i64
global AbKeys__sv_instance = 0:i64
# jsig AbKeys__sget_instance -> i64
fn AbKeys__sget_instance ()
    returning i64
    (AbKeys__clinit)
    return (deref AbKeys__sv_instance)
# jsig AbKeys__sset_instance i64 -> i64
fn AbKeys__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbKeys__clinit)
    AbKeys__sv_instance = v
    return v
# jsig AbKeys__clinit -> i64
fn AbKeys__clinit ()
    returning i64
    if ((deref AbKeys__sinit) != 0:i64)
        return 0:i64
    AbKeys__sinit = 1:i64
    (Object__clinit)
    AbKeys__sv_instance = (AbKeys__new_0)
    return 0:i64
# jsig AbKeys__initFields i64 -> i64
fn AbKeys__initFields (this)
    returning i64
    let this = (jI this)
    (AbKeys__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbKeys__s_getInstance_0 -> i64
fn AbKeys__s_getInstance_0 ()
    returning i64
    (AbKeys__clinit)
    return (AbKeys__sget_instance)
# jsig AbKeys__init_0 i64 -> i64
fn AbKeys__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbKeys__initFields this)
    return 0:i64
# jsig AbKeys__new_0 -> i64
fn AbKeys__new_0 ()
    returning i64
    (AbKeys__clinit)
    local this : i64 = (jnew (deref jcid_AbKeys) (deref jsize_AbKeys))
    (AbKeys__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbKeys__m_getKey_2__pOS__xAbeClientInformationInterface_String i64 i64 i64 -> i64
fn AbKeys__m_getKey_2__pOS__xAbeClientInformationInterface_String (this p_abeClientInformation p_keyName)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_keyName = (jI p_keyName)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_keyName : i64 = p_keyName
    loop ()
        (jm_putF_3__hSOS (AbKeys__uget_logUtil this) (jr_concat (jr_str "Getting Key: ") (deref l_keyName)) this (jr_str "getKey"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_keyName) (jr_str "DirectX 8")) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_keyName) (jr_str "DirectX")) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (deref l_keyName) (jr_str "Low Level")) == 0:i64)))))) or (jt (jb ((jm_compareTo_1__hS (deref l_keyName) (jr_str "System Drivers")) == 0:i64))))))
            return (jr_str "Temp For Input Library")
        return (jm_getKey_1__hS (jm_getLicenseInstance_1__hO__xAbeClientInformationInterface (AbeLicenseInterfaceFactory__s_getInstance_0) (deref l_abeClientInformation)) (deref l_keyName))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (AbKeys__uget_logUtil this) (jr_str "Licensing Failure") this (jr_str "getKey()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jthrow (LicensingException__new_1 (jr_str "Unknown License Failure")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

