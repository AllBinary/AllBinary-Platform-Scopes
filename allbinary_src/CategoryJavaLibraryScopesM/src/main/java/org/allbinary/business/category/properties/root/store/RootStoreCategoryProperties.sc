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
# jpackage org.allbinary.business.category.properties.root.store
# jclass RootStoreCategoryProperties extends Object implements RootCategoryPropertiesInterface CategoryPropertiesInterface
# jfield RootStoreCategoryProperties logUtil pathData fileAbPath abPath category isRealRoot webAppAbPath transformInfoInterface
global RootStoreCategoryProperties__sinit = 0:i64
# jsig RootStoreCategoryProperties__clinit -> i64
fn RootStoreCategoryProperties__clinit ()
    returning i64
    if ((deref RootStoreCategoryProperties__sinit) != 0:i64)
        return 0:i64
    RootStoreCategoryProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RootStoreCategoryProperties__initFields i64 -> i64
fn RootStoreCategoryProperties__initFields (this)
    returning i64
    let this = (jI this)
    (RootStoreCategoryProperties__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_pathData this (AbPathData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryProperties__init_1 i64 i64 -> i64
fn RootStoreCategoryProperties__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__initFields this)
    (RootStoreCategoryProperties__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (RootStoreCategoryProperties__uset_abPath this (AbPath__s_createAbPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_category this (jgetf_ROOTCATEGORY (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_isRealRoot this 1:i64)
    (jm_initPath_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryProperties__new_1 i64 -> i64
fn RootStoreCategoryProperties__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (RootStoreCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryProperties) (deref jsize_RootStoreCategoryProperties))
    (RootStoreCategoryProperties__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryProperties__init_2 i64 i64 i64 -> i64
fn RootStoreCategoryProperties__init_2 (this p_transformInfoInterface p_categoryAbPath)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryAbPath = (jI p_categoryAbPath)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_categoryAbPath : i64 = p_categoryAbPath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__initFields this)
    (RootStoreCategoryProperties__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (RootStoreCategoryProperties__uset_abPath this (deref l_categoryAbPath))
    (RootStoreCategoryProperties__uset_category this (jm_getNameFromPath_1__hS (RootStoreCategoryProperties__uget_pathData this) (jm_toString_0 (deref l_categoryAbPath))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (RootStoreCategoryProperties__uget_category this)))
        (RootStoreCategoryProperties__uset_isRealRoot this 1:i64)
        (RootStoreCategoryProperties__uset_category this (jgetf_ROOTCATEGORY (CategoryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_initPath_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryProperties__new_2 i64 i64 -> i64
fn RootStoreCategoryProperties__new_2 (p_transformInfoInterface p_categoryAbPath)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryAbPath = (jI p_categoryAbPath)
    (RootStoreCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryProperties) (deref jsize_RootStoreCategoryProperties))
    (RootStoreCategoryProperties__init_2 (deref this) p_transformInfoInterface p_categoryAbPath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryProperties__init_b_2 i64 i64 i64 -> i64
fn RootStoreCategoryProperties__init_b_2 (this p_transformInfoInterface p_node)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__initFields this)
    (RootStoreCategoryProperties__uset_transformInfoInterface this (deref l_transformInfoInterface))
    local l_categoryPath : i64 = (CategoryUtil__s_getNameFromNode_1__hO__xNode (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_abPath this (AbPath__new_2 (deref l_categoryPath) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_category this (jm_getNameFromPath_1__hS (RootStoreCategoryProperties__uget_pathData this) (deref l_categoryPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (RootStoreCategoryProperties__uget_category this)))
        (RootStoreCategoryProperties__uset_isRealRoot this 1:i64)
        (RootStoreCategoryProperties__uset_category this (jgetf_ROOTCATEGORY (CategoryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_initPath_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryProperties__new_b_2 i64 i64 -> i64
fn RootStoreCategoryProperties__new_b_2 (p_transformInfoInterface p_node)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    (RootStoreCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryProperties) (deref jsize_RootStoreCategoryProperties))
    (RootStoreCategoryProperties__init_b_2 (deref this) p_transformInfoInterface p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryProperties__init_c_2 i64 i64 i64 -> i64
fn RootStoreCategoryProperties__init_c_2 (this p_transformInfoInterface p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__initFields this)
    (RootStoreCategoryProperties__uset_transformInfoInterface this (deref l_transformInfoInterface))
    local l_categoryPath : i64 = (jr_newString1 (jm_get_1__hS (deref l_categoryPropertiesHashMap) (jgetf_NAME (CategoryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_abPath this (AbPath__new_2 (deref l_categoryPath) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_category this (jm_getNameFromPath_1__hS (RootStoreCategoryProperties__uget_pathData this) (deref l_categoryPath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (RootStoreCategoryProperties__uget_category this)))
        (RootStoreCategoryProperties__uset_isRealRoot this 1:i64)
        (RootStoreCategoryProperties__uset_category this (jgetf_ROOTCATEGORY (CategoryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_initPath_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_log_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryProperties__new_c_2 i64 i64 -> i64
fn RootStoreCategoryProperties__new_c_2 (p_transformInfoInterface p_categoryPropertiesHashMap)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    (RootStoreCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreCategoryProperties) (deref jsize_RootStoreCategoryProperties))
    (RootStoreCategoryProperties__init_c_2 (deref this) p_transformInfoInterface p_categoryPropertiesHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreCategoryProperties__m_initPath_0 i64 -> i64
fn RootStoreCategoryProperties__m_initPath_0 (this)
    returning i64
    let this = (jI this)
    local l_transformInfoHttpStoreInterface : i64 = (RootStoreCategoryProperties__uget_transformInfoInterface this)
    local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_transformInfoHttpStoreInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_postPath : i64 = (jr_concat (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface)) (jm_getCategoryPath_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_httpServletRequest : i64 = (jm_getRequest_0 (jm_getPageContext_0 (deref l_transformInfoHttpStoreInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreCategoryProperties__uset_webAppAbPath this (AbPath__new_2 (jr_concat (jr_strOf (jm_getContextPath_0 (deref l_httpServletRequest))) (deref l_postPath)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRootFilePath_1__hO__xAbPath this (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (deref l_postPath)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootStoreCategoryProperties__m_isRealRoot_0 i64 -> i64
fn RootStoreCategoryProperties__m_isRealRoot_0 (this)
    returning i64
    let this = (jI this)
    return (RootStoreCategoryProperties__uget_isRealRoot this)
# jsig RootStoreCategoryProperties__m_isRoot_0 i64 -> i64
fn RootStoreCategoryProperties__m_isRoot_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RootStoreCategoryProperties__m_getKey_0 i64 -> i64
fn RootStoreCategoryProperties__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getValue_0 this)
# jsig RootStoreCategoryProperties__m_setPath_1__pO__xAbPath i64 i64 -> i64
fn RootStoreCategoryProperties__m_setPath_1__pO__xAbPath (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    (RootStoreCategoryProperties__uset_abPath this (deref l_path))
    return 0:i64
# jsig RootStoreCategoryProperties__m_setRootFilePath_1__pO__xAbPath i64 i64 -> i64
fn RootStoreCategoryProperties__m_setRootFilePath_1__pO__xAbPath (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (RootStoreCategoryProperties__uset_fileAbPath this (deref l_value))
    return 0:i64
# jsig RootStoreCategoryProperties__m_getRootFilePath_0 i64 -> i64
fn RootStoreCategoryProperties__m_getRootFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (RootStoreCategoryProperties__uget_fileAbPath this)
# jsig RootStoreCategoryProperties__m_getValue_0 i64 -> i64
fn RootStoreCategoryProperties__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (RootStoreCategoryProperties__uget_category this)
# jsig RootStoreCategoryProperties__m_getWebAppPath_0 i64 -> i64
fn RootStoreCategoryProperties__m_getWebAppPath_0 (this)
    returning i64
    let this = (jI this)
    return (RootStoreCategoryProperties__uget_webAppAbPath this)
# jsig RootStoreCategoryProperties__m_getPath_1__pO__xCategoryHierarchyInterface i64 i64 -> i64
fn RootStoreCategoryProperties__m_getPath_1__pO__xCategoryHierarchyInterface (this p_categoryHierarchyInterface)
    returning i64
    let this = (jI this)
    let p_categoryHierarchyInterface = (jI p_categoryHierarchyInterface)
    local l_categoryHierarchyInterface : i64 = p_categoryHierarchyInterface
    return (RootStoreCategoryProperties__uget_abPath this)
# jsig RootStoreCategoryProperties__m_getFileName_0 i64 -> i64
fn RootStoreCategoryProperties__m_getFileName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_concat (jr_strOf (jm_getValue_0 this)) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0))) (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0)))
# jsig RootStoreCategoryProperties__m_setValue_1__pS i64 i64 -> i64
fn RootStoreCategoryProperties__m_setValue_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (RootStoreCategoryProperties__uset_category this (deref l_value))
    return 0:i64
# jsig RootStoreCategoryProperties__m_isValid_0 i64 -> i64
fn RootStoreCategoryProperties__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig RootStoreCategoryProperties__m_toHashMap_0 i64 -> i64
fn RootStoreCategoryProperties__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_categoryHashMap) (jgetf_NAME (CategoryData__s_getInstance_0)) (jm_getValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryHashMap)
# jsig RootStoreCategoryProperties__m_toVector_0 i64 -> i64
fn RootStoreCategoryProperties__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_categoryVector) (jm_getValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryVector)
# jsig RootStoreCategoryProperties__m_toValidationInfoDoc_0 i64 -> i64
fn RootStoreCategoryProperties__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RootStoreCategoryProperties__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn RootStoreCategoryProperties__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig RootStoreCategoryProperties__m_validationInfo_0 i64 -> i64
fn RootStoreCategoryProperties__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RootStoreCategoryProperties__m_log_0 i64 -> i64
fn RootStoreCategoryProperties__m_log_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (RootStoreCategoryProperties__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "filePath = ")) (jm_toString_0 (RootStoreCategoryProperties__uget_fileAbPath this))) (jr_str "\x0Apath = ")) (jm_toString_0 (RootStoreCategoryProperties__uget_abPath this))) (jr_str "\x0Acategory = ")) (RootStoreCategoryProperties__uget_category this))) this (jr_str "log()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

