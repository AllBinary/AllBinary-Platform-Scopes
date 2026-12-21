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
# jclass AutoSearchValidationInventoryView extends InventorySearch
global AutoSearchValidationInventoryView__sinit = 0:i64
# jsig AutoSearchValidationInventoryView__clinit -> i64
fn AutoSearchValidationInventoryView__clinit ()
    returning i64
    if ((deref AutoSearchValidationInventoryView__sinit) != 0:i64)
        return 0:i64
    AutoSearchValidationInventoryView__sinit = 1:i64
    (InventorySearch__clinit)
    return 0:i64
# jsig AutoSearchValidationInventoryView__initFields i64 -> i64
fn AutoSearchValidationInventoryView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutoSearchValidationInventoryView__init_1 i64 i64 -> i64
fn AutoSearchValidationInventoryView__init_1 (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    (InventorySearch__init_1 this (deref l_searchRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AutoSearchValidationInventoryView__initFields this)
    return 0:i64
# jsig AutoSearchValidationInventoryView__new_1 i64 -> i64
fn AutoSearchValidationInventoryView__new_1 (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (AutoSearchValidationInventoryView__clinit)
    local this : i64 = (jnew (deref jcid_AutoSearchValidationInventoryView) (deref jsize_AutoSearchValidationInventoryView))
    (AutoSearchValidationInventoryView__init_1 (deref this) p_searchRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AutoSearchValidationInventoryView__m_isValid_0 i64 -> i64
fn AutoSearchValidationInventoryView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig AutoSearchValidationInventoryView__m_toValidationInfoDoc_0 i64 -> i64
fn AutoSearchValidationInventoryView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutoSearchValidationInventoryView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AutoSearchValidationInventoryView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AutoSearchValidationInventoryView__m_validationInfo_0 i64 -> i64
fn AutoSearchValidationInventoryView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

