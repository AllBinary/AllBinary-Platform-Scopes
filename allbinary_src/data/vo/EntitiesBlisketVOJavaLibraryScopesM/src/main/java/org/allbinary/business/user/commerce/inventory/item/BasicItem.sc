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
# jpackage org.allbinary.business.user.commerce.inventory.item
# jclass BasicItem extends Object implements ItemInterface
# jfield BasicItem logUtil commonStrings basicItemData itemId number inBaskets weight enabled newOrUsed summary distributor idUsedByDistributor producedBy productionDate startProductionDate description keywords category type smallImage mediumImage largeImage price comment customs downloads groups options permissions specials downloadable timeEntered lastModified
global BasicItem__sinit = 0:i64
# jsig BasicItem__clinit -> i64
fn BasicItem__clinit ()
    returning i64
    if ((deref BasicItem__sinit) != 0:i64)
        return 0:i64
    BasicItem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicItem__initFields i64 -> i64
fn BasicItem__initFields (this)
    returning i64
    let this = (jI this)
    (BasicItem__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItem__init_1 i64 i64 -> i64
fn BasicItem__init_1 (this p_itemHashMap)
    returning i64
    let this = (jI this)
    let p_itemHashMap = (jI p_itemHashMap)
    local l_itemHashMap : i64 = p_itemHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicItem__uget_logUtil this) (jgetf_START (BasicItem__uget_commonStrings this)) this (jr_str "Constructor(HashMap)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasicItem__uset_itemId this (jm_get_1__hS (deref l_itemHashMap) (jgetf_ID (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_number this (jm_get_1__hS (deref l_itemHashMap) (jgetf_NUMBER (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_inBaskets this (jm_get_1__hS (deref l_itemHashMap) (jgetf_INBASKETS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_weight this (jm_get_1__hS (deref l_itemHashMap) (jgetf_WEIGHT (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_enabled this (jm_get_1__hS (deref l_itemHashMap) (jgetf_ENABLE (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_newOrUsed this (jm_get_1__hS (deref l_itemHashMap) (jgetf_NEWORUSED (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_summary this (jm_get_1__hS (deref l_itemHashMap) (jgetf_SUMMARY (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_distributor this (jm_get_1__hS (deref l_itemHashMap) (jgetf_DISTRIBUTOR (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_idUsedByDistributor this (jm_get_1__hS (deref l_itemHashMap) (jgetf_IDUSEDBYDISTRIBUTOR (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_producedBy this (jm_get_1__hS (deref l_itemHashMap) (jgetf_PRODUCEDBY (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_productionDate this (jm_get_1__hS (deref l_itemHashMap) (jgetf_PRODUCTIONDATE (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_startProductionDate this (jm_get_1__hS (deref l_itemHashMap) (jgetf_STARTPRODUCTIONDATE (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_description this (jm_get_1__hS (deref l_itemHashMap) (jgetf_DESCRIPTION (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_keywords this (jm_get_1__hS (deref l_itemHashMap) (jgetf_KEYWORDS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_category this (jm_get_1__hU (deref l_itemHashMap) (jgetf_CATEGORY (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_type this (jm_get_1__hS (deref l_itemHashMap) (jgetf_TYPE (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_smallImage this (jm_get_1__hS (deref l_itemHashMap) (jgetf_SMALLIMAGE (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_mediumImage this (jm_get_1__hS (deref l_itemHashMap) (jgetf_MEDIUMIMAGE (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_largeImage this (jm_get_1__hS (deref l_itemHashMap) (jgetf_LARGEIMAGE (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_timeEntered this (jm_get_1__hS (deref l_itemHashMap) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_lastModified this (jm_get_1__hS (deref l_itemHashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_price this (Money__new_1 (jm_get_1__hS (deref l_itemHashMap) (jgetf_PRICE (BasicItem__uget_basicItemData this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_comment this (jm_get_1__hS (deref l_itemHashMap) (jgetf_COMMENT (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_customs this (jm_get_1__hS (deref l_itemHashMap) (jgetf_CUSTOMS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDownloads_1__hO__xString this (jm_get_1__hS (deref l_itemHashMap) (jgetf_DOWNLOADS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_groups this (jm_get_1__hS (deref l_itemHashMap) (jgetf_GROUPS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_options this (jm_get_1__hS (deref l_itemHashMap) (jgetf_OPTIONS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_permissions this (jm_get_1__hS (deref l_itemHashMap) (jgetf_PERMISSIONS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_specials this (jm_get_1__hS (deref l_itemHashMap) (jgetf_SPECIALS (BasicItem__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItem__new_1 i64 -> i64
fn BasicItem__new_1 (p_itemHashMap)
    returning i64
    let p_itemHashMap = (jI p_itemHashMap)
    (BasicItem__clinit)
    local this : i64 = (jnew (deref jcid_BasicItem) (deref jsize_BasicItem))
    (BasicItem__init_1 (deref this) p_itemHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicItem__init_0 i64 -> i64
fn BasicItem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicItem__uget_logUtil this) (jgetf_START (BasicItem__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (BasicItem__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_EMPTY : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_itemId this (jm_getNext_0 (ProductIdGenerator__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_number this (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_inBaskets this (deref l_EMPTY))
    (BasicItem__uset_weight this (deref l_EMPTY))
    (BasicItem__uset_enabled this (deref l_EMPTY))
    (BasicItem__uset_newOrUsed this (deref l_EMPTY))
    (BasicItem__uset_summary this (deref l_EMPTY))
    (BasicItem__uset_distributor this (deref l_EMPTY))
    (BasicItem__uset_idUsedByDistributor this (deref l_EMPTY))
    (BasicItem__uset_producedBy this (deref l_EMPTY))
    (BasicItem__uset_productionDate this (deref l_EMPTY))
    (BasicItem__uset_startProductionDate this (deref l_EMPTY))
    (BasicItem__uset_description this (deref l_EMPTY))
    (BasicItem__uset_keywords this (deref l_EMPTY))
    (BasicItem__uset_category this (deref l_EMPTY))
    (BasicItem__uset_type this (deref l_EMPTY))
    (BasicItem__uset_smallImage this (deref l_EMPTY))
    (BasicItem__uset_mediumImage this (deref l_EMPTY))
    (BasicItem__uset_largeImage this (deref l_EMPTY))
    (BasicItem__uset_timeEntered this (deref l_EMPTY))
    (BasicItem__uset_lastModified this (deref l_EMPTY))
    (BasicItem__uset_price this (Money__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_comment this (deref l_EMPTY))
    (BasicItem__uset_customs this (deref l_EMPTY))
    (jm_setDownloads_1__hS this (deref l_EMPTY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItem__uset_groups this (deref l_EMPTY))
    (BasicItem__uset_options this (deref l_EMPTY))
    (BasicItem__uset_permissions this (deref l_EMPTY))
    (BasicItem__uset_specials this (deref l_EMPTY))
    return 0:i64
# jsig BasicItem__new_0 -> i64
fn BasicItem__new_0 ()
    returning i64
    (BasicItem__clinit)
    local this : i64 = (jnew (deref jcid_BasicItem) (deref jsize_BasicItem))
    (BasicItem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicItem__m_setId_1__pS i64 i64 -> i64
fn BasicItem__m_setId_1__pS (this p_itemId)
    returning i64
    let this = (jI this)
    let p_itemId = (jI p_itemId)
    local l_itemId : i64 = p_itemId
    (BasicItem__uset_itemId this (deref l_itemId))
    return 0:i64
# jsig BasicItem__m_setNumber_1__pS i64 i64 -> i64
fn BasicItem__m_setNumber_1__pS (this p_number)
    returning i64
    let this = (jI this)
    let p_number = (jI p_number)
    local l_number : i64 = p_number
    (BasicItem__uset_number this (deref l_number))
    return 0:i64
# jsig BasicItem__m_setInBaskets_1__pS i64 i64 -> i64
fn BasicItem__m_setInBaskets_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_inBaskets this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setWeight_1__pS i64 i64 -> i64
fn BasicItem__m_setWeight_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_weight this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setNewOrUsed_1__pS i64 i64 -> i64
fn BasicItem__m_setNewOrUsed_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_newOrUsed this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setSummary_1__pS i64 i64 -> i64
fn BasicItem__m_setSummary_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_summary this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setDistributor_1__pS i64 i64 -> i64
fn BasicItem__m_setDistributor_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_distributor this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setIdUsedByDistributor_1__pS i64 i64 -> i64
fn BasicItem__m_setIdUsedByDistributor_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_idUsedByDistributor this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setProducedBy_1__pS i64 i64 -> i64
fn BasicItem__m_setProducedBy_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_producedBy this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setProductionDate_1__pS i64 i64 -> i64
fn BasicItem__m_setProductionDate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_productionDate this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setStartProductionDate_1__pS i64 i64 -> i64
fn BasicItem__m_setStartProductionDate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_startProductionDate this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setDescription_1__pS i64 i64 -> i64
fn BasicItem__m_setDescription_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_description this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setKeywords_1__pS i64 i64 -> i64
fn BasicItem__m_setKeywords_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_keywords this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setCategory_1__pS i64 i64 -> i64
fn BasicItem__m_setCategory_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_category this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setType_1__pS i64 i64 -> i64
fn BasicItem__m_setType_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_type this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setSmallImage_1__pS i64 i64 -> i64
fn BasicItem__m_setSmallImage_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_smallImage this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setMediumImage_1__pS i64 i64 -> i64
fn BasicItem__m_setMediumImage_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_mediumImage this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setLargeImage_1__pS i64 i64 -> i64
fn BasicItem__m_setLargeImage_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_largeImage this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setTimeEntered_1__pS i64 i64 -> i64
fn BasicItem__m_setTimeEntered_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_timeEntered this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setLastModified_1__pS i64 i64 -> i64
fn BasicItem__m_setLastModified_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_lastModified this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setPrice_1__pO__xMoney i64 i64 -> i64
fn BasicItem__m_setPrice_1__pO__xMoney (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_price this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setComment_1__pS i64 i64 -> i64
fn BasicItem__m_setComment_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_comment this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setCustoms_1__pS i64 i64 -> i64
fn BasicItem__m_setCustoms_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_customs this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setDownloads_1__pS i64 i64 -> i64
fn BasicItem__m_setDownloads_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_downloads this (deref l_value))
    if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (BasicItem__uget_downloads this))))
        local l_downloadInteger : i64 = (Integer__s_valueOfString_1 (BasicItem__uget_downloads this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_intValue_0 (deref l_downloadInteger)) != 0:i64)))
            (jm_setDownloadable_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig BasicItem__m_setGroups_1__pS i64 i64 -> i64
fn BasicItem__m_setGroups_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_groups this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setOptions_1__pS i64 i64 -> i64
fn BasicItem__m_setOptions_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_options this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setPermissions_1__pS i64 i64 -> i64
fn BasicItem__m_setPermissions_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_permissions this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setSpecials_1__pS i64 i64 -> i64
fn BasicItem__m_setSpecials_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_specials this (deref l_value))
    return 0:i64
# jsig BasicItem__m_setEnabled_1__pS i64 i64 -> i64
fn BasicItem__m_setEnabled_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (BasicItem__uset_enabled this (deref l_value))
    return 0:i64
# jsig BasicItem__m_getId_0 i64 -> i64
fn BasicItem__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_itemId this)
# jsig BasicItem__m_getNumber_0 i64 -> i64
fn BasicItem__m_getNumber_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_number this)
# jsig BasicItem__m_getInBaskets_0 i64 -> i64
fn BasicItem__m_getInBaskets_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_inBaskets this)
# jsig BasicItem__m_getWeight_0 i64 -> i64
fn BasicItem__m_getWeight_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_weight this)
# jsig BasicItem__m_getNewOrUsed_0 i64 -> i64
fn BasicItem__m_getNewOrUsed_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_newOrUsed this)
# jsig BasicItem__m_getSummary_0 i64 -> i64
fn BasicItem__m_getSummary_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_summary this)
# jsig BasicItem__m_getDistributor_0 i64 -> i64
fn BasicItem__m_getDistributor_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_distributor this)
# jsig BasicItem__m_getIdUsedByDistributor_0 i64 -> i64
fn BasicItem__m_getIdUsedByDistributor_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_idUsedByDistributor this)
# jsig BasicItem__m_getProducedBy_0 i64 -> i64
fn BasicItem__m_getProducedBy_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_producedBy this)
# jsig BasicItem__m_getProductionDate_0 i64 -> i64
fn BasicItem__m_getProductionDate_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_productionDate this)
# jsig BasicItem__m_getStartProductionDate_0 i64 -> i64
fn BasicItem__m_getStartProductionDate_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_startProductionDate this)
# jsig BasicItem__m_getDescription_0 i64 -> i64
fn BasicItem__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_description this)
# jsig BasicItem__m_getKeywords_0 i64 -> i64
fn BasicItem__m_getKeywords_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_keywords this)
# jsig BasicItem__m_getCategory_0 i64 -> i64
fn BasicItem__m_getCategory_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_category this)
# jsig BasicItem__m_getType_0 i64 -> i64
fn BasicItem__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_type this)
# jsig BasicItem__m_getSmallImage_0 i64 -> i64
fn BasicItem__m_getSmallImage_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_smallImage this)
# jsig BasicItem__m_getMediumImage_0 i64 -> i64
fn BasicItem__m_getMediumImage_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_mediumImage this)
# jsig BasicItem__m_getLargeImage_0 i64 -> i64
fn BasicItem__m_getLargeImage_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_largeImage this)
# jsig BasicItem__m_getTimeEntered_0 i64 -> i64
fn BasicItem__m_getTimeEntered_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_timeEntered this)
# jsig BasicItem__m_getLastModified_0 i64 -> i64
fn BasicItem__m_getLastModified_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_lastModified this)
# jsig BasicItem__m_getPrice_0 i64 -> i64
fn BasicItem__m_getPrice_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_price this)
# jsig BasicItem__m_getComment_0 i64 -> i64
fn BasicItem__m_getComment_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_comment this)
# jsig BasicItem__m_getCustoms_0 i64 -> i64
fn BasicItem__m_getCustoms_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_customs this)
# jsig BasicItem__m_getDownloads_0 i64 -> i64
fn BasicItem__m_getDownloads_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_downloads this)
# jsig BasicItem__m_getGroups_0 i64 -> i64
fn BasicItem__m_getGroups_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_groups this)
# jsig BasicItem__m_getOptions_0 i64 -> i64
fn BasicItem__m_getOptions_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_options this)
# jsig BasicItem__m_getPermissions_0 i64 -> i64
fn BasicItem__m_getPermissions_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_permissions this)
# jsig BasicItem__m_getSpecials_0 i64 -> i64
fn BasicItem__m_getSpecials_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_specials this)
# jsig BasicItem__m_setDownloadable_1__pZ i64 i64 -> i64
fn BasicItem__m_setDownloadable_1__pZ (this p_downloadable)
    returning i64
    let this = (jI this)
    let p_downloadable = (jI p_downloadable)
    local l_downloadable : i64 = p_downloadable
    (BasicItem__uset_downloadable this (deref l_downloadable))
    return 0:i64
