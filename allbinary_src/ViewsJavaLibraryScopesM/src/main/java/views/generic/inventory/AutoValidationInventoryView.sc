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
# jpackage views.generic.inventory
# jclass AutoValidationInventoryView extends InventoryView implements ValidationComponentInterface
global AutoValidationInventoryView__sinit = 0:i64
# jsig AutoValidationInventoryView__clinit -> i64
fn AutoValidationInventoryView__clinit ()
    returning i64
    if ((deref AutoValidationInventoryView__sinit) != 0:i64)
        return 0:i64
    AutoValidationInventoryView__sinit = 1:i64
    (InventoryView__clinit)
    return 0:i64
# jsig AutoValidationInventoryView__initFields i64 -> i64
fn AutoValidationInventoryView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutoValidationInventoryView__init_1 i64 i64 -> i64
fn AutoValidationInventoryView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (InventoryView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AutoValidationInventoryView__initFields this)
    return 0:i64
# jsig AutoValidationInventoryView__new_1 i64 -> i64
fn AutoValidationInventoryView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AutoValidationInventoryView__clinit)
    local this : i64 = (jnew (deref jcid_AutoValidationInventoryView) (deref jsize_AutoValidationInventoryView))
    (AutoValidationInventoryView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AutoValidationInventoryView__m_isValid_0 i64 -> i64
fn AutoValidationInventoryView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig AutoValidationInventoryView__m_toValidationInfoDoc_0 i64 -> i64
fn AutoValidationInventoryView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutoValidationInventoryView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AutoValidationInventoryView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AutoValidationInventoryView__m_validationInfo_0 i64 -> i64
fn AutoValidationInventoryView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutoValidationInventoryView__m_getTransformInfoInterface_0 i64 -> i64
fn AutoValidationInventoryView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryView__m_getTransformInfoInterface_0 this)

