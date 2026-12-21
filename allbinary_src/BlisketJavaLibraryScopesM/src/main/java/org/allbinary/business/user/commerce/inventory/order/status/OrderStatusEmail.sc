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
# jpackage org.allbinary.business.user.commerce.inventory.order.status
# jclass OrderStatusEmail extends Object
# jfield OrderStatusEmail logUtil commonStrings abeClientInformation orderHistory storeFrontInterface user
global OrderStatusEmail__sinit = 0:i64
# jsig OrderStatusEmail__clinit -> i64
fn OrderStatusEmail__clinit ()
    returning i64
    if ((deref OrderStatusEmail__sinit) != 0:i64)
        return 0:i64
    OrderStatusEmail__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OrderStatusEmail__initFields i64 -> i64
fn OrderStatusEmail__initFields (this)
    returning i64
    let this = (jI this)
    (OrderStatusEmail__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderStatusEmail__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderStatusEmail__init_2 i64 i64 i64 -> i64
fn OrderStatusEmail__init_2 (this p_abeClientInformation p_orderHistory)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_orderHistory = (jI p_orderHistory)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_orderHistory : i64 = p_orderHistory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderStatusEmail__initFields this)
    (OrderStatusEmail__uset_abeClientInformation this (deref l_abeClientInformation))
    (OrderStatusEmail__uset_orderHistory this (deref l_orderHistory))
    local l_storeName : i64 = (jm_getStoreName_0 (deref l_orderHistory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderStatusEmail__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderStatusEmail__uset_user this (jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (deref l_orderHistory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderStatusEmail__new_2 i64 i64 -> i64
fn OrderStatusEmail__new_2 (p_abeClientInformation p_orderHistory)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_orderHistory = (jI p_orderHistory)
    (OrderStatusEmail__clinit)
    local this : i64 = (jnew (deref jcid_OrderStatusEmail) (deref jsize_OrderStatusEmail))
    (OrderStatusEmail__init_2 (deref this) p_abeClientInformation p_orderHistory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderStatusEmail__m_process_0 i64 -> i64
fn OrderStatusEmail__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_notifyStoreAdmin_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_notifyUser_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderStatusEmail__m_notifyStoreAdmin_0 i64 -> i64
fn OrderStatusEmail__m_notifyStoreAdmin_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderStatusEmail__uget_logUtil this) (jr_str "Order Email") this (jr_str "emailStoreAdmin"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_adminEmailSubject : i64 = (jr_concat (jr_concat (jr_str "Order ") (jm_getStatus_0 (OrderStatusEmail__uget_orderHistory this))) (jr_str " Attempt"))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminEmailTextBody : i64 = (jr_concat (jr_concat (jr_concat (jr_str "Order attempt: ") (jm_getId_0 (OrderStatusEmail__uget_orderHistory this))) (jr_str " Preprocessing by: ")) (jm_getUserName_0 (OrderStatusEmail__uget_user this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminBasicEmailInfo : i64 = (AdminEmailInfo__new_2 (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeAdminBasicEmailInfo : i64 = (StoreEmailInfo__new_3 (OrderStatusEmail__uget_storeFrontInterface this) (deref l_adminEmailSubject) (deref l_adminEmailTextBody))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeAdminEmailInfo : i64 = (EmailInfo__new_1 (deref l_storeAdminBasicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminEmailInfo : i64 = (EmailInfo__new_1 (deref l_adminBasicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventNameData : i64 = (UserEmailEventNameData__s_getInstance_1__hS (jm_getStatus_0 (OrderStatusEmail__uget_orderHistory this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_adminUserEmailEventHandler : i64 = (jm_getInstance_2__hOO (AdminUserEmailEventHandlerSingletons__s_getInstance_0) (OrderStatusEmail__uget_abeClientInformation this) (deref l_userEmailEventNameData))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeAdminUserEmailEventHandler : i64 = (jm_getInstance_3__hOOO (StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0) (deref l_userEmailEventNameData) (OrderStatusEmail__uget_abeClientInformation this) (OrderStatusEmail__uget_storeFrontInterface this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hOO__xUserEmailEventNameData_EmailInfo (deref l_storeAdminUserEmailEventHandler) (deref l_userEmailEventNameData) (deref l_storeAdminEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hOO__xUserEmailEventNameData_EmailInfo (deref l_adminUserEmailEventHandler) (deref l_userEmailEventNameData) (deref l_adminEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (OrderStatusEmail__uget_logUtil this) (jgetf_EXCEPTION (OrderStatusEmail__uget_commonStrings this)) this (jr_str "emailAdmin") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderStatusEmail__m_notifyUser_0 i64 -> i64
fn OrderStatusEmail__m_notifyUser_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderStatusEmail__uget_logUtil this) (jr_str "Email User") this (jr_str "notifyUser()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_subject : i64 = (jr_concat (jr_concat (jr_str "Order ") (jm_getStatus_0 (OrderStatusEmail__uget_orderHistory this))) (jr_str " Attempt"))
        if ((deref jexc) != 0:i64)
            break;
        local l_textBody : i64 = (jr_concat (jr_concat (jr_concat (jr_str "Order attempt: ") (jm_getId_0 (OrderStatusEmail__uget_orderHistory this))) (jr_str " Preprocessing by: ")) (jm_getUserName_0 (OrderStatusEmail__uget_user this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_basicEmailInfo : i64 = (StoreEmailInfo__new_3 (OrderStatusEmail__uget_storeFrontInterface this) (deref l_subject) (deref l_textBody))
        if ((deref jexc) != 0:i64)
            break;
        local l_emailInfo : i64 = (EmailInfo__new_1 (deref l_basicEmailInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventNameData : i64 = (UserEmailEventNameData__s_getInstance_1__hS (jm_getStatus_0 (OrderStatusEmail__uget_orderHistory this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventHandler : i64 = (jm_getInstance_3__hOOO (UserEmailEventHandlerSingletons__s_getInstance_0) (OrderStatusEmail__uget_abeClientInformation this) (deref l_userEmailEventNameData) (OrderStatusEmail__uget_user this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_receiveEmailInfo_2__hOO__xUserEmailEventNameData_EmailInfo (deref l_userEmailEventHandler) (deref l_userEmailEventNameData) (deref l_emailInfo))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (OrderStatusEmail__uget_logUtil this) (jgetf_EXCEPTION (OrderStatusEmail__uget_commonStrings this)) this (jr_str "notifyUser") (deref l_e))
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

