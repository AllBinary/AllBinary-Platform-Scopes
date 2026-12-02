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
# jclass LicenseInterfaceSingleton extends Object
global LicenseInterfaceSingleton__sinit = 0:i64
global LicenseInterfaceSingleton__sv_licenseInterface = 0:i64
# jsig LicenseInterfaceSingleton__sget_licenseInterface -> i64
fn LicenseInterfaceSingleton__sget_licenseInterface ()
    returning i64
    (LicenseInterfaceSingleton__clinit)
    return (deref LicenseInterfaceSingleton__sv_licenseInterface)
# jsig LicenseInterfaceSingleton__sset_licenseInterface i64 -> i64
fn LicenseInterfaceSingleton__sset_licenseInterface (v)
    returning i64
    let v = (jI v)
    (LicenseInterfaceSingleton__clinit)
    LicenseInterfaceSingleton__sv_licenseInterface = v
    return v
# jsig LicenseInterfaceSingleton__clinit -> i64
fn LicenseInterfaceSingleton__clinit ()
    returning i64
    if ((deref LicenseInterfaceSingleton__sinit) != 0:i64)
        return 0:i64
    LicenseInterfaceSingleton__sinit = 1:i64
    (Object__clinit)
    LicenseInterfaceSingleton__sv_licenseInterface = (AbeNoLicense__s_getInstance_0)
    return 0:i64
# jsig LicenseInterfaceSingleton__initFields i64 -> i64
fn LicenseInterfaceSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseInterfaceSingleton__init_0 i64 -> i64
fn LicenseInterfaceSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseInterfaceSingleton__initFields this)
# jsig LicenseInterfaceSingleton__new_0 -> i64
fn LicenseInterfaceSingleton__new_0 ()
    returning i64
    (LicenseInterfaceSingleton__clinit)
    local this : i64 = (jnew (deref jcid_LicenseInterfaceSingleton) (deref jsize_LicenseInterfaceSingleton))
    (LicenseInterfaceSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseInterfaceSingleton__s_getInstance_0 -> i64
fn LicenseInterfaceSingleton__s_getInstance_0 ()
    returning i64
    (LicenseInterfaceSingleton__clinit)
    return (LicenseInterfaceSingleton__sget_licenseInterface)
# jsig LicenseInterfaceSingleton__s_init_1__pO i64 -> i64
fn LicenseInterfaceSingleton__s_init_1__pO (p_licenseInterface)
    returning i64
    let p_licenseInterface = (jI p_licenseInterface)
    (LicenseInterfaceSingleton__clinit)
    local l_licenseInterface : i64 = p_licenseInterface
    if (jt (jb ((deref l_licenseInterface) != 0:i64)))
        (LicenseInterfaceSingleton__sset_licenseInterface (deref l_licenseInterface))
        _;
    return 0:i64

