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
# jclass AbeLicenseInterfaceFactory extends Object
# jfield AbeLicenseInterfaceFactory logUtil commonStrings time check checkPeriod abeLicenseInterface
global AbeLicenseInterfaceFactory__sinit = 0:i64
global AbeLicenseInterfaceFactory__sv_SINGLETON = 0:i64
# jsig AbeLicenseInterfaceFactory__sget_SINGLETON -> i64
fn AbeLicenseInterfaceFactory__sget_SINGLETON ()
    returning i64
    (AbeLicenseInterfaceFactory__clinit)
    return (deref AbeLicenseInterfaceFactory__sv_SINGLETON)
# jsig AbeLicenseInterfaceFactory__sset_SINGLETON i64 -> i64
fn AbeLicenseInterfaceFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (AbeLicenseInterfaceFactory__clinit)
    AbeLicenseInterfaceFactory__sv_SINGLETON = v
    return v
# jsig AbeLicenseInterfaceFactory__clinit -> i64
fn AbeLicenseInterfaceFactory__clinit ()
    returning i64
    if ((deref AbeLicenseInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    AbeLicenseInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    AbeLicenseInterfaceFactory__sv_SINGLETON = (AbeLicenseInterfaceFactory__new_0)
    return 0:i64
# jsig AbeLicenseInterfaceFactory__initFields i64 -> i64
fn AbeLicenseInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AbeLicenseInterfaceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseInterfaceFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseInterfaceFactory__uset_time this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseInterfaceFactory__uset_check this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseInterfaceFactory__uset_checkPeriod this 36000000:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseInterfaceFactory__uset_abeLicenseInterface this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeLicenseInterfaceFactory__s_getInstance_0 -> i64
fn AbeLicenseInterfaceFactory__s_getInstance_0 ()
    returning i64
    (AbeLicenseInterfaceFactory__clinit)
    return (AbeLicenseInterfaceFactory__sget_SINGLETON)
# jsig AbeLicenseInterfaceFactory__init_0 i64 -> i64
fn AbeLicenseInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeLicenseInterfaceFactory__initFields this)
    return 0:i64
# jsig AbeLicenseInterfaceFactory__new_0 -> i64
fn AbeLicenseInterfaceFactory__new_0 ()
    returning i64
    (AbeLicenseInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_AbeLicenseInterfaceFactory) (deref jsize_AbeLicenseInterfaceFactory))
    (AbeLicenseInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeLicenseInterfaceFactory__m_getLicenseInstance_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn AbeLicenseInterfaceFactory__m_getLicenseInstance_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    if (jt (AbeLicenseInterfaceFactory__u_isTimeToGetKey_0 this))
        return (jm_get_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    else
        return (AbeLicenseInterfaceFactory__uget_abeLicenseInterface this)
# jsig AbeLicenseInterfaceFactory__m_get_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn AbeLicenseInterfaceFactory__m_get_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    loop ()
        (jm_putF_3__hSOS (AbeLicenseInterfaceFactory__uget_logUtil this) (jr_str "Getting Keys") this (jgetf_GET (AbeLicenseInterfaceFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (AbeLicenseInterfaceFactory__uset_abeLicenseInterface this (AbeNoLicense__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_licenseClient : i64 = (AbeLicenseClient__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (AbeLicenseInterfaceFactory__uset_abeLicenseInterface this (jm_get_1__hO__xAbeClientInformationInterface (deref l_licenseClient) (deref l_abeClientInformation)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((AbeLicenseInterfaceFactory__uget_abeLicenseInterface this) != 0:i64)))
            (jm_putF_3__hSOS (AbeLicenseInterfaceFactory__uget_logUtil this) (jr_concat (jr_str "Default Key: ") (jm_getKey_1__hS (AbeLicenseInterfaceFactory__uget_abeLicenseInterface this) (jgetf_KEY (AbeClientInformationData__s_getInstance_0)))) this (jgetf_GET (AbeLicenseInterfaceFactory__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (AbeLicenseInterfaceFactory__uget_abeLicenseInterface this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbeLicenseInterfaceFactory__uget_logUtil this) (jr_str "Licensing IO Error") this (jgetf_GET (AbeLicenseInterfaceFactory__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (LicensingException__new_1 (jr_str "License Server Connection Error")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (AbeLicenseInterfaceFactory__uget_logUtil this) (jr_str "Licensing Failure") this (jgetf_GET (AbeLicenseInterfaceFactory__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jthrow (LicensingException__new_1 (jr_concat (jr_str "Unknown License Failure: ") (jr_classNameOf this))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeLicenseInterfaceFactory__m_isTimeToGetKey_0 i64 -> i64
fn AbeLicenseInterfaceFactory__m_isTimeToGetKey_0 (this)
    returning i64
    let this = (jI this)
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_currentTime : i64 = (jm_getTimeInMillis_0 (deref l_calendar))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((AbeLicenseInterfaceFactory__uget_abeLicenseInterface this) == 0:i64))) or (jt (jb ((AbeLicenseInterfaceFactory__uget_abeLicenseInterface this) == (AbeNoLicense__s_getInstance_0))))))) or (jt (jnot (jm_hasKey_0 (AbeLicenseInterfaceFactory__uget_abeLicenseInterface this))))))) or (jt (AbeLicenseInterfaceFactory__u_isCheck_0 this))))) or (jt (jb ((jlsub (deref l_currentTime) (AbeLicenseInterfaceFactory__uget_checkPeriod this)) > (AbeLicenseInterfaceFactory__uget_time this)))))))
        (AbeLicenseInterfaceFactory__uset_abeLicenseInterface this 0:i64)
        (AbeLicenseInterfaceFactory__uset_time this (deref l_currentTime))
        return 1:i64
    else
        return 0:i64
# jsig AbeLicenseInterfaceFactory__m_setCheck_1__pZ i64 i64 -> i64
fn AbeLicenseInterfaceFactory__m_setCheck_1__pZ (this p_check)
    returning i64
    let this = (jI this)
    let p_check = (jI p_check)
    local l_check : i64 = p_check
    (AbeLicenseInterfaceFactory__uset_check this (deref l_check))
    return 0:i64
# jsig AbeLicenseInterfaceFactory__m_isCheck_0 i64 -> i64
fn AbeLicenseInterfaceFactory__m_isCheck_0 (this)
    returning i64
    let this = (jI this)
    return (AbeLicenseInterfaceFactory__uget_check this)

