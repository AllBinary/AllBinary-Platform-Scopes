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
# jclass StoreThemeCategoryView extends CategoryView implements DomNodeInterface
global StoreThemeCategoryView__sinit = 0:i64
# jsig StoreThemeCategoryView__clinit -> i64
fn StoreThemeCategoryView__clinit ()
    returning i64
    if ((deref StoreThemeCategoryView__sinit) != 0:i64)
        return 0:i64
    StoreThemeCategoryView__sinit = 1:i64
    (CategoryView__clinit)
    return 0:i64
# jsig StoreThemeCategoryView__initFields i64 -> i64
fn StoreThemeCategoryView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreThemeCategoryView__init_1 i64 i64 -> i64
fn StoreThemeCategoryView__init_1 (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (CategoryView__init_1 this (deref l_categoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategoryView__initFields this)
    return 0:i64
# jsig StoreThemeCategoryView__new_1 i64 -> i64
fn StoreThemeCategoryView__new_1 (p_categoryInterface)
    returning i64
    let p_categoryInterface = (jI p_categoryInterface)
    (StoreThemeCategoryView__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategoryView) (deref jsize_StoreThemeCategoryView))
    (StoreThemeCategoryView__init_1 (deref this) p_categoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategoryView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreThemeCategoryView__m_toXmlNode_1__pO__xDocument (this p_document)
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
    local l_themeValidationArray : i64 = (jm_toArray_0 (jm_getThemes_0 (deref l_storeThemeCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Arrays__s_sort_2__hAO__xThemeValidationA_ThemeComparator (deref l_themeValidationArray) (ThemeComparator__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_themeValidationArray))
    local l_index : i64 = 0:i64
    local jfirst_N69871 : bool = true
    loop ()
        if (not (deref jfirst_N69871))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69871 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_themeValidation : i64 = (jr_aget (deref l_themeValidationArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_themeValidation) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

