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
# jclass ClientInformation extends Object implements AbeClientInformationInterface
# jfield ClientInformation operatingSystemInterface tsUtil name shortName version specialName hardSale licenseId licenseServers
global ClientInformation__sinit = 0:i64
# jsig ClientInformation__clinit -> i64
fn ClientInformation__clinit ()
    returning i64
    if ((deref ClientInformation__sinit) != 0:i64)
        return 0:i64
    ClientInformation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ClientInformation__initFields i64 -> i64
fn ClientInformation__initFields (this)
    returning i64
    let this = (jI this)
    (ClientInformation__uset_operatingSystemInterface this (NoOperatingSystem__sget_NO_OPERATING_SYSTEM))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClientInformation__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClientInformation__uset_hardSale this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClientInformation__uset_licenseId this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClientInformation__uset_licenseServers this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ClientInformation__init_4 i64 i64 i64 i64 i64 -> i64
fn ClientInformation__init_4 (this p_name p_version p_specialName p_shortName)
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
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClientInformation__initFields this)
    (ClientInformation__uset_name this (deref l_name))
    (ClientInformation__uset_version this (deref l_version))
    (ClientInformation__uset_specialName this (deref l_specialName))
    (ClientInformation__uset_shortName this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_shortName)) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (deref l_version))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ClientInformation__new_4 i64 i64 i64 i64 -> i64
