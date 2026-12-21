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
# jpackage org.allbinary.business.category.hierarchy
# jclass CategoryHierarchy extends Object implements CategoryHierarchyInterface
# jfield CategoryHierarchy rootCategoryInterface parentCategoryInterface level
global CategoryHierarchy__sinit = 0:i64
# jsig CategoryHierarchy__clinit -> i64
fn CategoryHierarchy__clinit ()
    returning i64
    if ((deref CategoryHierarchy__sinit) != 0:i64)
        return 0:i64
    CategoryHierarchy__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryHierarchy__initFields i64 -> i64
fn CategoryHierarchy__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryHierarchy__init_2 i64 i64 i64 -> i64
fn CategoryHierarchy__init_2 (this p_rootCategoryInterface p_parentCategoryInterface)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryHierarchy__initFields this)
    (CategoryHierarchy__uset_level this 0:i64)
    (jm_setRoot_1__hO__xCategoryInterface this (deref l_rootCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setParent_1__hO__xCategoryInterface this (deref l_parentCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryHierarchy__new_2 i64 i64 -> i64
fn CategoryHierarchy__new_2 (p_rootCategoryInterface p_parentCategoryInterface)
    returning i64
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    (CategoryHierarchy__clinit)
    local this : i64 = (jnew (deref jcid_CategoryHierarchy) (deref jsize_CategoryHierarchy))
    (CategoryHierarchy__init_2 (deref this) p_rootCategoryInterface p_parentCategoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryHierarchy__init_3 i64 i64 i64 i64 -> i64
fn CategoryHierarchy__init_3 (this p_rootCategoryInterface p_parentCategoryInterface p_level)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_level = (jI p_level)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_level : i64 = p_level
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryHierarchy__initFields this)
    (CategoryHierarchy__uset_level this (deref l_level))
    (jm_setRoot_1__hO__xCategoryInterface this (deref l_rootCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setParent_1__hO__xCategoryInterface this (deref l_parentCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryHierarchy__new_3 i64 i64 i64 -> i64
fn CategoryHierarchy__new_3 (p_rootCategoryInterface p_parentCategoryInterface p_level)
    returning i64
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_level = (jI p_level)
    (CategoryHierarchy__clinit)
    local this : i64 = (jnew (deref jcid_CategoryHierarchy) (deref jsize_CategoryHierarchy))
    (CategoryHierarchy__init_3 (deref this) p_rootCategoryInterface p_parentCategoryInterface p_level)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryHierarchy__init_b_3 i64 i64 i64 i64 -> i64
fn CategoryHierarchy__init_b_3 (this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryHierarchy__initFields this)
    local l_levelString : i64 = (jm_getNonNull_1__hO__xString (StringUtil__s_getInstance_0) (jm_get_1__hS (deref l_categoryPropertiesHashMap) (jgetf_LEVEL (CategoryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryHierarchy__uset_level this (jm_intValue_0 (Integer__s_valueOfString_1 (deref l_levelString))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRoot_1__hO__xCategoryInterface this (deref l_rootCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setParent_1__hO__xCategoryInterface this (deref l_parentCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryHierarchy__new_b_3 i64 i64 i64 -> i64
fn CategoryHierarchy__new_b_3 (p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap)
    returning i64
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    (CategoryHierarchy__clinit)
    local this : i64 = (jnew (deref jcid_CategoryHierarchy) (deref jsize_CategoryHierarchy))
    (CategoryHierarchy__init_b_3 (deref this) p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryHierarchy__m_getLevel_0 i64 -> i64
fn CategoryHierarchy__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (CategoryHierarchy__uget_level this)
# jsig CategoryHierarchy__m_getLevelString_0 i64 -> i64
fn CategoryHierarchy__m_getLevelString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_strOfLong (CategoryHierarchy__uget_level this))
# jsig CategoryHierarchy__m_setLevel_1__pI i64 i64 -> i64
fn CategoryHierarchy__m_setLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (CategoryHierarchy__uset_level this (deref l_level))
    return 0:i64
# jsig CategoryHierarchy__m_setParent_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryHierarchy__m_setParent_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (CategoryHierarchy__uset_parentCategoryInterface this (deref l_categoryInterface))
    return 0:i64
# jsig CategoryHierarchy__m_setRoot_1__pO__xCategoryInterface i64 i64 -> i64
fn CategoryHierarchy__m_setRoot_1__pO__xCategoryInterface (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (CategoryHierarchy__uset_rootCategoryInterface this (deref l_categoryInterface))
    return 0:i64
# jsig CategoryHierarchy__m_getRoot_0 i64 -> i64
fn CategoryHierarchy__m_getRoot_0 (this)
    returning i64
    let this = (jI this)
    return (CategoryHierarchy__uget_rootCategoryInterface this)
# jsig CategoryHierarchy__m_getParent_0 i64 -> i64
fn CategoryHierarchy__m_getParent_0 (this)
    returning i64
    let this = (jI this)
    return (CategoryHierarchy__uget_parentCategoryInterface this)

