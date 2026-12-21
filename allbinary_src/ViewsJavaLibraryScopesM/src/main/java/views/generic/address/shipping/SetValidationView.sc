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
# jclass SetValidationView extends ShippingAddressView implements ValidationComponentInterface
global SetValidationView__sinit = 0:i64
# jsig SetValidationView__clinit -> i64
fn SetValidationView__clinit ()
    returning i64
    if ((deref SetValidationView__sinit) != 0:i64)
        return 0:i64
    SetValidationView__sinit = 1:i64
    (ShippingAddressView__clinit)
    return 0:i64
# jsig SetValidationView__initFields i64 -> i64
fn SetValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SetValidationView__init_1 i64 i64 -> i64
fn SetValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ShippingAddressView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SetValidationView__initFields this)
    return 0:i64
# jsig SetValidationView__new_1 i64 -> i64
fn SetValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (SetValidationView__clinit)
    local this : i64 = (jnew (deref jcid_SetValidationView) (deref jsize_SetValidationView))
    (SetValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SetValidationView__m_isValid_0 i64 -> i64
fn SetValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig SetValidationView__m_validationInfo_0 i64 -> i64
fn SetValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (MESSAGES__sget_CONTACTADMIN)
# jsig SetValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn SetValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SetValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn SetValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig SetValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn SetValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressView__m_getTransformInfoInterface_0 this)

