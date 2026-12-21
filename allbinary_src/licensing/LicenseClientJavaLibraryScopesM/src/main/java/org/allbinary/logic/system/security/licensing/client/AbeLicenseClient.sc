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
# jpackage org.allbinary.logic.system.security.licensing.client
# jclass AbeLicenseClient extends Object
# jfield AbeLicenseClient logUtil commonStrings MINSERVERS
global AbeLicenseClient__sinit = 0:i64
# jsig AbeLicenseClient__clinit -> i64
fn AbeLicenseClient__clinit ()
    returning i64
    if ((deref AbeLicenseClient__sinit) != 0:i64)
        return 0:i64
    AbeLicenseClient__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbeLicenseClient__initFields i64 -> i64
fn AbeLicenseClient__initFields (this)
    returning i64
    let this = (jI this)
    (AbeLicenseClient__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseClient__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseClient__uset_MINSERVERS this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeLicenseClient__init_0 i64 -> i64
fn AbeLicenseClient__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseClient__initFields this)
    return 0:i64
# jsig AbeLicenseClient__new_0 -> i64
fn AbeLicenseClient__new_0 ()
    returning i64
    (AbeLicenseClient__clinit)
    local this : i64 = (jnew (deref jcid_AbeLicenseClient) (deref jsize_AbeLicenseClient))
    (AbeLicenseClient__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeLicenseClient__m_get_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn AbeLicenseClient__m_get_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    loop ()
        (jm_putF_3__hSOS (AbeLicenseClient__uget_logUtil this) (jgetf_START (AbeLicenseClient__uget_commonStrings this)) this (jgetf_GET (AbeLicenseClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_xmlRpcAbeLicenseClient : i64 = (XmlRpcAbeLicenseRetrievalClient__new_1 (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            break;
        local l_abeLicenseInterface : i64 = (jm_get_1__hN (deref l_xmlRpcAbeLicenseClient) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_licenseId : i64 = (jm_getLicenseId_0 (deref l_abeLicenseInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_servers : i64 = (jm_getServers_0 (deref l_abeLicenseInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_isNewLicenseId : i64 = 0:i64
        local l_isBetterServerList : i64 = 0:i64
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getLicenseId_0 (deref l_abeClientInformation)))) and (jt (jnot (jm_isSameId_1__hS (deref l_abeClientInformation) (deref l_licenseId)))))))
            l_isNewLicenseId = 1:i64
            _;
        if (jt (jb ((jt (jb ((jm_size_0 (deref l_servers)) >= (AbeLicenseClient__uget_MINSERVERS this)))) and (jt (jm_isLargerOrDifferentServerList_1__hO__xBasicArrayList (deref l_abeClientInformation) (deref l_servers))))))
            l_isBetterServerList = 1:i64
            _;
        if (jt (jb ((jt (deref l_isBetterServerList)) or (jt (deref l_isNewLicenseId)))))
            local l_initInfo : i64 = (jm_read_0 (LicenseInitInfoUtil__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setLicenseId_1__hS (deref l_initInfo) (deref l_licenseId))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setServerList_1__hO__xBasicArrayList (deref l_initInfo) (deref l_servers))
            if ((deref jexc) != 0:i64)
                break;
            (jm_write_1__hO__xLicenseInitInfo (LicenseInitInfoUtil__s_getInstance_0) (deref l_initInfo))
            if ((deref jexc) != 0:i64)
                break;
            (jm_init_0 (deref l_abeClientInformation))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_putF_3__hSOS (AbeLicenseClient__uget_logUtil this) (jgetf_END (AbeLicenseClient__uget_commonStrings this)) this (jgetf_GET (AbeLicenseClient__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_abeLicenseInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

