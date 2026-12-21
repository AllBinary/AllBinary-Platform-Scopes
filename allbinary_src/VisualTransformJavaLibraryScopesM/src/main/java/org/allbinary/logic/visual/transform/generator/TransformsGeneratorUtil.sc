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
# jclass TransformsGeneratorUtil extends Object
# jfield TransformsGeneratorUtil logUtil
global TransformsGeneratorUtil__sinit = 0:i64
global TransformsGeneratorUtil__sv_instance = 0:i64
# jsig TransformsGeneratorUtil__sget_instance -> i64
fn TransformsGeneratorUtil__sget_instance ()
    returning i64
    (TransformsGeneratorUtil__clinit)
    return (deref TransformsGeneratorUtil__sv_instance)
# jsig TransformsGeneratorUtil__sset_instance i64 -> i64
fn TransformsGeneratorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformsGeneratorUtil__clinit)
    TransformsGeneratorUtil__sv_instance = v
    return v
# jsig TransformsGeneratorUtil__clinit -> i64
fn TransformsGeneratorUtil__clinit ()
    returning i64
    if ((deref TransformsGeneratorUtil__sinit) != 0:i64)
        return 0:i64
    TransformsGeneratorUtil__sinit = 1:i64
    (Object__clinit)
    TransformsGeneratorUtil__sv_instance = (TransformsGeneratorUtil__new_0)
    return 0:i64
# jsig TransformsGeneratorUtil__initFields i64 -> i64
fn TransformsGeneratorUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TransformsGeneratorUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformsGeneratorUtil__s_getInstance_0 -> i64
fn TransformsGeneratorUtil__s_getInstance_0 ()
    returning i64
    (TransformsGeneratorUtil__clinit)
    return (TransformsGeneratorUtil__sget_instance)
# jsig TransformsGeneratorUtil__init_0 i64 -> i64
fn TransformsGeneratorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformsGeneratorUtil__initFields this)
    return 0:i64
# jsig TransformsGeneratorUtil__new_0 -> i64
fn TransformsGeneratorUtil__new_0 ()
    returning i64
    (TransformsGeneratorUtil__clinit)
    local this : i64 = (jnew (deref jcid_TransformsGeneratorUtil) (deref jsize_TransformsGeneratorUtil))
    (TransformsGeneratorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformsGeneratorUtil__m_generateComponentsFromObjectConfig_3__pOOS__xAbeClientInformationInterface_TransformInfoInterface_String i64 i64 i64 i64 -> i64
fn TransformsGeneratorUtil__m_generateComponentsFromObjectConfig_3__pOOS__xAbeClientInformationInterface_TransformInfoInterface_String (this p_abeClientInformation p_transformInfoInterface p_group)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_group = (jI p_group)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_group : i64 = p_group
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformsGeneratorUtil__uget_logUtil this) (jr_concat (jr_str "Started Group: ") (deref l_group)) this (jr_str "generateComponentsFromObjectConfig(2)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoObjectConfigInterface : i64 = (jm_getObjectConfigInterface_0 (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jm_generateComponentsFromObjectConfig_4__hOOOS__xAbeClientInformationInterface_TransformInfoObjectConfigInterface_TransformInfoInterface_String this (deref l_abeClientInformation) (deref l_transformInfoObjectConfigInterface) (deref l_transformInfoInterface) (deref l_group))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformsGeneratorUtil__uget_logUtil this) (jr_concat (jr_str "End Group: ") (deref l_group)) this (jr_str "generateComponentsFromObjectConfig(2)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_result)
# jsig TransformsGeneratorUtil__m_generateComponentsFromObjectConfig_4__pOOOS__xAbeClientInformationInterface_TransformInfoObjectConfigInterface_TransformInfoInterface_String i64 i64 i64 i64 i64 -> i64
fn TransformsGeneratorUtil__m_generateComponentsFromObjectConfig_4__pOOOS__xAbeClientInformationInterface_TransformInfoObjectConfigInterface_TransformInfoInterface_String (this p_abeClientInformation p_transformInfoObjectConfigInterface p_transformInfoInterface p_group)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoObjectConfigInterface = (jI p_transformInfoObjectConfigInterface)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_group = (jI p_group)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoObjectConfigInterface : i64 = p_transformInfoObjectConfigInterface
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_group : i64 = p_group
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformsGeneratorUtil__uget_logUtil this) (jr_concat (jr_str "Started Group: ") (deref l_group)) this (jr_str "generateComponentsFromObjectConfig()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoObjectConfigComponentVector : i64 = (jm_getTransformsGroup_1__hS (deref l_transformInfoObjectConfigInterface) (deref l_group))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Processing "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_transformInfoObjectConfigComponentVector)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Components Group: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_group))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformsGeneratorUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "generateComponentsFromObjectConfig()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_size_0 (deref l_transformInfoObjectConfigComponentVector)) < 1:i64)))
        (jthrow (Exception__new_1 (jr_str "No Pages Generated For Template.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_size : i64 = (jm_size_0 (deref l_transformInfoObjectConfigComponentVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70744 : bool = true
    loop ()
        if (not (deref jfirst_N70744))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70744 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_transformInfoObjectConfigComponent : i64 = (jm_get_1__hI (deref l_transformInfoObjectConfigComponentVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_generate_3__hOOO__xAbeClientInformationInterface_TransformInfoDomNode_TransformInfoInterface (TransformGeneratorUtil__s_getInstance_0) (deref l_abeClientInformation) (deref l_transformInfoObjectConfigComponent) (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformsGeneratorUtil__uget_logUtil this) (jr_concat (jr_str "Done Group: ") (deref l_group)) this (jr_str "generateComponentsFromObjectConfig()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "<!-- Generated all template views successfully for View: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "-->"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

