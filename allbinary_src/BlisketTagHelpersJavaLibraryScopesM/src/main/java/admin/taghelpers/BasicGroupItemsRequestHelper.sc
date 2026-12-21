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
# jpackage admin.taghelpers
# jclass BasicGroupItemsRequestHelper extends ModifyTable
# jfield BasicGroupItemsRequestHelper logUtil basicItemData request id itemOne itemTwo itemThree itemFour itemFive itemSix itemSeven itemEight itemNine itemTen timeEntered lastModified
global BasicGroupItemsRequestHelper__sinit = 0:i64
# jsig BasicGroupItemsRequestHelper__clinit -> i64
fn BasicGroupItemsRequestHelper__clinit ()
    returning i64
    if ((deref BasicGroupItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    BasicGroupItemsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig BasicGroupItemsRequestHelper__initFields i64 -> i64
fn BasicGroupItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGroupItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn BasicGroupItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__initFields this)
    (BasicGroupItemsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsRequestHelper__new_2 i64 i64 -> i64
fn BasicGroupItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (BasicGroupItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_BasicGroupItemsRequestHelper) (deref jsize_BasicGroupItemsRequestHelper))
    (BasicGroupItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGroupItemsRequestHelper__m_getFormData_0 i64 -> i64
fn BasicGroupItemsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (BasicGroupItemsRequestHelper__uset_id this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (jgetf_ID (BasicGroupItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemOne this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_ONE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemTwo this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_TWO)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemThree this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_THREE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemFour this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_FOUR)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemFive this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_FIVE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemSix this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_SIX)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemSeven this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_SEVEN)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemEight this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_EIGHT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemNine this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_NINE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_itemTen this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (BasicGroupItemData__sget_ITEM_TEN)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_timeEntered this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsRequestHelper__uset_lastModified this (jm_getParameter_1__hS (BasicGroupItemsRequestHelper__uget_request this) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsRequestHelper__m_getHashMap_0 i64 -> i64
fn BasicGroupItemsRequestHelper__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ID (BasicGroupItemsRequestHelper__uget_basicItemData this)) (BasicGroupItemsRequestHelper__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_ONE) (BasicGroupItemsRequestHelper__uget_itemOne this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_TWO) (BasicGroupItemsRequestHelper__uget_itemTwo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_THREE) (BasicGroupItemsRequestHelper__uget_itemThree this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_FOUR) (BasicGroupItemsRequestHelper__uget_itemFour this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_FIVE) (BasicGroupItemsRequestHelper__uget_itemFive this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_SIX) (BasicGroupItemsRequestHelper__uget_itemSix this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_SEVEN) (BasicGroupItemsRequestHelper__uget_itemSeven this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_EIGHT) (BasicGroupItemsRequestHelper__uget_itemEight this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_NINE) (BasicGroupItemsRequestHelper__uget_itemNine this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (BasicGroupItemData__sget_ITEM_TEN) (BasicGroupItemsRequestHelper__uget_itemTen this))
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
# jsig BasicGroupItemsRequestHelper__m_insert_0 i64 -> i64
fn BasicGroupItemsRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemOne this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemTwo this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemThree this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemFour this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemFive this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemSix this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemSeven this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemEight this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemNine this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (BasicGroupItemsRequestHelper__uget_itemTen this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getBasicGroupItemsEntityInstance_0 (BasicGroupItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_str "Successfully inserted ") (BasicGroupItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicGroupItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to insert ") (BasicGroupItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicGroupItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasicGroupItemsRequestHelper__uget_commonStrings this)) this (jr_str "inserts()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsRequestHelper__m_delete_0 i64 -> i64
fn BasicGroupItemsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_1__hS (jm_getBasicGroupItemsEntityInstance_0 (BasicGroupItemsEntityFactory__s_getInstance_0)) (BasicGroupItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully deleted")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicGroupItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicGroupItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasicGroupItemsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsRequestHelper__m_update_0 i64 -> i64
fn BasicGroupItemsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Update Pricing Successful")
        local l_values : i64 = (jm_getHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getBasicGroupItemsEntityInstance_0 (BasicGroupItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicGroupItemsRequestHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (BasicGroupItemsRequestHelper__uget_id this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_success))) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_str "Failed to update: ") (BasicGroupItemsRequestHelper__uget_id this))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicGroupItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasicGroupItemsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

