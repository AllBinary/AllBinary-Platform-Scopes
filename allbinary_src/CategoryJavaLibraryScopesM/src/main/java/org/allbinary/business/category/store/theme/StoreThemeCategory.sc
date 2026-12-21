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
# jclass StoreThemeCategory extends Category implements StoreThemeCategoryInterface
# jfield StoreThemeCategory transformInfoInterface themeVector
global StoreThemeCategory__sinit = 0:i64
# jsig StoreThemeCategory__clinit -> i64
fn StoreThemeCategory__clinit ()
    returning i64
    if ((deref StoreThemeCategory__sinit) != 0:i64)
        return 0:i64
    StoreThemeCategory__sinit = 1:i64
    (Category__clinit)
    return 0:i64
# jsig StoreThemeCategory__initFields i64 -> i64
fn StoreThemeCategory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreThemeCategory__init_3 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__init_3 (this p_transformInfoInterface p_categoryPropertiesFactoryInterface p_level)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    let p_level = (jI p_level)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    local l_level : i64 = p_level
    (Category__init_2 this (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategory__initFields this)
    (StoreThemeCategory__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (StoreThemeCategory__uset_themeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategory__new_3 i64 i64 i64 -> i64
fn StoreThemeCategory__new_3 (p_transformInfoInterface p_categoryPropertiesFactoryInterface p_level)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    let p_level = (jI p_level)
    (StoreThemeCategory__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategory) (deref jsize_StoreThemeCategory))
    (StoreThemeCategory__init_3 (deref this) p_transformInfoInterface p_categoryPropertiesFactoryInterface p_level)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategory__init_4 i64 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__init_4 (this p_transformInfoInterface p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    (Category__init_3 this (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategory__initFields this)
    (StoreThemeCategory__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (StoreThemeCategory__uset_themeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategory__new_4 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__new_4 (p_transformInfoInterface p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    (StoreThemeCategory__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategory) (deref jsize_StoreThemeCategory))
    (StoreThemeCategory__init_4 (deref this) p_transformInfoInterface p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategory__init_b_4 i64 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__init_b_4 (this p_transformInfoInterface p_node p_categoryPropertiesFactoryInterface p_level)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    let p_level = (jI p_level)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_node : i64 = p_node
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    local l_level : i64 = p_level
    (Category__init_2 this (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategory__initFields this)
    (StoreThemeCategory__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (StoreThemeCategory__uset_themeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addThemes_1__hO__xNode this (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategory__new_b_4 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__new_b_4 (p_transformInfoInterface p_node p_categoryPropertiesFactoryInterface p_level)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    let p_level = (jI p_level)
    (StoreThemeCategory__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategory) (deref jsize_StoreThemeCategory))
    (StoreThemeCategory__init_b_4 (deref this) p_transformInfoInterface p_node p_categoryPropertiesFactoryInterface p_level)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategory__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__init_5 (this p_transformInfoInterface p_node p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_node : i64 = p_node
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPropertiesFactoryInterface : i64 = p_categoryPropertiesFactoryInterface
    (Category__init_3 this (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategory__initFields this)
    (StoreThemeCategory__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (StoreThemeCategory__uset_themeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addThemes_1__hO__xNode this (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategory__new_5 i64 i64 i64 i64 i64 -> i64
fn StoreThemeCategory__new_5 (p_transformInfoInterface p_node p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_node = (jI p_node)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesFactoryInterface = (jI p_categoryPropertiesFactoryInterface)
    (StoreThemeCategory__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategory) (deref jsize_StoreThemeCategory))
    (StoreThemeCategory__init_5 (deref this) p_transformInfoInterface p_node p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategory__m_getTransformInfoInterface_0 i64 -> i64
fn StoreThemeCategory__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (StoreThemeCategory__uget_transformInfoInterface this)
# jsig StoreThemeCategory__m_addThemes_1__pO__xNode i64 i64 -> i64
fn StoreThemeCategory__m_addThemes_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    local l_themesNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (ThemesData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_themesNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72576 : bool = true
    loop ()
        if (not (deref jfirst_N72576))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72576 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_themeNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_themeNode)) (jgetf_NAME (ThemeData__s_getInstance_0))) == 0:i64)))
            (jm_add_1__hO__xThemeValidation (StoreThemeCategory__uget_themeVector this) (ThemeValidation__new_2 this (deref l_themeNode)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategory__m_addTheme_1__pO__xThemeValidation i64 i64 -> i64
fn StoreThemeCategory__m_addTheme_1__pO__xThemeValidation (this p_themeValidation)
    returning i64
    let this = (jI this)
    let p_themeValidation = (jI p_themeValidation)
    local l_themeValidation : i64 = p_themeValidation
    (jm_add_1__hO__xThemeValidation (StoreThemeCategory__uget_themeVector this) (deref l_themeValidation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategory__m_getThemes_0 i64 -> i64
fn StoreThemeCategory__m_getThemes_0 (this)
    returning i64
    let this = (jI this)
    return (StoreThemeCategory__uget_themeVector this)
# jsig StoreThemeCategory__m_isValid_0 i64 -> i64
fn StoreThemeCategory__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (jm_booleanValue_0 (Category__m_isValid_0 this))))
        return 0:i64
    return 1:i64
# jsig StoreThemeCategory__m_toHashMap_0 i64 -> i64
fn StoreThemeCategory__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryHashMap : i64 = (Category__m_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_categoryHashMap) (jgetf_NAME (ThemesData__s_getInstance_0)) (StoreThemeCategory__uget_themeVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryHashMap)
# jsig StoreThemeCategory__m_toVector_0 i64 -> i64
fn StoreThemeCategory__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryVector : i64 = (Category__m_toVector_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryVector)

