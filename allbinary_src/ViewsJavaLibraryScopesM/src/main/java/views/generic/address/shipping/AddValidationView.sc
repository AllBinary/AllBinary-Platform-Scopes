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
# jclass AddValidationView extends ShippingAddressView implements ValidationComponentInterface
global AddValidationView__sinit = 0:i64
# jsig AddValidationView__clinit -> i64
fn AddValidationView__clinit ()
    returning i64
    if ((deref AddValidationView__sinit) != 0:i64)
        return 0:i64
    AddValidationView__sinit = 1:i64
    (ShippingAddressView__clinit)
    return 0:i64
# jsig AddValidationView__initFields i64 -> i64
fn AddValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AddValidationView__init_1 i64 i64 -> i64
fn AddValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ShippingAddressView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AddValidationView__initFields this)
    return 0:i64
# jsig AddValidationView__new_1 i64 -> i64
fn AddValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AddValidationView__clinit)
    local this : i64 = (jnew (deref jcid_AddValidationView) (deref jsize_AddValidationView))
    (AddValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AddValidationView__m_isValid_0 i64 -> i64
fn AddValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    (AddValidationView__uset_streetAddress this (StreetAddress__new_1 (jm_getRequest_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_isValid_0 (AddValidationView__uget_streetAddress this)) == 0:i64)))
        return 0:i64
    return 1:i64
# jsig AddValidationView__m_validationInfo_0 i64 -> i64
fn AddValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jm_validationInfo_0 (AddValidationView__uget_streetAddress this))
# jsig AddValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn AddValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AddValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AddValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AddValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn AddValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressView__m_getTransformInfoInterface_0 this)

