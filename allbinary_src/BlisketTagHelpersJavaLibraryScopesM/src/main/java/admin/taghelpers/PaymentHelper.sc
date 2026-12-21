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
# jclass PaymentHelper extends Table
# jfield PaymentHelper logUtil weblisketSession request value portion
global PaymentHelper__sinit = 0:i64
# jsig PaymentHelper__clinit -> i64
fn PaymentHelper__clinit ()
    returning i64
    if ((deref PaymentHelper__sinit) != 0:i64)
        return 0:i64
    PaymentHelper__sinit = 1:i64
    (Table__clinit)
    return 0:i64
# jsig PaymentHelper__initFields i64 -> i64
fn PaymentHelper__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__init_2 i64 i64 i64 -> i64
fn PaymentHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (Table__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentHelper__initFields this)
    (PaymentHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__new_2 i64 i64 -> i64
fn PaymentHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (PaymentHelper__clinit)
    local this : i64 = (jnew (deref jcid_PaymentHelper) (deref jsize_PaymentHelper))
    (PaymentHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentHelper__m_getFormData_0 i64 -> i64
fn PaymentHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (PaymentHelper__uset_value this (jm_getParameter_1__hS (PaymentHelper__uget_request this) (jr_str "VALUE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_insert_0 i64 -> i64
fn PaymentHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Added Payment")
        local l_paymentEntity : i64 = (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentInterface : i64 = (PaymentFactory__s_getInstance_1__hO (PaymentHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_2__hSO__xString_PaymentInterface (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)) (deref l_paymentInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDefault_2__hSO__xString_Integer (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)) (Integer__new_1 (jm_getLastId_1__hS (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jr_str "addPayment()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add Payment")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jr_str "addPayment()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_select_0 i64 -> i64
fn PaymentHelper__m_select_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Selected Payment")
        local l_paymentEntity : i64 = (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDefault_2__hSO__xString_Integer (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)) (Integer__new_1 (PaymentHelper__uget_value this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jr_str "selectPayment()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to select Payment")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jr_str "selectPayment()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_delete_0 i64 -> i64
fn PaymentHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Removed Payment")
        local l_paymentEntity : i64 = (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_2__hSO__xString_Integer (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)) (Integer__new_1 (PaymentHelper__uget_value this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentInterface : i64 = (jm_getDefault_1__hS (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_paymentInterface) == 0:i64)))
            (jm_setDefault_2__hSO__xString_Integer (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)) (Integer__new_1 (jm_getLastId_1__hS (deref l_paymentEntity) (jm_getUserName_0 (PaymentHelper__uget_weblisketSession this)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jr_str "removePayment()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to remove Payment")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jr_str "removePayment()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_drop_0 i64 -> i64
fn PaymentHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentEntity : i64 = (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_dropTable_0 (deref l_paymentEntity))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (PaymentHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop Admin table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jgetf_DROP (PaymentHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_create_0 i64 -> i64
fn PaymentHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_paymentEntity : i64 = (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_createTable_0 (deref l_paymentEntity))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create user table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_restore_0 i64 -> i64
fn PaymentHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_restoreTable_2__hUO (AbSqlTableUtil__s_getInstance_0) (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0)) (PaymentHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_backup_0 i64 -> i64
fn PaymentHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Backup Successful")
        local l_result : i64 = (jm_backupTable_1__hU (AbSqlTableUtil__s_getInstance_0) (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentHelper__uget_logUtil this) (jgetf_EXCEPTION (PaymentHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentHelper__m_update_0 i64 -> i64
fn PaymentHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NOT_IMPLEMENTED (PaymentHelper__uget_commonStrings this))