# jsig BasicItem__m_isDownloadable_0 i64 -> i64
fn BasicItem__m_isDownloadable_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_downloadable this)
# jsig BasicItem__m_getEnabled_0 i64 -> i64
fn BasicItem__m_getEnabled_0 (this)
    returning i64
    let this = (jI this)
    return (BasicItem__uget_enabled this)
# jsig BasicItem__m_getTotal_0 i64 -> i64
fn BasicItem__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    local l_itemTotal : i64 = (Money__new_1 (BasicItem__uget_price this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_multiply_1__hI (deref l_itemTotal) (jm_intValue_0 (Integer__new_1 (BasicItem__uget_number this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_itemTotal)
# jsig BasicItem__m_toHashMap_0 i64 -> i64
fn BasicItem__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicItem__uget_logUtil this) (jgetf_START (BasicItem__uget_commonStrings this)) this (jr_str "toHashMap"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_ID (BasicItem__uget_basicItemData this)) (BasicItem__uget_itemId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NUMBER (BasicItem__uget_basicItemData this)) (BasicItem__uget_number this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_INBASKETS (BasicItem__uget_basicItemData this)) (BasicItem__uget_inBaskets this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_WEIGHT (BasicItem__uget_basicItemData this)) (BasicItem__uget_weight this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_ENABLE (EntryData__s_getInstance_0)) (BasicItem__uget_enabled this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NEWORUSED (BasicItem__uget_basicItemData this)) (BasicItem__uget_newOrUsed this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SUMMARY (BasicItem__uget_basicItemData this)) (BasicItem__uget_summary this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_DISTRIBUTOR (BasicItem__uget_basicItemData this)) (BasicItem__uget_distributor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_IDUSEDBYDISTRIBUTOR (BasicItem__uget_basicItemData this)) (BasicItem__uget_idUsedByDistributor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PRODUCEDBY (BasicItem__uget_basicItemData this)) (BasicItem__uget_producedBy this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PRODUCTIONDATE (BasicItem__uget_basicItemData this)) (BasicItem__uget_productionDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_STARTPRODUCTIONDATE (BasicItem__uget_basicItemData this)) (BasicItem__uget_startProductionDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_DESCRIPTION (BasicItem__uget_basicItemData this)) (BasicItem__uget_description this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_KEYWORDS (BasicItem__uget_basicItemData this)) (BasicItem__uget_keywords this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUS (deref l_hashMap) (jgetf_CATEGORY (BasicItem__uget_basicItemData this)) (BasicItem__uget_category this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_TYPE (BasicItem__uget_basicItemData this)) (BasicItem__uget_type this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SMALLIMAGE (BasicItem__uget_basicItemData this)) (BasicItem__uget_smallImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_MEDIUMIMAGE (BasicItem__uget_basicItemData this)) (BasicItem__uget_mediumImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_LARGEIMAGE (BasicItem__uget_basicItemData this)) (BasicItem__uget_largeImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PRICE (BasicItem__uget_basicItemData this)) (jm_toString_0 (BasicItem__uget_price this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_COMMENT (BasicItem__uget_basicItemData this)) (BasicItem__uget_comment this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_CUSTOMS (BasicItem__uget_basicItemData this)) (BasicItem__uget_customs this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_DOWNLOADS (BasicItem__uget_basicItemData this)) (jm_getDownloads_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_GROUPS (BasicItem__uget_basicItemData this)) (BasicItem__uget_groups this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_OPTIONS (BasicItem__uget_basicItemData this)) (BasicItem__uget_options this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_PERMISSIONS (BasicItem__uget_basicItemData this)) (BasicItem__uget_permissions this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SPECIALS (BasicItem__uget_basicItemData this)) (BasicItem__uget_specials this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig BasicItem__m_toVector_0 i64 -> i64
fn BasicItem__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRODUCTSEARCHLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicItem__uget_logUtil this) (jgetf_START (BasicItem__uget_commonStrings this)) this (jr_str "toVector"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_values : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_itemId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_number this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_inBaskets this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_weight this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_enabled this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_newOrUsed this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_summary this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_distributor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_idUsedByDistributor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_producedBy this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_productionDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_startProductionDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_description this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_keywords this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_category this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_type this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getSmallImage_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getMediumImage_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getLargeImage_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (jm_toString_0 (BasicItem__uget_price this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_comment this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_customs this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_values) (jm_getDownloads_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_groups this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_options this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_permissions this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_values) (BasicItem__uget_specials this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig BasicItem__m_getKey_0 i64 -> i64
fn BasicItem__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getId_0 this)

