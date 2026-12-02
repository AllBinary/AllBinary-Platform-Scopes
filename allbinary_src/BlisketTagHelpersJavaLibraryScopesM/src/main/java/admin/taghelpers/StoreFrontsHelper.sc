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
# jclass StoreFrontsHelper extends BasicTable
# jfield StoreFrontsHelper logUtil portion commonPhoneStrings
global StoreFrontsHelper__sinit = 0:i64
global StoreFrontsHelper__sv_CLASS = 0:i64
# jsig StoreFrontsHelper__sget_CLASS -> i64
fn StoreFrontsHelper__sget_CLASS ()
    returning i64
    (StoreFrontsHelper__clinit)
    return (deref StoreFrontsHelper__sv_CLASS)
# jsig StoreFrontsHelper__sset_CLASS i64 -> i64
fn StoreFrontsHelper__sset_CLASS (v)
    returning i64
    let v = (jI v)
    (StoreFrontsHelper__clinit)
    StoreFrontsHelper__sv_CLASS = v
    return v
global StoreFrontsHelper__sv_TEXT = 0:i64
# jsig StoreFrontsHelper__sget_TEXT -> i64
fn StoreFrontsHelper__sget_TEXT ()
    returning i64
    (StoreFrontsHelper__clinit)
    return (deref StoreFrontsHelper__sv_TEXT)
# jsig StoreFrontsHelper__sset_TEXT i64 -> i64
fn StoreFrontsHelper__sset_TEXT (v)
    returning i64
    let v = (jI v)
    (StoreFrontsHelper__clinit)
    StoreFrontsHelper__sv_TEXT = v
    return v
# jsig StoreFrontsHelper__clinit -> i64
fn StoreFrontsHelper__clinit ()
    returning i64
    if ((deref StoreFrontsHelper__sinit) != 0:i64)
        return 0:i64
    StoreFrontsHelper__sinit = 1:i64
    (BasicTable__clinit)
    StoreFrontsHelper__sv_CLASS = (jr_str "class")
    StoreFrontsHelper__sv_TEXT = (jr_str "text")
    return 0:i64
# jsig StoreFrontsHelper__initFields i64 -> i64
fn StoreFrontsHelper__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontsHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsHelper__uset_commonPhoneStrings this (CommonPhoneStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsHelper__init_2 i64 i64 i64 -> i64
fn StoreFrontsHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (BasicTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsHelper__initFields this)
    (StoreFrontsHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsHelper__new_2 i64 i64 -> i64
fn StoreFrontsHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (StoreFrontsHelper__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontsHelper) (deref jsize_StoreFrontsHelper))
    (StoreFrontsHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontsHelper__m_drop_0 i64 -> i64
fn StoreFrontsHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_dropTable_0 (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (StoreFrontsHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontsHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsHelper__uget_commonStrings this)) this (jgetf_DROP (StoreFrontsHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsHelper__m_create_0 i64 -> i64
fn StoreFrontsHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_createTable_0 (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create new storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontsHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsHelper__m_restore_0 i64 -> i64
fn StoreFrontsHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_restoreTable_2__hUO (AbSqlTableUtil__s_getInstance_0) (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)) (StoreFrontsHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontsHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsHelper__m_backup_0 i64 -> i64
fn StoreFrontsHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_backupTable_1__hU (AbSqlTableUtil__s_getInstance_0) (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontsHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsHelper__m_generateSelect_0 i64 -> i64
fn StoreFrontsHelper__m_generateSelect_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jgetf_SPACE (CommonSeps__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeNamesVector : i64 = (jm_getStoreFrontNames_0 (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeSelect : i64 = (HtmlSelect__new_4 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_ONE (StoreFrontsHelper__uget_commonPhoneStrings this)) (jgetf_SELECTSTORENAME (StoreFrontData__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAttribute_2__hSS (deref l_storeSelect) (StoreFrontsHelper__sget_CLASS) (StoreFrontsHelper__sget_TEXT))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_storeNamesVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N73050 : bool = true
        loop ()
            if (not (deref jfirst_N73050))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73050 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_storeName : i64 = (jm_get_1__hI (deref l_storeNamesVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addOption_1__hS (deref l_storeSelect) (deref l_storeName))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        l_success = (jr_concat (deref l_success) (jr_strOf (deref l_storeSelect)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsHelper__uget_logUtil this) (deref l_success) this (jr_str "generateSelect()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to generate storefronts select")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontsHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsHelper__uget_commonStrings this)) this (jr_str "generateSelect()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

