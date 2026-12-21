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
# jclass LicenseInitInfo extends Object
# jfield LicenseInitInfo id serverVector
global LicenseInitInfo__sinit = 0:i64
# jsig LicenseInitInfo__clinit -> i64
fn LicenseInitInfo__clinit ()
    returning i64
    if ((deref LicenseInitInfo__sinit) != 0:i64)
        return 0:i64
    LicenseInitInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseInitInfo__initFields i64 -> i64
fn LicenseInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseInitInfo__uset_id this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfo__uset_serverVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfo__init_0 i64 -> i64
fn LicenseInitInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfo__initFields this)
    return 0:i64
# jsig LicenseInitInfo__new_0 -> i64
fn LicenseInitInfo__new_0 ()
    returning i64
    (LicenseInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_LicenseInitInfo) (deref jsize_LicenseInitInfo))
    (LicenseInitInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseInitInfo__m_getLicenseId_0 i64 -> i64
fn LicenseInitInfo__m_getLicenseId_0 (this)
    returning i64
    let this = (jI this)
    return (LicenseInitInfo__uget_id this)
# jsig LicenseInitInfo__m_getServer_1__pI i64 i64 -> i64
fn LicenseInitInfo__m_getServer_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (jgetf_objectArray (LicenseInitInfo__uget_serverVector this)) (deref l_index))
# jsig LicenseInitInfo__m_getNumberOfServers_0 i64 -> i64
fn LicenseInitInfo__m_getNumberOfServers_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (LicenseInitInfo__uget_serverVector this))
# jsig LicenseInitInfo__m_setLicenseId_1__pS i64 i64 -> i64
fn LicenseInitInfo__m_setLicenseId_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LicenseInitInfo__uset_id this (deref l_value))
    return 0:i64
# jsig LicenseInitInfo__m_clearServers_0 i64 -> i64
fn LicenseInitInfo__m_clearServers_0 (this)
    returning i64
    let this = (jI this)
    (LicenseInitInfo__uset_serverVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfo__m_setServer_2__pSI i64 i64 i64 -> i64
fn LicenseInitInfo__m_setServer_2__pSI (this p_value p_index)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_index = (jI p_index)
    local l_value : i64 = p_value
    local l_index : i64 = p_index
    (jm_addAt_2__hIS (LicenseInitInfo__uget_serverVector this) (deref l_index) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfo__m_addServer_1__pS i64 i64 -> i64
fn LicenseInitInfo__m_addServer_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_add_1__hS (LicenseInitInfo__uget_serverVector this) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfo__m_getServerList_0 i64 -> i64
fn LicenseInitInfo__m_getServerList_0 (this)
    returning i64
    let this = (jI this)
    return (LicenseInitInfo__uget_serverVector this)
# jsig LicenseInitInfo__m_setServerList_1__pO__xBasicArrayList i64 i64 -> i64
fn LicenseInitInfo__m_setServerList_1__pO__xBasicArrayList (this p_servers)
    returning i64
    let this = (jI this)
    let p_servers = (jI p_servers)
    local l_servers : i64 = p_servers
    if (jt (jb ((DebugFactory__s_getInstance_0) == (NoDebug__s_getInstance_0))))
        (LicenseInitInfo__uset_serverVector this (deref l_servers))
        _;
    return 0:i64

