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
# jpackage org.allbinary.logic.system.security.licensing.registration
# jclass LicenseRegistrationUtil extends Object
global LicenseRegistrationUtil__sinit = 0:i64
# jsig LicenseRegistrationUtil__clinit -> i64
fn LicenseRegistrationUtil__clinit ()
    returning i64
    if ((deref LicenseRegistrationUtil__sinit) != 0:i64)
        return 0:i64
    LicenseRegistrationUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseRegistrationUtil__initFields i64 -> i64
fn LicenseRegistrationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseRegistrationUtil__init_0 i64 -> i64
fn LicenseRegistrationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseRegistrationUtil__initFields this)
    return 0:i64
# jsig LicenseRegistrationUtil__new_0 -> i64
fn LicenseRegistrationUtil__new_0 ()
    returning i64
    (LicenseRegistrationUtil__clinit)
    local this : i64 = (jnew (deref jcid_LicenseRegistrationUtil) (deref jsize_LicenseRegistrationUtil))
    (LicenseRegistrationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseRegistrationUtil__s_process_2__pOS i64 i64 -> i64
fn LicenseRegistrationUtil__s_process_2__pOS (p_abeClientInformation p_registrationId)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_registrationId = (jI p_registrationId)
    (LicenseRegistrationUtil__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_registrationId : i64 = p_registrationId
    loop ()
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSSS (jr_concat (jgetf_START_LABEL (CommonLabels__s_getInstance_0)) (jr_str "License Registration")) (jr_str "LicenseRegistrationUtil") (jgetf_PROCESS (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        local l_registrationConfiguration : i64 = (RegistrationConfiguration__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRegistrationCode_1__hS (deref l_registrationConfiguration) (deref l_registrationId))
        if ((deref jexc) != 0:i64)
            break;
        (jm_write_0 (deref l_registrationConfiguration))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashtable : i64 = (jm_toHashtable_0 (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_NAME (RegistrationConfiguration__s_getInstance_0)) (deref l_registrationId))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jr_str "message") (jm_get_0 (SpecialMessageUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_get_1__hO__xABHashtable (XmlRpcRemoteLicenseRegistrationClient__new_1 (deref l_abeClientInformation)) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSSSU (jr_str "License Registration Exception") (jr_str "LicenseRegistrationUtil") (jr_str "License Registration") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

