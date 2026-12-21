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
# jpackage views.admin.payment.gateways
# jclass SelectExistingValidationView extends HttpStoreComponentView implements ValidationComponentInterface
global SelectExistingValidationView__sinit = 0:i64
# jsig SelectExistingValidationView__clinit -> i64
fn SelectExistingValidationView__clinit ()
    returning i64
    if ((deref SelectExistingValidationView__sinit) != 0:i64)
        return 0:i64
    SelectExistingValidationView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig SelectExistingValidationView__initFields i64 -> i64
fn SelectExistingValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectExistingValidationView__init_1 i64 i64 -> i64
fn SelectExistingValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectExistingValidationView__initFields this)
    return 0:i64
# jsig SelectExistingValidationView__new_1 i64 -> i64
fn SelectExistingValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (SelectExistingValidationView__clinit)
    local this : i64 = (jnew (deref jcid_SelectExistingValidationView) (deref jsize_SelectExistingValidationView))
    (SelectExistingValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectExistingValidationView__m_isValid_0 i64 -> i64
fn SelectExistingValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig SelectExistingValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn SelectExistingValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectExistingValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn SelectExistingValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig SelectExistingValidationView__m_validationInfo_0 i64 -> i64
fn SelectExistingValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jr_str "validationInfo")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectExistingValidationView__m_toXmlDoc_0 i64 -> i64
fn SelectExistingValidationView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectExistingValidationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn SelectExistingValidationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig SelectExistingValidationView__m_view_0 i64 -> i64
fn SelectExistingValidationView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_0 (SelectExistingView__new_1 (jm_getTransformInfoInterface_0 this)))
# jsig SelectExistingValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn SelectExistingValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpStoreComponentView__m_getTransformInfoInterface_0 this)