fn ClientInformation__new_4 (p_name p_version p_specialName p_shortName)
    returning i64
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_specialName = (jI p_specialName)
    let p_shortName = (jI p_shortName)
    (ClientInformation__clinit)
    local this : i64 = (jnew (deref jcid_ClientInformation) (deref jsize_ClientInformation))
    (ClientInformation__init_4 (deref this) p_name p_version p_specialName p_shortName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ClientInformation__m_init_0 i64 -> i64
fn ClientInformation__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ClientInformation__m_getOperatingSystemInterface_0 i64 -> i64
fn ClientInformation__m_getOperatingSystemInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_operatingSystemInterface this)
# jsig ClientInformation__m_getName_0 i64 -> i64
fn ClientInformation__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_name this)
# jsig ClientInformation__m_getSpecialName_0 i64 -> i64
fn ClientInformation__m_getSpecialName_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_specialName this)
# jsig ClientInformation__m_getVersion_0 i64 -> i64
fn ClientInformation__m_getVersion_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_version this)
# jsig ClientInformation__m_getLicenseId_0 i64 -> i64
fn ClientInformation__m_getLicenseId_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_licenseId this)
# jsig ClientInformation__m_getLicenseServers_0 i64 -> i64
fn ClientInformation__m_getLicenseServers_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_licenseServers this)
# jsig ClientInformation__m_getLicenseServer_1__pI i64 i64 -> i64
fn ClientInformation__m_getLicenseServer_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (jgetf_objectArray (ClientInformation__uget_licenseServers this)) (deref l_index))
# jsig ClientInformation__m_getNumberOfLicenseServers_0 i64 -> i64
fn ClientInformation__m_getNumberOfLicenseServers_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (ClientInformation__uget_licenseServers this))
# jsig ClientInformation__m_toHashtable_0 i64 -> i64
fn ClientInformation__m_toHashtable_0 (this)
    returning i64
    let this = (jI this)
    local l_abeClientInformationData : i64 = (AbeClientInformationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_genericOperatingSystem : i64 = (jm_getOperatingSystemInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_clientInfoHashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_NAME (deref l_abeClientInformationData)) (ClientInformation__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_VERSION (deref l_abeClientInformationData)) (ClientInformation__uget_version this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_SPECIALNAME (deref l_abeClientInformationData)) (ClientInformation__uget_specialName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_clientInfoHashtable) (jgetf_LICENSEID (deref l_abeClientInformationData)) (jm_getLicenseId_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_OSNAME (deref l_abeClientInformationData)) (jm_getName_0 (deref l_genericOperatingSystem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_OSARCH (deref l_abeClientInformationData)) (jm_getArch_0 (deref l_genericOperatingSystem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_clientInfoHashtable) (jgetf_OSVERSION (deref l_abeClientInformationData)) (jm_getVersion_0 (deref l_genericOperatingSystem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_OS (deref l_abeClientInformationData)) (jm_toString_0 (deref l_genericOperatingSystem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hardwareInterface : i64 = (jm_getInstance_1__hO__xGenericOperatingSystem (SystemHardwareFactory__s_getInstance_0) (deref l_genericOperatingSystem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hardwareString : i64 = (jm_toString_0 (deref l_hardwareInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_clientInfoHashtable) (jgetf_HARDWARE (deref l_abeClientInformationData)) (deref l_hardwareString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_clientInfoHashtable)
# jsig ClientInformation__m_isSameId_1__pS i64 i64 -> i64
fn ClientInformation__m_isSameId_1__pS (this p_alicenseId)
    returning i64
    let this = (jI this)
    let p_alicenseId = (jI p_alicenseId)
    local l_alicenseId : i64 = p_alicenseId
    if (jt (jb ((jm_compareTo_2__hOS (ClientInformation__uget_tsUtil this) (jm_getLicenseId_0 this) (deref l_alicenseId)) == 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig ClientInformation__m_isLargerOrDifferentServerList_1__pO__xBasicArrayList i64 i64 -> i64
fn ClientInformation__m_isLargerOrDifferentServerList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_currentSize : i64 = (ji ((jm_size_0 (ClientInformation__uget_licenseServers this)) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > (deref l_currentSize))))
        return 1:i64
    local l_index : i64 = (deref l_size)
    local jfirst_N89949 : bool = true
    loop ()
        if (not (deref jfirst_N89949))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N89949 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_newServerName : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = (deref l_currentSize)
        local jfirst_N90031 : bool = true
        loop ()
            if (not (deref jfirst_N90031))
                l_index2 = (ji ((deref l_index2) - 1:i64))
                _;
            jfirst_N90031 = false
            if (not (jt (jb ((deref l_index2) >= 0:i64))))
                break;
            local l_nextOldServerName : i64 = (jr_aget (jgetf_objectArray (ClientInformation__uget_licenseServers this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_2__hSS (ClientInformation__uget_tsUtil this) (deref l_newServerName) (deref l_nextOldServerName)) != 0:i64)))
                return 1:i64
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ClientInformation__m_setHardSale_1__pZ i64 i64 -> i64
fn ClientInformation__m_setHardSale_1__pZ (this p_hardSale)
    returning i64
    let this = (jI this)
    let p_hardSale = (jI p_hardSale)
    local l_hardSale : i64 = p_hardSale
    (ClientInformation__uset_hardSale this (deref l_hardSale))
    return 0:i64
# jsig ClientInformation__m_isHardSale_0 i64 -> i64
fn ClientInformation__m_isHardSale_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_hardSale this)
# jsig ClientInformation__m_setOperatingSystemInterface_1__pO__xGenericOperatingSystem i64 i64 -> i64
fn ClientInformation__m_setOperatingSystemInterface_1__pO__xGenericOperatingSystem (this p_operatingSystemInterface)
    returning i64
    let this = (jI this)
    let p_operatingSystemInterface = (jI p_operatingSystemInterface)
    local l_operatingSystemInterface : i64 = p_operatingSystemInterface
    (ClientInformation__uset_operatingSystemInterface this (deref l_operatingSystemInterface))
    return 0:i64
# jsig ClientInformation__m_setLicenseId_1__pS i64 i64 -> i64
fn ClientInformation__m_setLicenseId_1__pS (this p_licenseId)
    returning i64
    let this = (jI this)
    let p_licenseId = (jI p_licenseId)
    local l_licenseId : i64 = p_licenseId
    (ClientInformation__uset_licenseId this (deref l_licenseId))
    return 0:i64
# jsig ClientInformation__m_setLicenseServers_1__pO__xBasicArrayList i64 i64 -> i64
fn ClientInformation__m_setLicenseServers_1__pO__xBasicArrayList (this p_licenseServers)
    returning i64
    let this = (jI this)
    let p_licenseServers = (jI p_licenseServers)
    local l_licenseServers : i64 = p_licenseServers
    (ClientInformation__uset_licenseServers this (deref l_licenseServers))
    return 0:i64
# jsig ClientInformation__m_toShortString_0 i64 -> i64
fn ClientInformation__m_toShortString_0 (this)
    returning i64
    let this = (jI this)
    return (ClientInformation__uget_shortName this)

