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
# jclass LicenseStrings extends Object
# jfield LicenseStrings LOCKED
global LicenseStrings__sinit = 0:i64
global LicenseStrings__sv_instance = 0:i64
# jsig LicenseStrings__sget_instance -> i64
fn LicenseStrings__sget_instance ()
    returning i64
    (LicenseStrings__clinit)
    return (deref LicenseStrings__sv_instance)
# jsig LicenseStrings__sset_instance i64 -> i64
fn LicenseStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseStrings__clinit)
    LicenseStrings__sv_instance = v
    return v
# jsig LicenseStrings__clinit -> i64
fn LicenseStrings__clinit ()
    returning i64
    if ((deref LicenseStrings__sinit) != 0:i64)
        return 0:i64
    LicenseStrings__sinit = 1:i64
    (Object__clinit)
    LicenseStrings__sv_instance = (LicenseStrings__new_0)
    return 0:i64
# jsig LicenseStrings__initFields i64 -> i64
fn LicenseStrings__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseStrings__uset_LOCKED this (jr_str "Demo Locked Feature"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseStrings__init_0 i64 -> i64
fn LicenseStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseStrings__initFields this)
# jsig LicenseStrings__new_0 -> i64
fn LicenseStrings__new_0 ()
    returning i64
    (LicenseStrings__clinit)
    local this : i64 = (jnew (deref jcid_LicenseStrings) (deref jsize_LicenseStrings))
    (LicenseStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseStrings__s_getInstance_0 -> i64
fn LicenseStrings__s_getInstance_0 ()
    returning i64
    (LicenseStrings__clinit)
    return (LicenseStrings__sget_instance)

