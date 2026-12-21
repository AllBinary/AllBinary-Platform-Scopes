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
# jpackage org.allbinary.business.category
# jclass CategoryView extends Object implements DomNodeInterface
# jfield CategoryView logUtil categoryInterface
global CategoryView__sinit = 0:i64
# jsig CategoryView__clinit -> i64
fn CategoryView__clinit ()
    returning i64
    if ((deref CategoryView__sinit) != 0:i64)
        return 0:i64
    CategoryView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryView__initFields i64 -> i64
fn CategoryView__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryView__init_1 i64 i64 -> i64
fn CategoryView__init_1 (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryView__initFields this)
    (CategoryView__uset_categoryInterface this (deref l_categoryInterface))
    return 0:i64
# jsig CategoryView__new_1 i64 -> i64
fn CategoryView__new_1 (p_categoryInterface)
    returning i64
    let p_categoryInterface = (jI p_categoryInterface)
    (CategoryView__clinit)
    local this : i64 = (jnew (deref jcid_CategoryView) (deref jsize_CategoryView))
    (CategoryView__init_1 (deref this) p_categoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryView__m_getCategoryInterface_0 i64 -> i64
fn CategoryView__m_getCategoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (CategoryView__uget_categoryInterface this)
# jsig CategoryView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CategoryView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childCategoryVector : i64 = (jm_getChildNodes_0 (CategoryView__uget_categoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CategoryView__uget_logUtil this) (jr_concat (jr_str "Number Of Children: ") (jr_strOfLong (jm_size_0 (deref l_childCategoryVector)))) this (jr_str "toXmlNode"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_size : i64 = (jm_size_0 (deref l_childCategoryVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N71105 : bool = true
    loop ()
        if (not (deref jfirst_N71105))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N71105 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (deref l_childCategoryVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryPropertiesInterface : i64 = 0:i64
        if (jt (InterfaceUtil__s_isImplemented_2__hSO__xString_Any (jr_str "CategoryPropertiesInterface") (deref l_anyType)))
            l_categoryPropertiesInterface = (deref l_anyType)
            _;
        else
            if (jt (InterfaceUtil__s_isImplemented_2__hSO__xString_Any (jr_str "CategoryInterface") (deref l_anyType)))
                local l_categoryInterface : i64 = (deref l_anyType)
                l_categoryPropertiesInterface = (jm_getProperties_0 (deref l_categoryInterface))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                local l_isImpl : i64 = (InterfaceUtil__s_viewAll_2__hUS (jr_classNameOf (deref l_anyType)) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                (jthrow (Exception__new_1 (jr_concat (jr_concat (jr_str "CategoryView found unknown object.\x0A") (jr_str "Show Testing:")) (deref l_isImpl))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_childCategoryNode : i64 = (jm_toXmlNode_1__hO__xDocument (CategoryPropertiesView__new_1 (deref l_categoryPropertiesInterface)) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_node) (deref l_childCategoryNode))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

