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
# jpackage org.allbinary.business.category.properties.root
# jclass RootCategoryPropertiesAbstract extends Object implements RootCategoryPropertiesInterface
# jfield RootCategoryPropertiesAbstract category fileName
global RootCategoryPropertiesAbstract__sinit = 0:i64
# jsig RootCategoryPropertiesAbstract__clinit -> i64
fn RootCategoryPropertiesAbstract__clinit ()
    returning i64
    if ((deref RootCategoryPropertiesAbstract__sinit) != 0:i64)
        return 0:i64
    RootCategoryPropertiesAbstract__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RootCategoryPropertiesAbstract__initFields i64 -> i64
fn RootCategoryPropertiesAbstract__initFields (this)
    returning i64
    let this = (jI this)
    (RootCategoryPropertiesAbstract__uset_category this (jgetf_ROOTCATEGORY (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootCategoryPropertiesAbstract__uset_fileName this (jr_concat (jr_concat (RootCategoryPropertiesAbstract__uget_category this) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0))) (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__init_0 i64 -> i64
fn RootCategoryPropertiesAbstract__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootCategoryPropertiesAbstract__initFields this)
    return 0:i64
# jsig RootCategoryPropertiesAbstract__new_0 -> i64
fn RootCategoryPropertiesAbstract__new_0 ()
    returning i64
    (RootCategoryPropertiesAbstract__clinit)
    local this : i64 = (jnew (deref jcid_RootCategoryPropertiesAbstract) (deref jsize_RootCategoryPropertiesAbstract))
    (RootCategoryPropertiesAbstract__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootCategoryPropertiesAbstract__m_getKey_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getValue_0 this)
# jsig RootCategoryPropertiesAbstract__m_getValue_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (RootCategoryPropertiesAbstract__uget_category this)
# jsig RootCategoryPropertiesAbstract__m_setValue_1__pS i64 i64 -> i64
fn RootCategoryPropertiesAbstract__m_setValue_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jthrow (Exception__new_1 (jr_str "No Value Allowed")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_setRootFilePath_1__pO__xAbPath i64 i64 -> i64
fn RootCategoryPropertiesAbstract__m_setRootFilePath_1__pO__xAbPath (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_setRootFilePath_1__pS i64 i64 -> i64
fn RootCategoryPropertiesAbstract__m_setRootFilePath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jthrow (Exception__new_1 (jr_str "No Value Allowed")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_getRootFilePath_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_getRootFilePath_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jr_str "No Value Allowed")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_isRealRoot_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_isRealRoot_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jr_str "No A Real Root")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_isRoot_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_isRoot_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jr_str "Root but not implemented")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_getWebAppPath_1__pO__xCategoryHierarchyInterface i64 i64 -> i64
fn RootCategoryPropertiesAbstract__m_getWebAppPath_1__pO__xCategoryHierarchyInterface (this p_categoryHierarchyInterface)
    returning i64
    let this = (jI this)
    let p_categoryHierarchyInterface = (jI p_categoryHierarchyInterface)
    local l_categoryHierarchyInterface : i64 = p_categoryHierarchyInterface
    (jthrow (Exception__new_1 (jr_str "Not Root")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_getPath_1__pO__xCategoryHierarchyInterface i64 i64 -> i64
fn RootCategoryPropertiesAbstract__m_getPath_1__pO__xCategoryHierarchyInterface (this p_categoryHierarchyInterface)
    returning i64
    let this = (jI this)
    let p_categoryHierarchyInterface = (jI p_categoryHierarchyInterface)
    local l_categoryHierarchyInterface : i64 = p_categoryHierarchyInterface
    return (AbPath__s_createAbPath_0)
# jsig RootCategoryPropertiesAbstract__m_getFileName_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_getFileName_0 (this)
    returning i64
    let this = (jI this)
    return (RootCategoryPropertiesAbstract__uget_fileName this)
# jsig RootCategoryPropertiesAbstract__m_isValid_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RootCategoryPropertiesAbstract__m_toHashMap_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_categoryHashMap) (jgetf_NAME (CategoryData__s_getInstance_0)) (RootCategoryPropertiesAbstract__uget_category this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryHashMap)
# jsig RootCategoryPropertiesAbstract__m_toVector_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_categoryVector) (RootCategoryPropertiesAbstract__uget_category this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryVector)
# jsig RootCategoryPropertiesAbstract__m_toValidationInfoDoc_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn RootCategoryPropertiesAbstract__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig RootCategoryPropertiesAbstract__m_validationInfo_0 i64 -> i64
fn RootCategoryPropertiesAbstract__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

