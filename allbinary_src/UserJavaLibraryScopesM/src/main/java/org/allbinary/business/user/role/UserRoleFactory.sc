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
# jpackage org.allbinary.business.user.role
# jclass UserRoleFactory extends Object
# jfield UserRoleFactory basicUserRoleFactory INSTALLER ADMINISTRATOR CUSTOMER SUBSCRIBERCUSTOMER WHOLESALECUSTOMER STOREMANAGER PRODUCTMANAGER CUSTOMERMANAGER PAYMENTMANAGER ORDERMANAGER WEBMANAGER REVIEWER SHIPPING ADJUSTER WORKFLOWEDITOR WIZARD VIEWEDITOR
global UserRoleFactory__sinit = 0:i64
global UserRoleFactory__sv_instance = 0:i64
# jsig UserRoleFactory__sget_instance -> i64
fn UserRoleFactory__sget_instance ()
    returning i64
    (UserRoleFactory__clinit)
    return (deref UserRoleFactory__sv_instance)
# jsig UserRoleFactory__sset_instance i64 -> i64
fn UserRoleFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (UserRoleFactory__clinit)
    UserRoleFactory__sv_instance = v
    return v
# jsig UserRoleFactory__clinit -> i64
fn UserRoleFactory__clinit ()
    returning i64
    if ((deref UserRoleFactory__sinit) != 0:i64)
        return 0:i64
    UserRoleFactory__sinit = 1:i64
    (Object__clinit)
    UserRoleFactory__sv_instance = (UserRoleFactory__new_0)
    return 0:i64
# jsig UserRoleFactory__initFields i64 -> i64
fn UserRoleFactory__initFields (this)
    returning i64
    let this = (jI this)
    (UserRoleFactory__uset_basicUserRoleFactory this (BasicUserRoleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_INSTALLER this (UserRoleB__new_2 (jgetf_INSTALLER (UserRoleFactory__uget_basicUserRoleFactory this)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_ADMINISTRATOR this (UserRoleB__new_2 (jgetf_ADMINISTRATOR (UserRoleFactory__uget_basicUserRoleFactory this)) (AdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_CUSTOMER this (UserRoleB__new_2 (jgetf_CUSTOMER (UserRoleFactory__uget_basicUserRoleFactory this)) (UserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_SUBSCRIBERCUSTOMER this (UserRoleB__new_2 (jgetf_SUBSCRIBERCUSTOMER (UserRoleFactory__uget_basicUserRoleFactory this)) (SubscriberUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_WHOLESALECUSTOMER this (UserRoleB__new_2 (jgetf_WHOLESALECUSTOMER (UserRoleFactory__uget_basicUserRoleFactory this)) (WholesaleUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_STOREMANAGER this (UserRoleB__new_2 (jgetf_STOREMANAGER (UserRoleFactory__uget_basicUserRoleFactory this)) (StoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_PRODUCTMANAGER this (UserRoleB__new_2 (jgetf_PRODUCTMANAGER (UserRoleFactory__uget_basicUserRoleFactory this)) (ProductStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_CUSTOMERMANAGER this (UserRoleB__new_2 (jgetf_CUSTOMERMANAGER (UserRoleFactory__uget_basicUserRoleFactory this)) (CustomerStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_PAYMENTMANAGER this (UserRoleB__new_2 (jgetf_PAYMENTMANAGER (UserRoleFactory__uget_basicUserRoleFactory this)) (PaymentStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_ORDERMANAGER this (UserRoleB__new_2 (jgetf_ORDERMANAGER (UserRoleFactory__uget_basicUserRoleFactory this)) (OrderStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_WEBMANAGER this (UserRoleB__new_2 (jgetf_WEBMANAGER (UserRoleFactory__uget_basicUserRoleFactory this)) (WebStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_REVIEWER this (UserRoleB__new_2 (jgetf_REVIEWER (UserRoleFactory__uget_basicUserRoleFactory this)) (ReviewOrderStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_SHIPPING this (UserRoleB__new_2 (jgetf_SHIPPING (UserRoleFactory__uget_basicUserRoleFactory this)) (ShipOrderStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_ADJUSTER this (UserRoleB__new_2 (jgetf_ADJUSTER (UserRoleFactory__uget_basicUserRoleFactory this)) (AdjustOrderStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_WORKFLOWEDITOR this (UserRoleB__new_2 (jgetf_WORKFLOWEDITOR (UserRoleFactory__uget_basicUserRoleFactory this)) (WorkflowEditorWebStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_WIZARD this (UserRoleB__new_2 (jgetf_WIZARD (UserRoleFactory__uget_basicUserRoleFactory this)) (WizardWebStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRoleFactory__uset_VIEWEDITOR this (UserRoleB__new_2 (jgetf_VIEWEDITOR (UserRoleFactory__uget_basicUserRoleFactory this)) (ViewEditorWebStoreAdminUserFactory__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserRoleFactory__init_0 i64 -> i64
fn UserRoleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UserRoleFactory__initFields this)
# jsig UserRoleFactory__new_0 -> i64
fn UserRoleFactory__new_0 ()
    returning i64
    (UserRoleFactory__clinit)
    local this : i64 = (jnew (deref jcid_UserRoleFactory) (deref jsize_UserRoleFactory))
    (UserRoleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserRoleFactory__s_getInstance_0 -> i64
fn UserRoleFactory__s_getInstance_0 ()
    returning i64
    (UserRoleFactory__clinit)
    return (UserRoleFactory__sget_instance)

