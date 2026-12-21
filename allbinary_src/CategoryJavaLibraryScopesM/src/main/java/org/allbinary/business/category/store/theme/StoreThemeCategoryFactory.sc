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
# jclass StoreThemeCategoryFactory extends Object implements CategoryFactoryInterface
# jfield StoreThemeCategoryFactory logUtil commonStrings transformInfoInterface
global StoreThemeCategoryFactory__sinit = 0:i64
# jsig StoreThemeCategoryFactory__clinit -> i64
fn StoreThemeCategoryFactory__clinit ()
    returning i64
    if ((deref StoreThemeCategoryFactory__sinit) != 0:i64)
        return 0:i64
    StoreThemeCategoryFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreThemeCategoryFactory__initFields i64 -> i64
fn StoreThemeCategoryFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StoreThemeCategoryFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategoryFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__init_1 i64 i64 -> i64
fn StoreThemeCategoryFactory__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreThemeCategoryFactory__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_START (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "StoreCategoryFactory(TransformInfoInterface transformInfoInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (StoreThemeCategoryFactory__uset_transformInfoInterface this (deref l_transformInfoInterface))
    return 0:i64
# jsig StoreThemeCategoryFactory__new_1 i64 -> i64
fn StoreThemeCategoryFactory__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (StoreThemeCategoryFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreThemeCategoryFactory) (deref jsize_StoreThemeCategoryFactory))
    (StoreThemeCategoryFactory__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreThemeCategoryFactory__m_getRootInstance_0 i64 -> i64
fn StoreThemeCategoryFactory__m_getRootInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (RootStoreThemeCategoryPropertiesFactory__new_1 (StoreThemeCategoryFactory__uget_transformInfoInterface this))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_3 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_categoryPropertiesFactoryInterface) 0:i64)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getRootInstance()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getRootInstance_1__pO__xAbPath i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getRootInstance_1__pO__xAbPath (this p_categoryAbPath)
    returning i64
    let this = (jI this)
    let p_categoryAbPath = (jI p_categoryAbPath)
    local l_categoryAbPath : i64 = p_categoryAbPath
    loop ()
        local l_level : i64 = (CategoryUtil__s_getPathLevel_1__hO__xAbPath (deref l_categoryAbPath))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryPropertiesFactoryInterface : i64 = (RootStoreThemeCategoryPropertiesFactory__new_2 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_categoryAbPath))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_3 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getRootInstance(String)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getRootInstanceFromNode_1__pO__xNode i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getRootInstanceFromNode_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (RootStoreThemeCategoryPropertiesFactory__new_2 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryPath : i64 = (AbPath__new_2 (CategoryUtil__s_getNameFromNode_1__hO__xNode (deref l_node)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_level : i64 = (CategoryUtil__s_getPathLevel_1__hO__xAbPath (deref l_categoryPath))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_4 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_node) (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getRootInstance(node)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getInstance_2__pSI i64 i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getInstance_2__pSI (this p_categoryPath p_level)
    returning i64
    let this = (jI this)
    let p_categoryPath = (jI p_categoryPath)
    let p_level = (jI p_level)
    local l_categoryPath : i64 = p_categoryPath
    local l_level : i64 = p_level
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryPath))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_3 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getInstance_3__pOOS__xCategoryInterface_CategoryInterface_String i64 i64 i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getInstance_3__pOOS__xCategoryInterface_CategoryInterface_String (this p_rootCategoryInterface p_parentCategoryInterface p_categoryPath)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPath = (jI p_categoryPath)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPath : i64 = p_categoryPath
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryPath))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_4 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface , String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getInstance_2__pOI__xNode_int i64 i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getInstance_2__pOI__xNode_int (this p_node p_level)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    let p_level = (jI p_level)
    local l_node : i64 = p_node
    local l_level : i64 = p_level
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_3 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(Node, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_Node i64 i64 i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_Node (this p_rootCategoryInterface p_parentCategoryInterface p_node)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_node = (jI p_node)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_node : i64 = p_node
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_4 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, Node, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getInstance_2__pOI__xHashMap_int i64 i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getInstance_2__pOI__xHashMap_int (this p_categoryPropertiesHashMap p_level)
    returning i64
    let this = (jI this)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    let p_level = (jI p_level)
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    local l_level : i64 = p_level
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryPropertiesHashMap))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_3 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(HashMap)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreThemeCategoryFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_HashMap i64 i64 i64 i64 -> i64
fn StoreThemeCategoryFactory__m_getInstance_3__pOOO__xCategoryInterface_CategoryInterface_HashMap (this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap)
    returning i64
    let this = (jI this)
    let p_rootCategoryInterface = (jI p_rootCategoryInterface)
    let p_parentCategoryInterface = (jI p_parentCategoryInterface)
    let p_categoryPropertiesHashMap = (jI p_categoryPropertiesHashMap)
    local l_rootCategoryInterface : i64 = p_rootCategoryInterface
    local l_parentCategoryInterface : i64 = p_parentCategoryInterface
    local l_categoryPropertiesHashMap : i64 = p_categoryPropertiesHashMap
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (CategoryPropertiesFactory__new_1 (deref l_categoryPropertiesHashMap))
        if ((deref jexc) != 0:i64)
            break;
        return (StoreThemeCategory__new_4 (StoreThemeCategoryFactory__uget_transformInfoInterface this) (deref l_rootCategoryInterface) (deref l_parentCategoryInterface) (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreThemeCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreThemeCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(CategoryInterface, CategoryInterface, HashMap)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

