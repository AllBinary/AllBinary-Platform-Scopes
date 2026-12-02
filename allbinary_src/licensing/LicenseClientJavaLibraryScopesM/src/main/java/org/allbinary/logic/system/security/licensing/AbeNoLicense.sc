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
# jclass AbeNoLicense extends Object implements AbeLicenseInterface
# jfield AbeNoLicense serverVector
global AbeNoLicense__sinit = 0:i64
global AbeNoLicense__sv_abeNoLicense = 0:i64
# jsig AbeNoLicense__sget_abeNoLicense -> i64
fn AbeNoLicense__sget_abeNoLicense ()
    returning i64
    (AbeNoLicense__clinit)
    return (deref AbeNoLicense__sv_abeNoLicense)
# jsig AbeNoLicense__sset_abeNoLicense i64 -> i64
fn AbeNoLicense__sset_abeNoLicense (v)
    returning i64
    let v = (jI v)
    (AbeNoLicense__clinit)
    AbeNoLicense__sv_abeNoLicense = v
    return v
# jsig AbeNoLicense__clinit -> i64
fn AbeNoLicense__clinit ()
    returning i64
    if ((deref AbeNoLicense__sinit) != 0:i64)
        return 0:i64
    AbeNoLicense__sinit = 1:i64
    (Object__clinit)
    AbeNoLicense__sv_abeNoLicense = (AbeNoLicense__new_0)
    return 0:i64
# jsig AbeNoLicense__initFields i64 -> i64
fn AbeNoLicense__initFields (this)
    returning i64
    let this = (jI this)
    (AbeNoLicense__uset_serverVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeNoLicense__init_0 i64 -> i64
fn AbeNoLicense__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeNoLicense__initFields this)
    return 0:i64
# jsig AbeNoLicense__new_0 -> i64
fn AbeNoLicense__new_0 ()
    returning i64
    (AbeNoLicense__clinit)
    local this : i64 = (jnew (deref jcid_AbeNoLicense) (deref jsize_AbeNoLicense))
    (AbeNoLicense__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeNoLicense__s_getInstance_0 -> i64
fn AbeNoLicense__s_getInstance_0 ()
    returning i64
    (AbeNoLicense__clinit)
    return (AbeNoLicense__sget_abeNoLicense)
# jsig AbeNoLicense__m_hasKey_0 i64 -> i64
fn AbeNoLicense__m_hasKey_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbeNoLicense__m_getKey_1__pS i64 i64 -> i64
fn AbeNoLicense__m_getKey_1__pS (this p_keyName)
    returning i64
    let this = (jI this)
    let p_keyName = (jI p_keyName)
    local l_keyName : i64 = p_keyName
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig AbeNoLicense__m_getLicenseId_0 i64 -> i64
fn AbeNoLicense__m_getLicenseId_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig AbeNoLicense__m_getSpecial_0 i64 -> i64
fn AbeNoLicense__m_getSpecial_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig AbeNoLicense__m_getServers_0 i64 -> i64
fn AbeNoLicense__m_getServers_0 (this)
    returning i64
    let this = (jI this)
    return (AbeNoLicense__uget_serverVector this)
# jsig AbeNoLicense__m_isValid_0 i64 -> i64
fn AbeNoLicense__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbeNoLicense__m_getLicenseType_0 i64 -> i64
fn AbeNoLicense__m_getLicenseType_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_UNKNOWN (LicenseTypeFactory__s_getInstance_0))

