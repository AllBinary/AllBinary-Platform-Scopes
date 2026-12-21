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
# jclass StoreThemeCategoriesView extends Object implements DomNodeInterface
# jfield StoreThemeCategoriesView categoryInterface
global StoreThemeCategoriesView__sinit = 0:i64
# jsig StoreThemeCategoriesView__clinit -> i64
fn StoreThemeCategoriesView__clinit ()
    returning i64
    if ((deref StoreThemeCategoriesView__sinit) != 0:i64)
        return 0:i64
    StoreThemeCategoriesView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreThemeCategoriesView__initFields i64 -> i64
fn StoreThemeCategoriesView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreThemeCategoriesView__init_1 i64 i64 -> i64
fn StoreThemeCategoriesView__init_1 (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategoriesView__initFields this)
    (StoreThemeCategoriesView__uset_categoryInterface this (deref l_categoryInterface))
    return 0:i64
# jsig StoreThemeCategoriesView__new_1 i64 -> i64
fn StoreThemeCategoriesView__new_1 (p_categoryInterface)
    returning i64
    let p_categoryInterface = (jI p_categoryInterface)
    (StoreThemeCategoriesView__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategoriesView) (deref jsize_StoreThemeCategoriesView))
    (StoreThemeCategoriesView__init_1 (deref this) p_categoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategoriesView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreThemeCategoriesView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_toXmlNode_1__hO__xDocument (StoreThemeCategoryView__new_1 (StoreThemeCategoriesView__uget_categoryInterface this)) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childArray : i64 = (jm_toArray_0 (jm_getChildNodes_0 (StoreThemeCategoriesView__uget_categoryInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_childArray))
    local l_i : i64 = 0:i64
    local jfirst_N69236 : bool = true
    loop ()
        if (not (deref jfirst_N69236))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N69236 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_childCategoryInterface : i64 = (jr_aget (deref l_childArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_childCategoryNode : i64 = (jm_toXmlNode_1__hO__xDocument (StoreThemeCategoriesView__new_1 (deref l_childCategoryInterface)) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_node) (deref l_childCategoryNode))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

