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
# jclass QuoteHelper extends BasicTable
# jfield QuoteHelper logUtil abeClientInformation weblisketSession storeFrontInterface portion
global QuoteHelper__sinit = 0:i64
# jsig QuoteHelper__clinit -> i64
fn QuoteHelper__clinit ()
    returning i64
    if ((deref QuoteHelper__sinit) != 0:i64)
        return 0:i64
    QuoteHelper__sinit = 1:i64
    (BasicTable__clinit)
    return 0:i64
# jsig QuoteHelper__initFields i64 -> i64
fn QuoteHelper__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__init_2 i64 i64 i64 -> i64
fn QuoteHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (BasicTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteHelper__initFields this)
    local l_storeName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (QuoteHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (QuoteHelper__uset_storeFrontInterface this (StoreFront__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (QuoteHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__new_2 i64 i64 -> i64
fn QuoteHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (QuoteHelper__clinit)
    local this : i64 = (jnew (deref jcid_QuoteHelper) (deref jsize_QuoteHelper))
    (QuoteHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteHelper__m_emailUser_1__pO__xQuoteRequest i64 i64 -> i64
fn QuoteHelper__m_emailUser_1__pO__xQuoteRequest (this p_quoteRequest)
    returning i64
    let this = (jI this)
    let p_quoteRequest = (jI p_quoteRequest)
    local l_quoteRequest : i64 = p_quoteRequest
    local l_user : i64 = (jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailSubject : i64 = (jr_str "Quote Request Receipt")
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "This is just a verification email. "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "We usually respond to quote request within 24 hours."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0A\x0AThank You For Your Business."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailTextBody : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicEmailInfo : i64 = (StoreEmailInfo__new_3 (QuoteHelper__uget_storeFrontInterface this) (deref l_userEmailSubject) (deref l_userEmailTextBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailInfo : i64 = (EmailInfo__new_1 (deref l_basicEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventHandler : i64 = (jm_getInstance_3__hOUO (UserEmailEventHandlerSingletons__s_getInstance_0) (QuoteHelper__uget_abeClientInformation this) (UserEmailEventNameData__sget_QUOTEREQUEST) (deref l_user))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_receiveEmailInfo_2__hUO (deref l_userEmailEventHandler) (UserEmailEventNameData__sget_QUOTEREQUEST) (deref l_emailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__m_emailAdmins_1__pO__xQuoteRequest i64 i64 -> i64
fn QuoteHelper__m_emailAdmins_1__pO__xQuoteRequest (this p_quoteRequest)
    returning i64
    let this = (jI this)
    let p_quoteRequest = (jI p_quoteRequest)
    local l_quoteRequest : i64 = p_quoteRequest
    local l_adminEmailSubject : i64 = (jr_str "Quote Request")
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AUserName: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getUserName_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AProject Info: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getProjectInfo_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AUser Comments: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getUserComments_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ABudget: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getBudget_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ATime Frame: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getTimeFrame_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AComments: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getComments_0 (deref l_quoteRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminEmailTextBody : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicEmailInfo : i64 = (StoreEmailInfo__new_3 (QuoteHelper__uget_storeFrontInterface this) (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailInfo : i64 = (EmailInfo__new_1 (deref l_basicEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeAdminUserEmailEventHandler : i64 = (jm_getInstance_2__hOU (AdminUserEmailEventHandlerSingletons__s_getInstance_0) (QuoteHelper__uget_abeClientInformation this) (UserEmailEventNameData__sget_QUOTEREQUEST))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminUserEmailEventHandler : i64 = (jm_getInstance_3__hUOO (StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0) (UserEmailEventNameData__sget_QUOTEREQUEST) (QuoteHelper__uget_abeClientInformation this) (QuoteHelper__uget_storeFrontInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_receiveEmailInfo_2__hUO (deref l_storeAdminUserEmailEventHandler) (UserEmailEventNameData__sget_QUOTEREQUEST) (deref l_emailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_receiveEmailInfo_2__hUO (deref l_adminUserEmailEventHandler) (UserEmailEventNameData__sget_QUOTEREQUEST) (deref l_emailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__m_email_0 i64 -> i64
fn QuoteHelper__m_email_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_quoteRequestEntity : i64 = (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_userName : i64 = (jm_getUserName_0 (QuoteHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        local l_vector : i64 = (jm_getIds_1__hS (deref l_quoteRequestEntity) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        local l_id : i64 = 0:i64
        local l_size : i64 = (jm_size_0 (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N79599 : bool = true
        loop ()
            if (not (deref jfirst_N79599))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N79599 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_nextId : i64 = (jm_intValue_0 (jm_get_1__hI (deref l_vector) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_id) < (deref l_nextId))))
                l_id = (deref l_nextId)
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_quoteRequest : i64 = (jm_get_2__hSI (deref l_quoteRequestEntity) (deref l_userName) (deref l_id))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_quoteRequest) != 0:i64)))
            (jm_emailUser_1__hO__xQuoteRequest this (deref l_quoteRequest))
            if ((deref jexc) != 0:i64)
                break;
            (jm_emailAdmins_1__hO__xQuoteRequest this (deref l_quoteRequest))
            if ((deref jexc) != 0:i64)
                break;
            return (jr_str "Thank You For Your Business.<p/>")
        else
            (jthrow (Exception__new_1 (jr_str "No Quote Request")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (QuoteHelper__uget_logUtil this) (jgetf_FAILURE (QuoteHelper__uget_commonStrings this)) this (jr_str "email") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Thank You For Your Business.<p>")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__m_drop_0 i64 -> i64
fn QuoteHelper__m_drop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_dropTable_0 (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteHelper__uget_logUtil this) (deref l_success) this (jgetf_DROP (QuoteHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to drop QuoteRequest table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (QuoteHelper__uget_logUtil this) (jgetf_EXCEPTION (QuoteHelper__uget_commonStrings this)) this (jgetf_DROP (QuoteHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__m_create_0 i64 -> i64
fn QuoteHelper__m_create_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jm_createTable_0 (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteHelper__uget_logUtil this) (deref l_success) this (jr_str "create()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to create new QuoteRequest table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (QuoteHelper__uget_logUtil this) (jgetf_EXCEPTION (QuoteHelper__uget_commonStrings this)) this (jr_str "create()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__m_restore_0 i64 -> i64
fn QuoteHelper__m_restore_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_restoreTable_2__hUO (AbSqlTableUtil__s_getInstance_0) (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0)) (QuoteHelper__uget_portion this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteHelper__uget_logUtil this) (deref l_success) this (jr_str "restore()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to restore backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (QuoteHelper__uget_logUtil this) (jgetf_EXCEPTION (QuoteHelper__uget_commonStrings this)) this (jr_str "restore()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteHelper__m_backup_0 i64 -> i64
fn QuoteHelper__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Restore Successful")
        local l_result : i64 = (jm_backupTable_1__hU (AbSqlTableUtil__s_getInstance_0) (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteHelper__uget_logUtil this) (deref l_success) this (jr_str "backup()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to make backup")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (QuoteHelper__uget_logUtil this) (jgetf_EXCEPTION (QuoteHelper__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

