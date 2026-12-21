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
# jclass BasicOptionItemsRequestHelper extends ModifyTable
# jfield BasicOptionItemsRequestHelper logUtil basicItemData request id optionOneTitle defaultOptionItem defaultOptionValue optionItem optionValue timeEntered lastModified
global BasicOptionItemsRequestHelper__sinit = 0:i64
# jsig BasicOptionItemsRequestHelper__clinit -> i64
fn BasicOptionItemsRequestHelper__clinit ()
    returning i64
    if ((deref BasicOptionItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    BasicOptionItemsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig BasicOptionItemsRequestHelper__initFields i64 -> i64
fn BasicOptionItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BasicOptionItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicOptionItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn BasicOptionItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__initFields this)
    (BasicOptionItemsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicOptionItemsRequestHelper__new_2 i64 i64 -> i64
fn BasicOptionItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (BasicOptionItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_BasicOptionItemsRequestHelper) (deref jsize_BasicOptionItemsRequestHelper))
    (BasicOptionItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicOptionItemsRequestHelper__m_getFormData_0 i64 -> i64
fn BasicOptionItemsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (BasicOptionItemsRequestHelper__uset_optionItem this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_optionValue this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_id this (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (jgetf_ID (BasicOptionItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_optionOneTitle this (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_TITLE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_defaultOptionItem this (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_DEFAULT_OPTION_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_defaultOptionValue this (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_DEFAULT_OPTION_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_ONE_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_ONE_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_TWO_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_TWO_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_THREE_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_THREE_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_FOUR_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_FOUR_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_FIVE_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_FIVE_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_SIX_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_SIX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_SEVEN_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_SEVEN_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_EIGHT_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_EIGHT_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionItem this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_NINE_ITEM)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (BasicOptionItemsRequestHelper__uget_optionValue this) (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (BasicOptionItemData__sget_OPTION_ONE_NINE_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_timeEntered this (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicOptionItemsRequestHelper__uset_lastModified this (jm_getParameter_1__hS (BasicOptionItemsRequestHelper__uget_request this) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicOptionItemsRequestHelper__m_getHashMap_0 i64 -> i64
fn BasicOptionItemsRequestHelper__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ID (BasicOptionItemsRequestHelper__uget_basicItemData this)) (BasicOptionItemsRequestHelper__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_ONE_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_ONE_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_TWO_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_TWO_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_THREE_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_THREE_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_FOUR_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_FOUR_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_FIVE_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_FIVE_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_SIX_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_SIX_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_SEVEN_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 6:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_SEVEN_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 6:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_EIGHT_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_EIGHT_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_NINE_ITEM) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) 8:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_values) (BasicOptionItemData__sget_OPTION_ONE_NINE_VALUE) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) 8:i64))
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
# jsig BasicOptionItemsRequestHelper__m_insert_0 i64 -> i64
fn BasicOptionItemsRequestHelper__m_insert_0 (this)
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
        (jm_add_1__hS (deref l_values) (BasicOptionItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (BasicOptionItemsRequestHelper__uget_optionValue this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N75182 : bool = true
        loop ()
            if (not (deref jfirst_N75182))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75182 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_add_1__hU (deref l_values) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionValue this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hU (deref l_values) (jm_get_1__hI (BasicOptionItemsRequestHelper__uget_optionItem this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getBasicOptionItemsEntityInstance_0 (BasicOptionItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_str "Successfully inserted ") (BasicOptionItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicOptionItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to insert ") (BasicOptionItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicOptionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasicOptionItemsRequestHelper__uget_commonStrings this)) this (jr_str "inserts()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicOptionItemsRequestHelper__m_delete_0 i64 -> i64
fn BasicOptionItemsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_1__hS (jm_getBasicOptionItemsEntityInstance_0 (BasicOptionItemsEntityFactory__s_getInstance_0)) (BasicOptionItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully deleted")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicOptionItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicOptionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasicOptionItemsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicOptionItemsRequestHelper__m_update_0 i64 -> i64
fn BasicOptionItemsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Update Pricing Successful")
        local l_values : i64 = (jm_getHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getBasicOptionItemsEntityInstance_0 (BasicOptionItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicOptionItemsRequestHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (BasicOptionItemsRequestHelper__uget_id this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_success))) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_str "Failed to update: ") (BasicOptionItemsRequestHelper__uget_id this))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicOptionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasicOptionItemsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

