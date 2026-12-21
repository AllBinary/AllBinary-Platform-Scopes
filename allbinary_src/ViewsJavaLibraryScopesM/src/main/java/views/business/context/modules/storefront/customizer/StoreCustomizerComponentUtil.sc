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
# jpackage views.business.context.modules.storefront.customizer
# jclass StoreCustomizerComponentUtil extends Object
# jfield StoreCustomizerComponentUtil logUtil
global StoreCustomizerComponentUtil__sinit = 0:i64
global StoreCustomizerComponentUtil__sv_instance = 0:i64
# jsig StoreCustomizerComponentUtil__sget_instance -> i64
fn StoreCustomizerComponentUtil__sget_instance ()
    returning i64
    (StoreCustomizerComponentUtil__clinit)
    return (deref StoreCustomizerComponentUtil__sv_instance)
# jsig StoreCustomizerComponentUtil__sset_instance i64 -> i64
fn StoreCustomizerComponentUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreCustomizerComponentUtil__clinit)
    StoreCustomizerComponentUtil__sv_instance = v
    return v
# jsig StoreCustomizerComponentUtil__clinit -> i64
fn StoreCustomizerComponentUtil__clinit ()
    returning i64
    if ((deref StoreCustomizerComponentUtil__sinit) != 0:i64)
        return 0:i64
    StoreCustomizerComponentUtil__sinit = 1:i64
    (Object__clinit)
    StoreCustomizerComponentUtil__sv_instance = (StoreCustomizerComponentUtil__new_0)
    return 0:i64
# jsig StoreCustomizerComponentUtil__initFields i64 -> i64
fn StoreCustomizerComponentUtil__initFields (this)
    returning i64
    let this = (jI this)
    (StoreCustomizerComponentUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreCustomizerComponentUtil__s_getInstance_0 -> i64
fn StoreCustomizerComponentUtil__s_getInstance_0 ()
    returning i64
    (StoreCustomizerComponentUtil__clinit)
    return (StoreCustomizerComponentUtil__sget_instance)
# jsig StoreCustomizerComponentUtil__init_0 i64 -> i64
fn StoreCustomizerComponentUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreCustomizerComponentUtil__initFields this)
    return 0:i64
# jsig StoreCustomizerComponentUtil__new_0 -> i64
fn StoreCustomizerComponentUtil__new_0 ()
    returning i64
    (StoreCustomizerComponentUtil__clinit)
    local this : i64 = (jnew (deref jcid_StoreCustomizerComponentUtil) (deref jsize_StoreCustomizerComponentUtil))
    (StoreCustomizerComponentUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreCustomizerComponentUtil__m_generate_2__pOO__xAbeClientInformationInterface_TransformInfoInterface i64 i64 i64 -> i64
fn StoreCustomizerComponentUtil__m_generate_2__pOO__xAbeClientInformationInterface_TransformInfoInterface (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreCustomizerComponentUtil__uget_logUtil this) (jr_concat (jr_str "Generating Modified Views For: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "generateModifiedViews()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_customizerUtil : i64 = (CustomizerUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allCustomizedViews : i64 = (jm_getTransformInfoObjectConfigGroupComponentNodes_1__hO__xTransformInfoInterface (deref l_customizerUtil) (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_allCustomizedViews))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70659 : bool = true
    loop ()
        if (not (deref jfirst_N70659))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70659 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextTransformInfoInterface : i64 = (jm_get_1__hI (deref l_allCustomizedViews) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_allViewsToBeModified : i64 = (jm_getTransformInfoObjectConfigComponentNodesToCustomize_2__hOO__xTransformInfoInterface_TransformInfo (deref l_customizerUtil) (deref l_transformInfoInterface) (deref l_nextTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreCustomizerComponentUtil__uget_logUtil this) (jr_concat (jr_str "View or component that was modified by a Customizer: ") (jm_getName_0 (deref l_nextTransformInfoInterface))) this (jr_str "generateModifiedViews()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_generate_3__hOOO__xAbeClientInformationInterface_TransformInfoInterface_BasicArrayList this (deref l_abeClientInformation) (deref l_transformInfoInterface) (deref l_allViewsToBeModified))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig StoreCustomizerComponentUtil__m_generate_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_BasicArrayList i64 i64 i64 i64 -> i64
fn StoreCustomizerComponentUtil__m_generate_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_BasicArrayList (this p_abeClientInformation p_transformInfoInterface p_allViewsToBeModifiedVector)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_allViewsToBeModifiedVector = (jI p_allViewsToBeModifiedVector)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_allViewsToBeModifiedVector : i64 = p_allViewsToBeModifiedVector
    local l_customizerUtil : i64 = (CustomizerUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_allViewsToBeModifiedVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71236 : bool = true
    loop ()
        if (not (deref jfirst_N71236))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71236 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextTransformInfoInterface : i64 = (jm_get_1__hI (deref l_allViewsToBeModifiedVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_specifiedTransformInfoInterface : i64 = (jm_getTransformInfoInterfaceToCustomize_2__hOO__xTransformInfoInterface_TransformInfo (deref l_customizerUtil) (deref l_transformInfoInterface) (deref l_nextTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreCustomizerComponentUtil__uget_logUtil this) (jr_concat (jr_str "Retrieved: ") (jm_getName_0 (deref l_specifiedTransformInfoInterface))) this (jr_str "generateModifiedViews()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_generate_3__hOOO__xAbeClientInformationInterface_TransformInfo_TransformInfoInterface (TransformGeneratorUtil__s_getInstance_0) (deref l_abeClientInformation) (deref l_nextTransformInfoInterface) (deref l_specifiedTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

