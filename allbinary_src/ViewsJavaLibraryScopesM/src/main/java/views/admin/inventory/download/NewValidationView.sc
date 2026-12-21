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
# jpackage views.admin.inventory.download
# jclass NewValidationView extends DownloadableInventoryItemView implements ValidationComponentInterface
global NewValidationView__sinit = 0:i64
# jsig NewValidationView__clinit -> i64
fn NewValidationView__clinit ()
    returning i64
    if ((deref NewValidationView__sinit) != 0:i64)
        return 0:i64
    NewValidationView__sinit = 1:i64
    (DownloadableInventoryItemView__clinit)
    return 0:i64
# jsig NewValidationView__initFields i64 -> i64
fn NewValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewValidationView__init_1 i64 i64 -> i64
fn NewValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (DownloadableInventoryItemView__init_2 this (deref l_transformInfoInterface) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewValidationView__initFields this)
    (NewValidationView__uset_itemInterface this (BasicItem__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewValidationView__uset_downloadableItem this (DownloadableItem__new_1 (jm_getId_0 (NewValidationView__uget_itemInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewValidationView__new_1 i64 -> i64
fn NewValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (NewValidationView__clinit)
    local this : i64 = (jnew (deref jcid_NewValidationView) (deref jsize_NewValidationView))
    (NewValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewValidationView__m_isValid_0 i64 -> i64
fn NewValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return 1:i64
# jsig NewValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn NewValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn NewValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig NewValidationView__m_validationInfo_0 i64 -> i64
fn NewValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Error Creating New Downloadable Item")
# jsig NewValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn NewValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableInventoryItemView__m_getTransformInfoInterface_0 this)

