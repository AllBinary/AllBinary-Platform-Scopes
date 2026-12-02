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
# jclass AbeClientInformation extends ClientInformation
# jfield AbeClientInformation logUtil
global AbeClientInformation__sinit = 0:i64
# jsig AbeClientInformation__clinit -> i64
fn AbeClientInformation__clinit ()
    returning i64
    if ((deref AbeClientInformation__sinit) != 0:i64)
        return 0:i64
    AbeClientInformation__sinit = 1:i64
    (ClientInformation__clinit)
    return 0:i64
# jsig AbeClientInformation__initFields i64 -> i64
fn AbeClientInformation__initFields (this)
    returning i64
    let this = (jI this)
    (AbeClientInformation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClientInformation__init_4 i64 i64 i64 i64 i64 -> i64
fn AbeClientInformation__init_4 (this p_name p_version p_specialName p_shortName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_specialName = (jI p_specialName)
    let p_shortName = (jI p_shortName)
    local l_name : i64 = p_name
    local l_version : i64 = p_version
    local l_specialName : i64 = p_specialName
    local l_shortName : i64 = p_shortName
    (ClientInformation__init_4 this (deref l_name) (deref l_version) (deref l_specialName) (deref l_shortName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientInformation__initFields this)
    return 0:i64
# jsig AbeClientInformation__new_4 i64 i64 i64 i64 -> i64
fn AbeClientInformation__new_4 (p_name p_version p_specialName p_shortName)
    returning i64
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_specialName = (jI p_specialName)
    let p_shortName = (jI p_shortName)
    (AbeClientInformation__clinit)
    local this : i64 = (jnew (deref jcid_AbeClientInformation) (deref jsize_AbeClientInformation))
    (AbeClientInformation__init_4 (deref this) p_name p_version p_specialName p_shortName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeClientInformation__m_init_0 i64 -> i64
fn AbeClientInformation__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setOperatingSystemInterface_1__hU this (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_licenseInitInfo : i64 = (jm_read_0 (LicenseInitInfoUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLicenseId_1__hS this (jm_getLicenseId_0 (deref l_licenseInitInfo)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLicenseServers_1__hU this (jm_getServerList_0 (deref l_licenseInitInfo)))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEmpty_1__hU (deref l_stringValidationUtil) (jm_getLicenseId_0 this)))
            local l_NONE : i64 = (jr_str "No License Id")
            (jm_setLicenseId_1__hS this (deref l_NONE))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hU (jm_append_1__hS (StringMaker__new_0) (jr_str "Special Name: ")) (jm_getSpecialName_0 this))) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

