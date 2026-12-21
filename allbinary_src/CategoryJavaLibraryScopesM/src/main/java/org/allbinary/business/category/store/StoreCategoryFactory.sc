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
# jpackage org.allbinary.business.category.store
# jclass StoreCategoryFactory extends CategoryAbstractFactory implements CategoryFactoryInterface
# jfield StoreCategoryFactory logUtil transformInfoInterface
global StoreCategoryFactory__sinit = 0:i64
# jsig StoreCategoryFactory__clinit -> i64
fn StoreCategoryFactory__clinit ()
    returning i64
    if ((deref StoreCategoryFactory__sinit) != 0:i64)
        return 0:i64
    StoreCategoryFactory__sinit = 1:i64
    (CategoryAbstractFactory__clinit)
    return 0:i64
# jsig StoreCategoryFactory__initFields i64 -> i64
fn StoreCategoryFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StoreCategoryFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreCategoryFactory__init_1 i64 i64 -> i64
fn StoreCategoryFactory__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (CategoryAbstractFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreCategoryFactory__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreCategoryFactory__uget_logUtil this) (jgetf_START (StoreCategoryFactory__uget_commonStrings this)) this (jr_str "StoreCategoryFactory(TransformInfoInterface transformInfoInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (StoreCategoryFactory__uset_transformInfoInterface this (deref l_transformInfoInterface))
    return 0:i64
# jsig StoreCategoryFactory__new_1 i64 -> i64
fn StoreCategoryFactory__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (StoreCategoryFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreCategoryFactory) (deref jsize_StoreCategoryFactory))
    (StoreCategoryFactory__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreCategoryFactory__m_getRootInstance_0 i64 -> i64
fn StoreCategoryFactory__m_getRootInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (RootStoreCategoryPropertiesFactory__new_1 (StoreCategoryFactory__uget_transformInfoInterface this))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_1 (deref l_categoryPropertiesFactoryInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreCategoryFactory__m_getRootInstance_1__pO__xAbPath i64 i64 -> i64
fn StoreCategoryFactory__m_getRootInstance_1__pO__xAbPath (this p_categoryPath)
    returning i64
    let this = (jI this)
    let p_categoryPath = (jI p_categoryPath)
    local l_categoryPath : i64 = p_categoryPath
    loop ()
        local l_level : i64 = (CategoryUtil__s_getPathLevel_1__hO__xAbPath (deref l_categoryPath))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryPropertiesFactoryInterface : i64 = (RootStoreCategoryPropertiesFactory__new_2 (StoreCategoryFactory__uget_transformInfoInterface this) (deref l_categoryPath))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_2 (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreCategoryFactory__m_getRootInstanceFromNode_1__pO__xNode i64 i64 -> i64
fn StoreCategoryFactory__m_getRootInstanceFromNode_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    loop ()
        local l_categoryPropertiesFactoryInterface : i64 = (RootStoreCategoryPropertiesFactory__new_2 (StoreCategoryFactory__uget_transformInfoInterface this) (deref l_node))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryPath : i64 = (AbPath__new_2 (CategoryUtil__s_getNameFromNode_1__hO__xNode (deref l_node)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_level : i64 = (CategoryUtil__s_getPathLevel_1__hO__xAbPath (deref l_categoryPath))
        if ((deref jexc) != 0:i64)
            break;
        return (Category__new_2 (deref l_categoryPropertiesFactoryInterface) (deref l_level))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_ENTITYFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreCategoryFactory__uget_logUtil this) (jgetf_EXCEPTION (StoreCategoryFactory__uget_commonStrings this)) this (jr_str "getInstance(String, int)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

