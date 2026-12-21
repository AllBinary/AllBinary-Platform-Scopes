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
# jpackage views.generic.address.shipping
# jclass EditValidationView extends ShippingAddressView implements ValidationComponentInterface
# jfield EditValidationView value
global EditValidationView__sinit = 0:i64
# jsig EditValidationView__clinit -> i64
fn EditValidationView__clinit ()
    returning i64
    if ((deref EditValidationView__sinit) != 0:i64)
        return 0:i64
    EditValidationView__sinit = 1:i64
    (ShippingAddressView__clinit)
    return 0:i64
# jsig EditValidationView__initFields i64 -> i64
fn EditValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EditValidationView__init_1 i64 i64 -> i64
fn EditValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ShippingAddressView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditValidationView__initFields this)
    local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditValidationView__uset_value this (jm_getParameter_1__hS (jm_getRequest_0 (jm_getPageContext_0 (deref l_httpTransformInfoInterface))) (StreetAddressData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EditValidationView__new_1 i64 -> i64
fn EditValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (EditValidationView__clinit)
    local this : i64 = (jnew (deref jcid_EditValidationView) (deref jsize_EditValidationView))
    (EditValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EditValidationView__m_isValid_0 i64 -> i64
fn EditValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getUserName_0 (jm_getWeblisketSession_0 this)) != 0:i64)))
        return 0:i64
    local l_billingAddressesEntity : i64 = (ShippingAddressesEntity__new_1 (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditValidationView__uset_streetAddress this (jm_get_1__hO__xInteger (deref l_billingAddressesEntity) (Integer__new_1 (EditValidationView__uget_value this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((EditValidationView__uget_streetAddress this) == 0:i64)))
        return 0:i64
    return (jm_isValid_0 (EditValidationView__uget_streetAddress this))
# jsig EditValidationView__m_validationInfo_0 i64 -> i64
fn EditValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jm_validationInfo_0 (EditValidationView__uget_streetAddress this))
# jsig EditValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn EditValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EditValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn EditValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig EditValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn EditValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressView__m_getTransformInfoInterface_0 this)

