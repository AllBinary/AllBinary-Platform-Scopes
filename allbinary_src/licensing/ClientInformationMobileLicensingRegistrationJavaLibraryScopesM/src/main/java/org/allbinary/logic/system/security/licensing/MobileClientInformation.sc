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
# jclass MobileClientInformation extends AbeClientInformation
global MobileClientInformation__sinit = 0:i64
global MobileClientInformation__sv_DESC = 0:i64
# jsig MobileClientInformation__sget_DESC -> i64
fn MobileClientInformation__sget_DESC ()
    returning i64
    (MobileClientInformation__clinit)
    return (deref MobileClientInformation__sv_DESC)
# jsig MobileClientInformation__sset_DESC i64 -> i64
fn MobileClientInformation__sset_DESC (v)
    returning i64
    let v = (jI v)
    (MobileClientInformation__clinit)
    MobileClientInformation__sv_DESC = v
    return v
global MobileClientInformation__sv_ANDROID_DESC = 0:i64
# jsig MobileClientInformation__sget_ANDROID_DESC -> i64
fn MobileClientInformation__sget_ANDROID_DESC ()
    returning i64
    (MobileClientInformation__clinit)
    return (deref MobileClientInformation__sv_ANDROID_DESC)
# jsig MobileClientInformation__sset_ANDROID_DESC i64 -> i64
fn MobileClientInformation__sset_ANDROID_DESC (v)
    returning i64
    let v = (jI v)
    (MobileClientInformation__clinit)
    MobileClientInformation__sv_ANDROID_DESC = v
    return v
# jsig MobileClientInformation__clinit -> i64
fn MobileClientInformation__clinit ()
    returning i64
    if ((deref MobileClientInformation__sinit) != 0:i64)
        return 0:i64
    MobileClientInformation__sinit = 1:i64
    (AbeClientInformation__clinit)
    MobileClientInformation__sv_DESC = (jr_str "Mobile")
    MobileClientInformation__sv_ANDROID_DESC = (jr_concat (jr_str "Android") (MobileClientInformation__sget_DESC))
    return 0:i64
# jsig MobileClientInformation__initFields i64 -> i64
fn MobileClientInformation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MobileClientInformation__init_4 i64 i64 i64 i64 i64 -> i64
fn MobileClientInformation__init_4 (this p_name p_version p_specialName p_shortName)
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
    (AbeClientInformation__init_4 this (deref l_name) (deref l_version) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_specialName)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_get_0 (PartnerIdentifierFileUtil__s_getInstance_0)))) (deref l_shortName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MobileClientInformation__initFields this)
    local l_string : i64 = (jm_getSpecialName_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_number : i64 = (jm_substring_1__hI (deref l_string) (ji ((jm_length_0 (deref l_string)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((Integer__s_getInteger_1__hS (deref l_number)) == 0:i64)))
        (jm_setHardSale_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isHardSale_0 this))
        (jm_putF_3__hSOS (MobileClientInformation__uget_logUtil this) (jr_str "Use Hard Coded Selling") this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (MobileClientInformation__uget_logUtil this) (jr_str "Don't Use Hard Coded Selling") this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MobileClientInformation__new_4 i64 i64 i64 i64 -> i64
fn MobileClientInformation__new_4 (p_name p_version p_specialName p_shortName)
    returning i64
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_specialName = (jI p_specialName)
    let p_shortName = (jI p_shortName)
    (MobileClientInformation__clinit)
    local this : i64 = (jnew (deref jcid_MobileClientInformation) (deref jsize_MobileClientInformation))
    (MobileClientInformation__init_4 (deref this) p_name p_version p_specialName p_shortName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MobileClientInformation__m_toHashtable_0 i64 -> i64
fn MobileClientInformation__m_toHashtable_0 (this)
    returning i64
    let this = (jI this)
    local l_hashtable : i64 = (AbeClientInformation__m_toHashtable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_registrationConfiguration : i64 = (RegistrationConfiguration__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_NAME (deref l_registrationConfiguration)) (jm_getRegistrationCode_0 (deref l_registrationConfiguration)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)

