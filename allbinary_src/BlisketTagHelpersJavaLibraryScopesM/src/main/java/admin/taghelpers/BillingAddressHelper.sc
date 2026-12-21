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
# jclass BillingAddressHelper extends Table
# jfield BillingAddressHelper logUtil stringUtil weblisketSession request userName streetAddress portion
global BillingAddressHelper__sinit = 0:i64
# jsig BillingAddressHelper__clinit -> i64
fn BillingAddressHelper__clinit ()
    returning i64
    if ((deref BillingAddressHelper__sinit) != 0:i64)
        return 0:i64
    BillingAddressHelper__sinit = 1:i64
    (Table__clinit)
    return 0:i64
# jsig BillingAddressHelper__initFields i64 -> i64
fn BillingAddressHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BillingAddressHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressHelper__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__init_2 i64 i64 i64 -> i64
fn BillingAddressHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (Table__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressHelper__initFields this)
    (BillingAddressHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getAddressForm_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__new_2 i64 i64 -> i64
fn BillingAddressHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (BillingAddressHelper__clinit)
    local this : i64 = (jnew (deref jcid_BillingAddressHelper) (deref jsize_BillingAddressHelper))
    (BillingAddressHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BillingAddressHelper__m_getAddressForm_0 i64 -> i64
fn BillingAddressHelper__m_getAddressForm_0 (this)
    returning i64
    let this = (jI this)
    (BillingAddressHelper__uset_userName this (jm_getParameter_1__hS (BillingAddressHelper__uget_request this) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((BillingAddressHelper__uget_userName this) == 0:i64)))
        (BillingAddressHelper__uset_userName this (jm_getParameter_1__hS (BillingAddressHelper__uget_request this) (WeblisketSessionData__sget_REMOVABLEUSERNAME)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BillingAddressHelper__uset_streetAddress this (StreetAddress__new_1 (BillingAddressHelper__uget_request this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_drop_0 i64 -> i64
fn BillingAddressHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_drop_0 (BillingAddressesEntity__new_1 (jgetf_EMPTY_STRING (BillingAddressHelper__uget_stringUtil this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (BillingAddressHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop Admin table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jgetf_DROP (BillingAddressHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_create_0 i64 -> i64
fn BillingAddressHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_createTable_0 (BillingAddressesEntity__new_1 (jgetf_EMPTY_STRING (BillingAddressHelper__uget_stringUtil this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create user table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_restore_0 i64 -> i64
fn BillingAddressHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_billingAddressesEntity : i64 = (BillingAddressesEntity__new_1 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_restoreTable_2__hOO (AbSqlTableUtil__s_getInstance_0) (deref l_billingAddressesEntity) (BillingAddressHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_backup_0 i64 -> i64
fn BillingAddressHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Backup Successful")
        local l_result : i64 = (jm_backupTable_1__hO__xBillingAddressesEntity (AbSqlTableUtil__s_getInstance_0) (BillingAddressesEntity__new_1 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_insert_0 i64 -> i64
fn BillingAddressHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Added Billing Address")
        (jm_add_1__hO (jm_getInstance_1__hS (BillingAddressesEntityFactory__s_getInstance_0) (jm_getUserName_0 (BillingAddressHelper__uget_weblisketSession this))) (BillingAddressHelper__uget_streetAddress this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jr_str "add()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add Billing Address")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "add()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_update_0 i64 -> i64
fn BillingAddressHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Updated Billing Address")
        (jm_update_1__hO (jm_getInstance_1__hS (BillingAddressesEntityFactory__s_getInstance_0) (jm_getUserName_0 (BillingAddressHelper__uget_weblisketSession this))) (BillingAddressHelper__uget_streetAddress this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (jr_str "Successfull update of a user Billing Address table") this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed update of a User Billing Address Table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_setToShippingAddress_0 i64 -> i64
fn BillingAddressHelper__m_setToShippingAddress_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_shippingAddressesEntityFactory : i64 = (ShippingAddressesEntityFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_streetAddress : i64 = (jm_getDefault_0 (jm_getInstance_1__hS (deref l_shippingAddressesEntityFactory) (jm_getUserName_0 (BillingAddressHelper__uget_weblisketSession this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_streetAddress) != 0:i64)))
            (jm_add_1__hO__xStreetAddress (jm_getInstance_1__hS (deref l_shippingAddressesEntityFactory) (jm_getUserName_0 (BillingAddressHelper__uget_weblisketSession this))) (deref l_streetAddress))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            return (jr_str "No Shipping Address")
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to Set Billing address to Shipping Address")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "setToShippingAddress()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_delete_0 i64 -> i64
fn BillingAddressHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Removed Billing Address")
        (jm_remove_1__hO__xInteger (jm_getInstance_1__hS (BillingAddressesEntityFactory__s_getInstance_0) (jm_getUserName_0 (BillingAddressHelper__uget_weblisketSession this))) (Integer__new_1 (jm_getId_0 (BillingAddressHelper__uget_streetAddress this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to remove Billing Address")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressHelper__m_set_0 i64 -> i64
fn BillingAddressHelper__m_set_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Set Billing Address")
        (jm_setDefault_1__hS (jm_getInstance_1__hS (BillingAddressesEntityFactory__s_getInstance_0) (jm_getUserName_0 (BillingAddressHelper__uget_weblisketSession this))) (jm_getId_0 (BillingAddressHelper__uget_streetAddress this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BillingAddressHelper__uget_logUtil this) (deref l_success) this (jr_str "set()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set billing Address")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BillingAddressHelper__uget_logUtil this) (jgetf_EXCEPTION (BillingAddressHelper__uget_commonStrings this)) this (jr_str "set()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

