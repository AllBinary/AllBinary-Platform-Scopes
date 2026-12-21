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
# jpackage org.allbinary.business.category.store.theme
# jclass StoreThemeCategoryValidationView extends StoreThemeCategoryView implements ValidationInterface
global StoreThemeCategoryValidationView__sinit = 0:i64
# jsig StoreThemeCategoryValidationView__clinit -> i64
fn StoreThemeCategoryValidationView__clinit ()
    returning i64
    if ((deref StoreThemeCategoryValidationView__sinit) != 0:i64)
        return 0:i64
    StoreThemeCategoryValidationView__sinit = 1:i64
    (StoreThemeCategoryView__clinit)
    return 0:i64
# jsig StoreThemeCategoryValidationView__initFields i64 -> i64
fn StoreThemeCategoryValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreThemeCategoryValidationView__init_1 i64 i64 -> i64
fn StoreThemeCategoryValidationView__init_1 (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (StoreThemeCategoryView__init_1 this (deref l_categoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategoryValidationView__initFields this)
    return 0:i64
# jsig StoreThemeCategoryValidationView__new_1 i64 -> i64
fn StoreThemeCategoryValidationView__new_1 (p_categoryInterface)
    returning i64
    let p_categoryInterface = (jI p_categoryInterface)
    (StoreThemeCategoryValidationView__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategoryValidationView) (deref jsize_StoreThemeCategoryValidationView))
    (StoreThemeCategoryValidationView__init_1 (deref this) p_categoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategoryValidationView__m_isValid_0 i64 -> i64
fn StoreThemeCategoryValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig StoreThemeCategoryValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn StoreThemeCategoryValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreThemeCategoryValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn StoreThemeCategoryValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig StoreThemeCategoryValidationView__m_validationInfo_0 i64 -> i64
fn StoreThemeCategoryValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Error")

