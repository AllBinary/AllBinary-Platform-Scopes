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
# jclass StoreFrontsRequestHelper extends ModifyTable
# jfield StoreFrontsRequestHelper logUtil abeClientInformation pageContext request weblisketSession storeName modifyingStoreFrontInterface portion
global StoreFrontsRequestHelper__sinit = 0:i64
# jsig StoreFrontsRequestHelper__clinit -> i64
fn StoreFrontsRequestHelper__clinit ()
    returning i64
    if ((deref StoreFrontsRequestHelper__sinit) != 0:i64)
        return 0:i64
    StoreFrontsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig StoreFrontsRequestHelper__initFields i64 -> i64
fn StoreFrontsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsRequestHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__init_2 i64 i64 i64 -> i64
fn StoreFrontsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsRequestHelper__initFields this)
    (StoreFrontsRequestHelper__uset_pageContext this (deref l_pageContext))
    (StoreFrontsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsRequestHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsRequestHelper__uset_portion this (Portion__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__new_2 i64 i64 -> i64
fn StoreFrontsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (StoreFrontsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontsRequestHelper) (deref jsize_StoreFrontsRequestHelper))
    (StoreFrontsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontsRequestHelper__m_getFormData_0 i64 -> i64
fn StoreFrontsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (StoreFrontsRequestHelper__uset_storeName this (jm_getStoreName_0 (StoreFrontsRequestHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsRequestHelper__uset_modifyingStoreFrontInterface this (StoreFront__new_1 (StoreFrontsRequestHelper__uget_request this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__m_update_0 i64 -> i64
fn StoreFrontsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Updated Successfully")
        local l_hashMapData : i64 = (jm_toHashMap_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)) (deref l_hashMapData))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (StoreFrontsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__m_sendStoreCreatedEmails_0 i64 -> i64
fn StoreFrontsRequestHelper__m_sendStoreCreatedEmails_0 (this)
    returning i64
    let this = (jI this)
    local l_storeManagerEmailSubject : i64 = (jr_concat (jr_str "Store Manager Nofification For Store: ") (jm_getName_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminEmailSubject : i64 = (jr_concat (jr_str "Admin Notification For Store: ") (jm_getName_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Store Created: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0A\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Click here for the Admin Interface:\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHomeHostName_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "/admin/login.jsp\x0A\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Goto Your Store:\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHomeHostName_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "/index.jsp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0A\x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "UserName: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getUserName_0 (StoreFrontsRequestHelper__uget_weblisketSession this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminEmailTextBody : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminBasicEmailInfo : i64 = (AdminEmailInfo__new_2 (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeAdminBasicEmailInfo : i64 = (StoreEmailInfo__new_3 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this) (deref l_storeManagerEmailSubject) (deref l_adminEmailTextBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeAdminEmailInfo : i64 = (EmailInfo__new_1 (deref l_storeAdminBasicEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminEmailInfo : i64 = (EmailInfo__new_1 (deref l_adminBasicEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adminUserEmailEventHandler : i64 = (jm_getInstance_2__hOU (AdminUserEmailEventHandlerSingletons__s_getInstance_0) (StoreFrontsRequestHelper__uget_abeClientInformation this) (UserEmailEventNameData__sget_STORECREATED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeAdminUserEmailEventHandler : i64 = (jm_getInstance_3__hUOO (StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0) (UserEmailEventNameData__sget_STORECREATED) (StoreFrontsRequestHelper__uget_abeClientInformation this) (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_receiveEmailInfo_2__hUO (deref l_storeAdminUserEmailEventHandler) (UserEmailEventNameData__sget_STORECREATED) (deref l_storeAdminEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_receiveEmailInfo_2__hUO (deref l_adminUserEmailEventHandler) (UserEmailEventNameData__sget_STORECREATED) (deref l_adminEmailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__m_install_0 i64 -> i64
fn StoreFrontsRequestHelper__m_install_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Intall StoreFront Successfully: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getCurrent_0 (StoreFrontsRequestHelper__uget_portion this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " of "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getTotal_0 (StoreFrontsRequestHelper__uget_portion this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_install_2__hII (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this) (jm_intValue_0 (jm_getCurrent_0 (StoreFrontsRequestHelper__uget_portion this))) (jm_intValue_0 (jm_getTotal_0 (StoreFrontsRequestHelper__uget_portion this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "install()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to Install storefront")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (StoreFrontsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsRequestHelper__uget_commonStrings this)) this (jr_str "install()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__m_insert_0 i64 -> i64
fn StoreFrontsRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Added Successfully")
        local l_values : i64 = (jm_toVector_0 (StoreFrontsRequestHelper__uget_modifyingStoreFrontInterface this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add storefront")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (StoreFrontsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsRequestHelper__uget_commonStrings this)) this (jr_str "insert()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsRequestHelper__m_delete_0 i64 -> i64
fn StoreFrontsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Delete Successfully")
        (jm_delete_1__hS (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0)) (StoreFrontsRequestHelper__uget_storeName this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete storefronts table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (StoreFrontsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

