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
# jclass DownloadableItemView extends Object implements DomNodeInterface
# jfield DownloadableItemView logUtil commonStrings downloadableItem
global DownloadableItemView__sinit = 0:i64
# jsig DownloadableItemView__clinit -> i64
fn DownloadableItemView__clinit ()
    returning i64
    if ((deref DownloadableItemView__sinit) != 0:i64)
        return 0:i64
    DownloadableItemView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DownloadableItemView__initFields i64 -> i64
fn DownloadableItemView__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadableItemView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItemView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableItemView__init_1 i64 i64 -> i64
fn DownloadableItemView__init_1 (this p_downloadableItem)
    returning i64
    let this = (jI this)
    let p_downloadableItem = (jI p_downloadableItem)
    local l_downloadableItem : i64 = p_downloadableItem
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItemView__initFields this)
    (DownloadableItemView__uset_downloadableItem this (deref l_downloadableItem))
    return 0:i64
# jsig DownloadableItemView__new_1 i64 -> i64
fn DownloadableItemView__new_1 (p_downloadableItem)
    returning i64
    let p_downloadableItem = (jI p_downloadableItem)
    (DownloadableItemView__clinit)
    local this : i64 = (jnew (deref jcid_DownloadableItemView) (deref jsize_DownloadableItemView))
    (DownloadableItemView__init_1 (deref this) p_downloadableItem)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadableItemView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn DownloadableItemView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (DownloadableItemView__uget_logUtil this) (jgetf_START (DownloadableItemView__uget_commonStrings this)) this (jr_str "toXmlNode"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_hashMap : i64 = (jm_toHashMap_0 (DownloadableItemView__uget_downloadableItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalTime : i64 = (jm_longValue_0 (jm_getValidTime_0 (DownloadableItemView__uget_downloadableItem this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_year : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_YEAR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_month : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_MONTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_day : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_DAY_OF_MONTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hour : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_HOUR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_minute : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_MINUTE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_second : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_SECOND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTimeInMillis_1__hL (deref l_calendar) (jladd (jm_getTimeInMillis_0 (deref l_calendar)) (deref l_totalTime)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yearDelta : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_YEAR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_monthDelta : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_MONTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dayDelta : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_DAY_OF_MONTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hourDelta : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_HOUR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_minuteDelta : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_MINUTE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_secondDelta : i64 = (jm_get_1__hI (deref l_calendar) (Calendar__sget_SECOND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_YEARS) (Integer__s_valueOf_1__hI (ji ((deref l_yearDelta) - (deref l_year)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_MONTHS) (Integer__s_valueOf_1__hI (ji ((deref l_monthDelta) - (deref l_month)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_DAYS) (Integer__s_valueOf_1__hI (ji ((deref l_dayDelta) - (deref l_day)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_HOURS) (Integer__s_valueOf_1__hI (ji ((deref l_hourDelta) - (deref l_hour)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_MINUTES) (Integer__s_valueOf_1__hI (ji ((deref l_minuteDelta) - (deref l_minute)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashMap) (DownloadItemData__sget_VALID_TIME_SECONDS) (Integer__s_valueOf_1__hI (ji ((deref l_secondDelta) - (deref l_second)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (DownloadItemData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_nameArray))
    local l_index : i64 = 0:i64
    local jfirst_N73221 : bool = true
    loop ()
        if (not (deref jfirst_N73221))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73221 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_name : i64 = (jr_aget (deref l_nameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_getNonNull_1__hS (deref l_stringUtil) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig DownloadableItemView__m_toXmlDoc_0 i64 -> i64
fn DownloadableItemView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownloadableItemView__m_view_0 i64 -> i64
fn DownloadableItemView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

