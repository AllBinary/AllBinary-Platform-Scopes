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
# jpackage org.allbinary.logic.visual.transform.generator
# jclass TransformGeneratorUtil extends Object
# jfield TransformGeneratorUtil logUtil
global TransformGeneratorUtil__sinit = 0:i64
global TransformGeneratorUtil__sv_instance = 0:i64
# jsig TransformGeneratorUtil__sget_instance -> i64
fn TransformGeneratorUtil__sget_instance ()
    returning i64
    (TransformGeneratorUtil__clinit)
    return (deref TransformGeneratorUtil__sv_instance)
# jsig TransformGeneratorUtil__sset_instance i64 -> i64
fn TransformGeneratorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformGeneratorUtil__clinit)
    TransformGeneratorUtil__sv_instance = v
    return v
# jsig TransformGeneratorUtil__clinit -> i64
fn TransformGeneratorUtil__clinit ()
    returning i64
    if ((deref TransformGeneratorUtil__sinit) != 0:i64)
        return 0:i64
    TransformGeneratorUtil__sinit = 1:i64
    (Object__clinit)
    TransformGeneratorUtil__sv_instance = (TransformGeneratorUtil__new_0)
    return 0:i64
# jsig TransformGeneratorUtil__initFields i64 -> i64
fn TransformGeneratorUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TransformGeneratorUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformGeneratorUtil__s_getInstance_0 -> i64
fn TransformGeneratorUtil__s_getInstance_0 ()
    returning i64
    (TransformGeneratorUtil__clinit)
    return (TransformGeneratorUtil__sget_instance)
# jsig TransformGeneratorUtil__init_0 i64 -> i64
fn TransformGeneratorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformGeneratorUtil__initFields this)
    return 0:i64
# jsig TransformGeneratorUtil__new_0 -> i64
fn TransformGeneratorUtil__new_0 ()
    returning i64
    (TransformGeneratorUtil__clinit)
    local this : i64 = (jnew (deref jcid_TransformGeneratorUtil) (deref jsize_TransformGeneratorUtil))
    (TransformGeneratorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformGeneratorUtil__m_generate_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_TransformInfoInterface i64 i64 i64 i64 -> i64
fn TransformGeneratorUtil__m_generate_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_TransformInfoInterface (this p_abeClientInformation p_transformInfoInterface p_ownerTransformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_ownerTransformInfoInterface = (jI p_ownerTransformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_ownerTransformInfoInterface : i64 = p_ownerTransformInfoInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformGeneratorUtil__uget_logUtil this) (jr_concat (jr_str "Generating View: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "generate()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_componentInterface : i64 = (jm_getInstance_3__hOSO__xAbeClientInformationInterface_String_TransformInfoInterface (TransformFactory__s_getInstance_0) (deref l_abeClientInformation) (jm_getName_0 (deref l_transformInfoInterface)) (deref l_ownerTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_view_0 (deref l_componentInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 (deref l_componentInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputOutputTypeData : i64 = (InputOutputTypeData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_indexOf_1__hS (deref l_result) (jr_str "<HTML>")) >= 0:i64)))
            (jm_put_2__hSS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jgetf_NAME (deref l_inputOutputTypeData)) (jgetf_DEFAULT (deref l_inputOutputTypeData)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_put_2__hSS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jgetf_NAME (deref l_inputOutputTypeData)) (jgetf_DEFAULT_FRAGMENT (deref l_inputOutputTypeData)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_process_1__hS (StoreFileGenerator__new_1 (jm_getTransformInfoInterface_0 (deref l_componentInterface))) (deref l_result))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformGeneratorUtil__uget_logUtil this) (jr_str "Failed to generate a view") this (jr_str "generate()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformGeneratorUtil__m_generate_3__pOOO__xAbeClientInformationInterface_TransformInfoDomNode_TransformInfoInterface i64 i64 i64 i64 -> i64
fn TransformGeneratorUtil__m_generate_3__pOOO__xAbeClientInformationInterface_TransformInfoDomNode_TransformInfoInterface (this p_abeClientInformation p_transformInfoDomNode p_ownerTransformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoDomNode = (jI p_transformInfoDomNode)
    let p_ownerTransformInfoInterface = (jI p_ownerTransformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoDomNode : i64 = p_transformInfoDomNode
    local l_ownerTransformInfoInterface : i64 = p_ownerTransformInfoInterface
    (jm_generate_3__hOUO this (deref l_abeClientInformation) (jm_getTransformInfoInterface_0 (deref l_transformInfoDomNode)) (deref l_ownerTransformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

