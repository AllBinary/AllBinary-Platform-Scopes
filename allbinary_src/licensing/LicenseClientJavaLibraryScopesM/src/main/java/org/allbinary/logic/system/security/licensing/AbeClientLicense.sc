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
# jclass AbeClientLicense extends Object implements AbeLicenseInterface
# jfield AbeClientLicense hashtable id servers special licenseType
global AbeClientLicense__sinit = 0:i64
# jsig AbeClientLicense__clinit -> i64
fn AbeClientLicense__clinit ()
    returning i64
    if ((deref AbeClientLicense__sinit) != 0:i64)
        return 0:i64
    AbeClientLicense__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbeClientLicense__initFields i64 -> i64
fn AbeClientLicense__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbeClientLicense__init_1 i64 i64 -> i64
fn AbeClientLicense__init_1 (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientLicense__initFields this)
    (AbeClientLicense__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abeClientInformationData : i64 = (AbeClientInformationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyValue : i64 = (jm_get_1__hS (deref l_hashtable) (jgetf_KEY (deref l_abeClientInformationData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_keyValue) != 0:i64)))
        if (jt (jb (jisa (jclass (deref l_keyValue)) (deref jcid_String))))
            (jm_put_2__hSO__xString_Any (AbeClientLicense__uget_hashtable this) (jgetf_KEY (deref l_abeClientInformationData)) (deref l_keyValue))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (AbeClientLicense__uset_id this (jm_get_1__hS (deref l_hashtable) (jgetf_LICENSEID (deref l_abeClientInformationData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_get_1__hS (deref l_hashtable) (jgetf_LICENSESERVERS (deref l_abeClientInformationData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientLicense__uset_servers this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69169 : bool = true
    loop ()
        if (not (deref jfirst_N69169))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69169 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_add_1__hU (AbeClientLicense__uget_servers this) (jm_get_1__hI (deref l_vector) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSpecial_1__hS this (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashtable) (jgetf_SPECIAL (deref l_abeClientInformationData)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_licenseTypeString : i64 = (jm_getNonNull_1__hO__xString (deref l_stringUtil) (jm_get_1__hS (deref l_hashtable) (jgetf_LICENSE_TYPE (deref l_abeClientInformationData))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClientLicense__uset_licenseType this (jm_getInstance_1__hS (LicenseTypeFactory__s_getInstance_0) (deref l_licenseTypeString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClientLicense__new_1 i64 -> i64
fn AbeClientLicense__new_1 (p_hashtable)
    returning i64
    let p_hashtable = (jI p_hashtable)
    (AbeClientLicense__clinit)
    local this : i64 = (jnew (deref jcid_AbeClientLicense) (deref jsize_AbeClientLicense))
    (AbeClientLicense__init_1 (deref this) p_hashtable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeClientLicense__s_hasRequiredKeys_1__pO i64 -> i64
fn AbeClientLicense__s_hasRequiredKeys_1__pO (p_resultHashtable)
    returning i64
    let p_resultHashtable = (jI p_resultHashtable)
    (AbeClientLicense__clinit)
    local l_resultHashtable : i64 = p_resultHashtable
    local l_abeClientInformationData : i64 = (AbeClientInformationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (jm_containsKey_1__hS (deref l_resultHashtable) (jgetf_LICENSEID (deref l_abeClientInformationData)))) and (jt (jm_containsKey_1__hS (deref l_resultHashtable) (jgetf_LICENSESERVERS (deref l_abeClientInformationData))))))) and (jt (jm_containsKey_1__hS (deref l_resultHashtable) (jgetf_KEY (deref l_abeClientInformationData))))))) and (jt (jm_containsKey_1__hS (deref l_resultHashtable) (jgetf_LICENSE_TYPE (deref l_abeClientInformationData)))))))
        return 1:i64
    else
        return 0:i64
# jsig AbeClientLicense__m_hasKey_0 i64 -> i64
fn AbeClientLicense__m_hasKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isValid_0 this)
# jsig AbeClientLicense__m_getKey_1__pS i64 i64 -> i64
fn AbeClientLicense__m_getKey_1__pS (this p_keyName)
    returning i64
    let this = (jI this)
    let p_keyName = (jI p_keyName)
    local l_keyName : i64 = p_keyName
    return (jm_get_1__hS (AbeClientLicense__uget_hashtable this) (deref l_keyName))
# jsig AbeClientLicense__m_getLicenseId_0 i64 -> i64
fn AbeClientLicense__m_getLicenseId_0 (this)
    returning i64
    let this = (jI this)
    return (AbeClientLicense__uget_id this)
# jsig AbeClientLicense__m_getServers_0 i64 -> i64
fn AbeClientLicense__m_getServers_0 (this)
    returning i64
    let this = (jI this)
    return (AbeClientLicense__uget_servers this)
# jsig AbeClientLicense__m_isValid_0 i64 -> i64
fn AbeClientLicense__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hO (deref l_stringValidationUtil) (jm_getKey_1__hS this (jgetf_KEY (AbeClientInformationData__s_getInstance_0))))))
        return 1:i64
    return 0:i64
# jsig AbeClientLicense__m_toString_0 i64 -> i64
fn AbeClientLicense__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_BREAK : i64 = (jr_str "<br/>")
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "License Id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getLicenseId_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_BREAK))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Is Valid: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isValid_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_BREAK))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Keys: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (AbeClientLicense__uget_hashtable this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_BREAK))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_serverVector : i64 = (jm_getServers_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_serverVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70785 : bool = true
    loop ()
        if (not (deref jfirst_N70785))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70785 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextServerString : i64 = (jm_get_1__hI (deref l_serverVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Server: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_nextServerString))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_BREAK))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AbeClientLicense__m_setSpecial_1__pS i64 i64 -> i64
fn AbeClientLicense__m_setSpecial_1__pS (this p_special)
    returning i64
    let this = (jI this)
    let p_special = (jI p_special)
    local l_special : i64 = p_special
    (AbeClientLicense__uset_special this (deref l_special))
    return 0:i64
# jsig AbeClientLicense__m_getSpecial_0 i64 -> i64
fn AbeClientLicense__m_getSpecial_0 (this)
    returning i64
    let this = (jI this)
    return (AbeClientLicense__uget_special this)
# jsig AbeClientLicense__m_getLicenseType_0 i64 -> i64
fn AbeClientLicense__m_getLicenseType_0 (this)
    returning i64
    let this = (jI this)
    return (AbeClientLicense__uget_licenseType this)

