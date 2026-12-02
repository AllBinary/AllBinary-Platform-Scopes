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
# jpackage org.allbinary.business.user.commerce.inventory.item.download
# jclass DownloadableItem extends Object
# jfield DownloadableItem id basicItemId enabled system platform specialName version changes licenseFile file size validTime retries
global DownloadableItem__sinit = 0:i64
# jsig DownloadableItem__clinit -> i64
fn DownloadableItem__clinit ()
    returning i64
    if ((deref DownloadableItem__sinit) != 0:i64)
        return 0:i64
    DownloadableItem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DownloadableItem__initFields i64 -> i64
fn DownloadableItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownloadableItem__init_1 i64 i64 -> i64
fn DownloadableItem__init_1 (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__initFields this)
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_id this (jm_getNext_0 (ProductIdGenerator__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_basicItemId this (deref l_id))
    (DownloadableItem__uset_enabled this (jgetf_YES (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_system this (jr_str "Java"))
    (DownloadableItem__uset_platform this (jr_str "Android"))
    (DownloadableItem__uset_specialName this (deref l_EMPTY_STRING))
    (DownloadableItem__uset_version this (deref l_EMPTY_STRING))
    (DownloadableItem__uset_changes this (deref l_EMPTY_STRING))
    (DownloadableItem__uset_licenseFile this (deref l_EMPTY_STRING))
    (DownloadableItem__uset_file this (deref l_EMPTY_STRING))
    (DownloadableItem__uset_size this (Long__s_valueOf_1__hI 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_validTime this (Long__s_valueOf_1__hI 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_retries this (deref l_EMPTY_STRING))
    return 0:i64
# jsig DownloadableItem__new_1 i64 -> i64
fn DownloadableItem__new_1 (p_id)
    returning i64
    let p_id = (jI p_id)
    (DownloadableItem__clinit)
    local this : i64 = (jnew (deref jcid_DownloadableItem) (deref jsize_DownloadableItem))
    (DownloadableItem__init_1 (deref this) p_id)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadableItem__init_b_1 i64 i64 -> i64
fn DownloadableItem__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__initFields this)
    (DownloadableItem__uset_id this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_basicItemId this (jm_get_1__hS (deref l_hashMap) (jgetf_ID (BasicItemData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_enabled this (jm_get_1__hS (deref l_hashMap) (jgetf_ENABLE (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_system this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_SYSTEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_platform this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_PLATFORM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_specialName this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_SPECIAL_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_version this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VERSION)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_changes this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_CHANGES)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_licenseFile this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_LICENSE_FILE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItem__uset_file this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_FILE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_SIZE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_value))))
        (DownloadableItem__uset_size this (Long__s_valueOf_1__hS (deref l_value)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (DownloadableItem__uset_size this (Long__new_1 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_validTime : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_validTime))))
        (DownloadableItem__uset_validTime this (Long__s_valueOf_1__hS (deref l_validTime)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_totalYears : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_YEARS))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalMonths : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_MONTHS))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalDays : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_DAYS))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalHours : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_HOURS))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalMinutes : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_MINUTES))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalSeconds : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_SECONDS))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_totalTime : i64 = (jm_getTotalTime_6__hSSSSSS (TimeUtil__s_getInstance_0) (deref l_totalYears) (deref l_totalMonths) (deref l_totalDays) (deref l_totalHours) (deref l_totalMinutes) (deref l_totalSeconds))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (DownloadableItem__uset_validTime this (Long__new_1 (deref l_totalTime)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (DownloadableItem__uset_retries this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_RETRIES)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableItem__new_b_1 i64 -> i64
fn DownloadableItem__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (DownloadableItem__clinit)
    local this : i64 = (jnew (deref jcid_DownloadableItem) (deref jsize_DownloadableItem))
    (DownloadableItem__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadableItem__m_toVector_0 i64 -> i64
fn DownloadableItem__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_values : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (DownloadableItem__u_getId_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (DownloadableItem__uget_basicItemId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (DownloadableItem__uget_enabled this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getSpecialName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getVersion_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getChanges_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getSystem_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getPlatform_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getLicenseFile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getFile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (jm_toString_0 (jm_getSize_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (jm_toString_0 (jm_getValidTime_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getRetries_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig DownloadableItem__m_toHashMap_0 i64 -> i64
fn DownloadableItem__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_ID) (jm_getId_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ID (BasicItemData__s_getInstance_0)) (DownloadableItem__uget_basicItemId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ENABLE (EntryData__s_getInstance_0)) (DownloadableItem__uget_enabled this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_SYSTEM) (jm_getSystem_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_PLATFORM) (jm_getPlatform_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_SPECIAL_NAME) (jm_getSpecialName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_VERSION) (jm_getVersion_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_CHANGES) (jm_getChanges_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_LICENSE_FILE) (jm_getLicenseFile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_FILE) (jm_getFile_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (DownloadItemData__sget_SIZE) (jm_toString_0 (jm_getSize_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (DownloadItemData__sget_VALID_TIME) (jm_toString_0 (jm_getValidTime_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_values) (DownloadItemData__sget_RETRIES) (jm_getRetries_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig DownloadableItem__m_getId_0 i64 -> i64
fn DownloadableItem__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_id this)
# jsig DownloadableItem__m_getSystem_0 i64 -> i64
fn DownloadableItem__m_getSystem_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_system this)
# jsig DownloadableItem__m_getPlatform_0 i64 -> i64
fn DownloadableItem__m_getPlatform_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_platform this)
# jsig DownloadableItem__m_getSpecialName_0 i64 -> i64
fn DownloadableItem__m_getSpecialName_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_specialName this)
# jsig DownloadableItem__m_getVersion_0 i64 -> i64
fn DownloadableItem__m_getVersion_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_version this)
# jsig DownloadableItem__m_getChanges_0 i64 -> i64
fn DownloadableItem__m_getChanges_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_changes this)
# jsig DownloadableItem__m_getLicenseFile_0 i64 -> i64
fn DownloadableItem__m_getLicenseFile_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_licenseFile this)
# jsig DownloadableItem__m_getFile_0 i64 -> i64
fn DownloadableItem__m_getFile_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_file this)
# jsig DownloadableItem__m_getSize_0 i64 -> i64
fn DownloadableItem__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_size this)
# jsig DownloadableItem__m_getValidTime_0 i64 -> i64
fn DownloadableItem__m_getValidTime_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_validTime this)
# jsig DownloadableItem__m_getRetries_0 i64 -> i64
fn DownloadableItem__m_getRetries_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableItem__uget_retries this)

