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
# jclass PaymentGatewayHelper extends BasicTable
# jfield PaymentGatewayHelper logUtil weblisketSession httpServletRequest portion
global PaymentGatewayHelper__sinit = 0:i64
# jsig PaymentGatewayHelper__clinit -> i64
fn PaymentGatewayHelper__clinit ()
    returning i64
    if ((deref PaymentGatewayHelper__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayHelper__sinit = 1:i64
    (BasicTable__clinit)
    return 0:i64
# jsig PaymentGatewayHelper__initFields i64 -> i64
fn PaymentGatewayHelper__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentGatewayHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__init_2 i64 i64 i64 -> i64
fn PaymentGatewayHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (BasicTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayHelper__initFields this)
    loop ()
        (PaymentGatewayHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
        if ((deref jexc) != 0:i64)
            break;
        (PaymentGatewayHelper__uset_httpServletRequest this (jm_getRequest_0 (deref l_pageContext)))
        if ((deref jexc) != 0:i64)
            break;
        (PaymentGatewayHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENTERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (PaymentGatewayHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__new_2 i64 i64 -> i64
fn PaymentGatewayHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (PaymentGatewayHelper__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayHelper) (deref jsize_PaymentGatewayHelper))
    (PaymentGatewayHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayHelper__m_insert_0 i64 -> i64
fn PaymentGatewayHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentGatewayInterface : i64 = (jm_getInstance_1__hO (PaymentGatewayInterfaceFactory__new_0) (PaymentGatewayHelper__uget_httpServletRequest this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStoreName_1__hS (deref l_paymentGatewayInterface) (jm_getStoreName_0 (PaymentGatewayHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xPaymentGatewayInterface (PaymentGatewayEntityFactory__s_getInstance_0) (deref l_paymentGatewayInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully Added New Payment Gateway")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_concat (deref l_success) (jr_str "<br/>"))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jr_str "add()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_concat (jr_concat (deref l_error) (jr_str "<br>")) (jr_str "Exception: ")) (jr_strOf (deref l_e))) (jr_str "<br>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__m_update_0 i64 -> i64
fn PaymentGatewayHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentGatewayInterface : i64 = (jm_getInstance_1__hO (PaymentGatewayInterfaceFactory__new_0) (PaymentGatewayHelper__uget_httpServletRequest this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStoreName_1__hS (deref l_paymentGatewayInterface) (jm_getStoreName_0 (PaymentGatewayHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Gateway Name: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_paymentGatewayInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " HashMap="))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_toHashMap_1__hZ (deref l_paymentGatewayInterface) 1:i64)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_update_1__hO__xPaymentGatewayInterface (PaymentGatewayEntityFactory__s_getInstance_0) (deref l_paymentGatewayInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully Updated Payment Gateway information")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_concat (deref l_success) (jr_str "<br/>"))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update payment gateway information")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_concat (jr_concat (deref l_error) (jr_str "<br/>")) (jr_str "Exception: ")) (jr_strOf (deref l_e))) (jr_str "<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__m_delete_0 i64 -> i64
fn PaymentGatewayHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentGatewayInterface : i64 = (jm_getInstance_1__hO (PaymentGatewayInterfaceFactory__new_0) (PaymentGatewayHelper__uget_httpServletRequest this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStoreName_1__hS (deref l_paymentGatewayInterface) (jm_getStoreName_0 (PaymentGatewayHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeName : i64 = (jm_getStoreName_0 (deref l_paymentGatewayInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_gatewayName : i64 = (jm_getName_0 (deref l_paymentGatewayInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_2__hSU (PaymentGatewayEntityFactory__s_getInstance_0) (deref l_storeName) (jm_get_1__hS (BasicPaymentTypeUtil__s_getInstance_0) (deref l_gatewayName)))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Successfully Removed payment gateway where store name="))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " and gateway name="))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_gatewayName))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_concat (deref l_success) (jr_str "<br/>"))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to remove payment gateway from table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jr_str "remove()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_concat (jr_concat (deref l_error) (jr_str "<br/>")) (jr_str "Exception: ")) (jr_strOf (deref l_e))) (jr_str "<br>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__m_drop_0 i64 -> i64
fn PaymentGatewayHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_dropTable_0 (PaymentGatewayEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (PaymentGatewayHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop payment transaction result table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jgetf_DROP (PaymentGatewayHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__m_create_0 i64 -> i64
fn PaymentGatewayHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_createTable_0 (PaymentGatewayEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create payment transaction result table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__m_restore_0 i64 -> i64
fn PaymentGatewayHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_restoreTable_2__hUO (AbSqlTableUtil__s_getInstance_0) (PaymentGatewayEntityFactory__s_getInstance_0) (PaymentGatewayHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayHelper__m_backup_0 i64 -> i64
fn PaymentGatewayHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_backupTable_1__hU (AbSqlTableUtil__s_getInstance_0) (PaymentGatewayEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

