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
# jclass AdminRoleFactory extends Object
# jfield AdminRoleFactory adminRoles storeAdminRoles storeManagementRoles productManagementRoles reviewManagementRoles customerManagementRoles workflowManagementRoles orderManagementRoles adjusterManagementRoles shippingManagementRoles webManagementRoles
global AdminRoleFactory__sinit = 0:i64
global AdminRoleFactory__sv_instance = 0:i64
# jsig AdminRoleFactory__sget_instance -> i64
fn AdminRoleFactory__sget_instance ()
    returning i64
    (AdminRoleFactory__clinit)
    return (deref AdminRoleFactory__sv_instance)
# jsig AdminRoleFactory__sset_instance i64 -> i64
fn AdminRoleFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdminRoleFactory__clinit)
    AdminRoleFactory__sv_instance = v
    return v
# jsig AdminRoleFactory__clinit -> i64
fn AdminRoleFactory__clinit ()
    returning i64
    if ((deref AdminRoleFactory__sinit) != 0:i64)
        return 0:i64
    AdminRoleFactory__sinit = 1:i64
    (Object__clinit)
    AdminRoleFactory__sv_instance = (AdminRoleFactory__new_0)
    return 0:i64
# jsig AdminRoleFactory__initFields i64 -> i64
fn AdminRoleFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AdminRoleFactory__uset_adminRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_storeAdminRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_storeManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_productManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_reviewManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_customerManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_workflowManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_orderManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_adjusterManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_shippingManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__uset_webManagementRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminRoleFactory__s_getInstance_0 -> i64
fn AdminRoleFactory__s_getInstance_0 ()
    returning i64
    (AdminRoleFactory__clinit)
    return (AdminRoleFactory__sget_instance)
# jsig AdminRoleFactory__init_0 i64 -> i64
fn AdminRoleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminRoleFactory__initFields this)
    local l_basicUserRoleFactory : i64 = (BasicUserRoleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_adminRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeAdminRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeAdminRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_CUSTOMERMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_ADJUSTER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_PRODUCTMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_REVIEWER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_storeManagementRoles this) (jgetf_SHIPPING (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_productManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_productManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_productManagementRoles this) (jgetf_PRODUCTMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_reviewManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_reviewManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_reviewManagementRoles this) (jgetf_REVIEWER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_customerManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_customerManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_customerManagementRoles this) (jgetf_CUSTOMERMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_workflowManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_workflowManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_workflowManagementRoles this) (jgetf_WORKFLOWEDITOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_orderManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_orderManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_adjusterManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_adjusterManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_adjusterManagementRoles this) (jgetf_ADJUSTER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_shippingManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_shippingManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_shippingManagementRoles this) (jgetf_SHIPPING (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_webManagementRoles this) (jgetf_ADMINISTRATOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_webManagementRoles this) (jgetf_STOREMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_webManagementRoles this) (jgetf_WEBMANAGER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_webManagementRoles this) (jgetf_WORKFLOWEDITOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (AdminRoleFactory__uget_webManagementRoles this) (jgetf_VIEWEDITOR (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminRoleFactory__new_0 -> i64
fn AdminRoleFactory__new_0 ()
    returning i64
    (AdminRoleFactory__clinit)
    local this : i64 = (jnew (deref jcid_AdminRoleFactory) (deref jsize_AdminRoleFactory))
    (AdminRoleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminRoleFactory__m_getProductManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getProductManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_productManagementRoles this)
# jsig AdminRoleFactory__m_getAdminRoles_0 i64 -> i64
fn AdminRoleFactory__m_getAdminRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_adminRoles this)
# jsig AdminRoleFactory__m_getStoreAdminRoles_0 i64 -> i64
fn AdminRoleFactory__m_getStoreAdminRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_storeAdminRoles this)
# jsig AdminRoleFactory__m_getStoreManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getStoreManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_storeManagementRoles this)
# jsig AdminRoleFactory__m_getReviewManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getReviewManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_reviewManagementRoles this)
# jsig AdminRoleFactory__m_getCustomerManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getCustomerManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_customerManagementRoles this)
# jsig AdminRoleFactory__m_getWorkflowManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getWorkflowManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_workflowManagementRoles this)
# jsig AdminRoleFactory__m_getWebManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getWebManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_webManagementRoles this)
# jsig AdminRoleFactory__m_getShippingManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getShippingManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_shippingManagementRoles this)
# jsig AdminRoleFactory__m_getAdjusterManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getAdjusterManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_adjusterManagementRoles this)
# jsig AdminRoleFactory__m_getOrderManagementRoles_0 i64 -> i64
fn AdminRoleFactory__m_getOrderManagementRoles_0 (this)
    returning i64
    let this = (jI this)
    return (AdminRoleFactory__uget_orderManagementRoles this)

