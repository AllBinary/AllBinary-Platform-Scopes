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
# jclass LicenseInitInfoUtil extends Object
# jfield LicenseInitInfoUtil lockObject INITFILENAME ABOUT PRIVACY_POLICY OFFICIAL_ALLBINARY_SERVICES_SERVER
global LicenseInitInfoUtil__sinit = 0:i64
global LicenseInitInfoUtil__sv_instance = 0:i64
# jsig LicenseInitInfoUtil__sget_instance -> i64
fn LicenseInitInfoUtil__sget_instance ()
    returning i64
    (LicenseInitInfoUtil__clinit)
    return (deref LicenseInitInfoUtil__sv_instance)
# jsig LicenseInitInfoUtil__sset_instance i64 -> i64
fn LicenseInitInfoUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseInitInfoUtil__clinit)
    LicenseInitInfoUtil__sv_instance = v
    return v
# jsig LicenseInitInfoUtil__clinit -> i64
fn LicenseInitInfoUtil__clinit ()
    returning i64
    if ((deref LicenseInitInfoUtil__sinit) != 0:i64)
        return 0:i64
    LicenseInitInfoUtil__sinit = 1:i64
    (Object__clinit)
    LicenseInitInfoUtil__sv_instance = (LicenseInitInfoUtil__new_0)
    return 0:i64
# jsig LicenseInitInfoUtil__initFields i64 -> i64
fn LicenseInitInfoUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseInitInfoUtil__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_INITFILENAME this (jr_str "licenseinitdata.dat"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_ABOUT this (jr_str "about"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_PRIVACY_POLICY this (jr_str "privacy_policy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_OFFICIAL_ALLBINARY_SERVICES_SERVER this (jr_str "https://services.allbinary.com/LicServ/serverssl.php"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfoUtil__s_getInstance_0 -> i64
fn LicenseInitInfoUtil__s_getInstance_0 ()
    returning i64
    (LicenseInitInfoUtil__clinit)
    return (LicenseInitInfoUtil__sget_instance)
# jsig LicenseInitInfoUtil__m_setFilePath_1__pS i64 i64 -> i64
fn LicenseInitInfoUtil__m_setFilePath_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    return 0:i64
# jsig LicenseInitInfoUtil__init_0 i64 -> i64
fn LicenseInitInfoUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__initFields this)
    return 0:i64
# jsig LicenseInitInfoUtil__new_0 -> i64
fn LicenseInitInfoUtil__new_0 ()
    returning i64
    (LicenseInitInfoUtil__clinit)
    local this : i64 = (jnew (deref jcid_LicenseInitInfoUtil) (deref jsize_LicenseInitInfoUtil))
    (LicenseInitInfoUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseInitInfoUtil__m_write_1__pO__xLicenseInitInfo i64 i64 -> i64
fn LicenseInitInfoUtil__m_write_1__pO__xLicenseInitInfo (this p_initData)
    returning i64
    let this = (jI this)
    let p_initData = (jI p_initData)
    local l_initData : i64 = p_initData
    return 0:i64
# jsig LicenseInitInfoUtil__m_read_0 i64 -> i64
fn LicenseInitInfoUtil__m_read_0 (this)
    returning i64
    let this = (jI this)
    return (jm_readAgain_1__hI this 0:i64)
# jsig LicenseInitInfoUtil__m_readAgain_1__pI i64 i64 -> i64
fn LicenseInitInfoUtil__m_readAgain_1__pI (this p_initializeCounter)
    returning i64
    let this = (jI this)
    let p_initializeCounter = (jI p_initializeCounter)
    local l_initializeCounter : i64 = p_initializeCounter
    local l_licenseInitInfo : i64 = (LicenseInitInfo__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clearServers_0 (deref l_licenseInitInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addServer_1__hS (deref l_licenseInitInfo) (LicenseInitInfoUtil__uget_OFFICIAL_ALLBINARY_SERVICES_SERVER this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_licenseInitInfo)

