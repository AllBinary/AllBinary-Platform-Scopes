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
# jpackage org.allbinary.business.category.properties
# jclass CategoryPropertiesView extends Object implements DomNodeInterface
# jfield CategoryPropertiesView categoryPropertiesInterface
global CategoryPropertiesView__sinit = 0:i64
# jsig CategoryPropertiesView__clinit -> i64
fn CategoryPropertiesView__clinit ()
    returning i64
    if ((deref CategoryPropertiesView__sinit) != 0:i64)
        return 0:i64
    CategoryPropertiesView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryPropertiesView__initFields i64 -> i64
fn CategoryPropertiesView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryPropertiesView__init_1 i64 i64 -> i64
fn CategoryPropertiesView__init_1 (this p_categoryPropertiesInterface)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesInterface = (jI p_categoryPropertiesInterface)
    local l_categoryPropertiesInterface : i64 = p_categoryPropertiesInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryPropertiesView__initFields this)
    (CategoryPropertiesView__uset_categoryPropertiesInterface this (deref l_categoryPropertiesInterface))
    return 0:i64
# jsig CategoryPropertiesView__new_1 i64 -> i64
fn CategoryPropertiesView__new_1 (p_categoryPropertiesInterface)
    returning i64
    let p_categoryPropertiesInterface = (jI p_categoryPropertiesInterface)
    (CategoryPropertiesView__clinit)
    local this : i64 = (jnew (deref jcid_CategoryPropertiesView) (deref jsize_CategoryPropertiesView))
    (CategoryPropertiesView__init_1 (deref this) p_categoryPropertiesInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryPropertiesView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CategoryPropertiesView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_categoryNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newCategoryNode : i64 = (deref l_categoryNode)
    (jm_setAttribute_2__hSS (deref l_newCategoryNode) (jgetf_LABEL (CategoryData__s_getInstance_0)) (jm_getValue_0 (CategoryPropertiesView__uget_categoryPropertiesInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_categoryNode)

