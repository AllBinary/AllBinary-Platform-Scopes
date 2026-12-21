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
# jpackage org.allbinary.business.category.properties.root.store.theme
# jclass RootStoreThemeCategoryProperties extends RootStoreCategoryProperties
global RootStoreThemeCategoryProperties__sinit = 0:i64
# jsig RootStoreThemeCategoryProperties__clinit -> i64
fn RootStoreThemeCategoryProperties__clinit ()
    returning i64
    if ((deref RootStoreThemeCategoryProperties__sinit) != 0:i64)
        return 0:i64
    RootStoreThemeCategoryProperties__sinit = 1:i64
    (RootStoreCategoryProperties__clinit)
    return 0:i64
# jsig RootStoreThemeCategoryProperties__initFields i64 -> i64
fn RootStoreThemeCategoryProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RootStoreThemeCategoryProperties__init_1 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (RootStoreCategoryProperties__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreThemeCategoryProperties__initFields this)
    return 0:i64
# jsig RootStoreThemeCategoryProperties__new_1 i64 -> i64
fn RootStoreThemeCategoryProperties__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (RootStoreThemeCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreThemeCategoryProperties) (deref jsize_RootStoreThemeCategoryProperties))
    (RootStoreThemeCategoryProperties__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreThemeCategoryProperties__init_2 i64 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__init_2 (this p_transformInfoInterface p_abPath)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_abPath = (jI p_abPath)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_abPath : i64 = p_abPath
    (RootStoreCategoryProperties__init_2 this (deref l_transformInfoInterface) (deref l_abPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreThemeCategoryProperties__initFields this)
    return 0:i64
# jsig RootStoreThemeCategoryProperties__new_2 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__new_2 (p_transformInfoInterface p_abPath)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_abPath = (jI p_abPath)
    (RootStoreThemeCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreThemeCategoryProperties) (deref jsize_RootStoreThemeCategoryProperties))
    (RootStoreThemeCategoryProperties__init_2 (deref this) p_transformInfoInterface p_abPath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreThemeCategoryProperties__init_b_2 i64 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__init_b_2 (this p_transformInfoInterface p_node)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_node : i64 = p_node
    (RootStoreCategoryProperties__init_2 this (deref l_transformInfoInterface) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreThemeCategoryProperties__initFields this)
    return 0:i64
# jsig RootStoreThemeCategoryProperties__new_b_2 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__new_b_2 (p_transformInfoInterface p_node)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    (RootStoreThemeCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreThemeCategoryProperties) (deref jsize_RootStoreThemeCategoryProperties))
    (RootStoreThemeCategoryProperties__init_b_2 (deref this) p_transformInfoInterface p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreThemeCategoryProperties__init_c_2 i64 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__init_c_2 (this p_transformInfoInterface p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    (RootStoreCategoryProperties__init_2 this (deref l_transformInfoInterface) (deref l_categoryPropertiesHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreThemeCategoryProperties__initFields this)
    return 0:i64
# jsig RootStoreThemeCategoryProperties__new_c_2 i64 i64 -> i64
fn RootStoreThemeCategoryProperties__new_c_2 (p_transformInfoInterface p_categoryPropertiesHashMap)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    (RootStoreThemeCategoryProperties__clinit)
    local this : i64 = (jnew (deref jcid_RootStoreThemeCategoryProperties) (deref jsize_RootStoreThemeCategoryProperties))
    (RootStoreThemeCategoryProperties__init_c_2 (deref this) p_transformInfoInterface p_categoryPropertiesHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootStoreThemeCategoryProperties__m_initPath_0 i64 -> i64
fn RootStoreThemeCategoryProperties__m_initPath_0 (this)
    returning i64
    let this = (jI this)
    local l_transformInfoHttpStoreInterface : i64 = (RootStoreThemeCategoryProperties__uget_transformInfoInterface this)
    local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_transformInfoHttpStoreInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_THEMEPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_httpServletRequest : i64 = (jm_getRequest_0 (jm_getPageContext_0 (deref l_transformInfoHttpStoreInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootStoreThemeCategoryProperties__uset_webAppAbPath this (AbPath__new_2 (jr_concat (jr_strOf (jm_getContextPath_0 (deref l_httpServletRequest))) (jm_toString_0 (deref l_abPath))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRootFilePath_1__hO__xAbPath this (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (jm_toString_0 (deref l_abPath))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

