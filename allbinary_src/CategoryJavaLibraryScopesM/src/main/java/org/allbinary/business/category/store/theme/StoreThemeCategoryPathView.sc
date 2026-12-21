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
# jclass StoreThemeCategoryPathView extends CategoryView implements DomNodeInterface
global StoreThemeCategoryPathView__sinit = 0:i64
# jsig StoreThemeCategoryPathView__clinit -> i64
fn StoreThemeCategoryPathView__clinit ()
    returning i64
    if ((deref StoreThemeCategoryPathView__sinit) != 0:i64)
        return 0:i64
    StoreThemeCategoryPathView__sinit = 1:i64
    (CategoryView__clinit)
    return 0:i64
# jsig StoreThemeCategoryPathView__initFields i64 -> i64
fn StoreThemeCategoryPathView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreThemeCategoryPathView__init_1 i64 i64 -> i64
fn StoreThemeCategoryPathView__init_1 (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (CategoryView__init_1 this (deref l_categoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategoryPathView__initFields this)
    return 0:i64
# jsig StoreThemeCategoryPathView__new_1 i64 -> i64
fn StoreThemeCategoryPathView__new_1 (p_categoryInterface)
    returning i64
    let p_categoryInterface = (jI p_categoryInterface)
    (StoreThemeCategoryPathView__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategoryPathView) (deref jsize_StoreThemeCategoryPathView))
    (StoreThemeCategoryPathView__init_1 (deref this) p_categoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategoryPathView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreThemeCategoryPathView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (CategoryView__m_toXmlNode_1__hO__xDocument this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeThemeCategoryInterface : i64 = (jm_getCategoryInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_themeArray : i64 = (jm_toArray_0 (jm_getThemes_0 (deref l_storeThemeCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_themeArray))
    local l_i : i64 = 0:i64
    local jfirst_N69909 : bool = true
    loop ()
        if (not (deref jfirst_N69909))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N69909 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_themeValidation : i64 = (jr_aget (deref l_themeArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_domNodeInterface : i64 = (ThemePropertiesView__new_1 (deref l_themeValidation))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_domNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

