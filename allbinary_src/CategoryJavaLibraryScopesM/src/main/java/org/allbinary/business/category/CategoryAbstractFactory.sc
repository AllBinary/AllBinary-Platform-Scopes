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
# jclass CategoryAbstractFactory extends Object implements CategoryFactoryInterface
# jfield CategoryAbstractFactory logUtil commonStrings
global CategoryAbstractFactory__sinit = 0:i64
# jsig CategoryAbstractFactory__clinit -> i64
fn CategoryAbstractFactory__clinit ()
    returning i64
    if ((deref CategoryAbstractFactory__sinit) != 0:i64)
        return 0:i64
    CategoryAbstractFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CategoryAbstractFactory__initFields i64 -> i64
fn CategoryAbstractFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryAbstractFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryAbstractFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__init_0 i64 -> i64
fn CategoryAbstractFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryAbstractFactory__initFields this)
    return 0:i64
# jsig CategoryAbstractFactory__new_0 -> i64
fn CategoryAbstractFactory__new_0 ()
    returning i64
    (CategoryAbstractFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryAbstractFactory) (deref jsize_CategoryAbstractFactory))
    (CategoryAbstractFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryAbstractFactory__m_getRootInstance_0 i64 -> i64
fn CategoryAbstractFactory__m_getRootInstance_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getRootInstance_1__pO__xAbPath i64 i64 -> i64
fn CategoryAbstractFactory__m_getRootInstance_1__pO__xAbPath (this p_categoryAbPath)
    returning i64
    let this = (jI this)
    let p_categoryAbPath = (jI p_categoryAbPath)
    local l_categoryAbPath : i64 = p_categoryAbPath
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getRootInstanceFromNode_1__pO__xNode i64 i64 -> i64
fn CategoryAbstractFactory__m_getRootInstanceFromNode_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getInstance_1__pS i64 i64 -> i64
fn CategoryAbstractFactory__m_getInstance_1__pS (this p_categoryName)
    returning i64
    let this = (jI this)
    let p_categoryName = (jI p_categoryName)
    local l_categoryName : i64 = p_categoryName
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryAbstractFactory__uget_logUtil this) (jgetf_START (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(String)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryName))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_1 (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryAbstractFactory__uget_logUtil this) (jgetf_EXCEPTION (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getInstance_3__pOOS__xCategoryInterface_CategoryInterface_String i64 i64 i64 i64 -> i64
fn CategoryAbstractFactory__m_getInstance_3__pOOS__xCategoryInterface_CategoryInterface_String (this p_rootCategoryInterface p_parentCategoryInterface p_categoryName)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryName = (jI p_categoryName)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryName : i64 = p_categoryName
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryAbstractFactory__uget_logUtil this) (jgetf_START (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, String)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryName))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_3 (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryAbstractFactory__uget_logUtil this) (jgetf_EXCEPTION (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface , String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getInstance_1__pO__xNode i64 i64 -> i64
fn CategoryAbstractFactory__m_getInstance_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryAbstractFactory__uget_logUtil this) (jgetf_START (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(Node)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_1 (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryAbstractFactory__uget_logUtil this) (jgetf_EXCEPTION (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(Node, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_Node i64 i64 i64 i64 -> i64
fn CategoryAbstractFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_Node (this p_rootCategoryInterface p_parentCategoryInterface p_node)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_node = (jI p_node)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_node : i64 = p_node
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryAbstractFactory__uget_logUtil this) (jgetf_START (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, Node)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_3 (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryAbstractFactory__uget_logUtil this) (jgetf_EXCEPTION (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, Node, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryAbstractFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_HashMap i64 i64 i64 i64 -> i64
fn CategoryAbstractFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_HashMap (this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryAbstractFactory__uget_logUtil this) (jgetf_START (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, HashMap)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryPropertiesHashMap))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_3 (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryAbstractFactory__uget_logUtil this) (jgetf_EXCEPTION (CategoryAbstractFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, HashMap)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

