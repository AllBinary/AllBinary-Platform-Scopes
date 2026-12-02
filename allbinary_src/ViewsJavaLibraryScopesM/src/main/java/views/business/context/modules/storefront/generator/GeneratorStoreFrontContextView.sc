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
# jpackage views.business.context.modules.storefront.generator
# jclass GeneratorStoreFrontContextView extends HttpStoreComponentView
# jfield GeneratorStoreFrontContextView logUtil
global GeneratorStoreFrontContextView__sinit = 0:i64
# jsig GeneratorStoreFrontContextView__clinit -> i64
fn GeneratorStoreFrontContextView__clinit ()
    returning i64
    if ((deref GeneratorStoreFrontContextView__sinit) != 0:i64)
        return 0:i64
    GeneratorStoreFrontContextView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig GeneratorStoreFrontContextView__initFields i64 -> i64
fn GeneratorStoreFrontContextView__initFields (this)
    returning i64
    let this = (jI this)
    (GeneratorStoreFrontContextView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeneratorStoreFrontContextView__init_1 i64 i64 -> i64
fn GeneratorStoreFrontContextView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeneratorStoreFrontContextView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (GeneratorStoreFrontContextView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (GeneratorStoreFrontContextView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GeneratorStoreFrontContextView__new_1 i64 -> i64
fn GeneratorStoreFrontContextView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (GeneratorStoreFrontContextView__clinit)
    local this : i64 = (jnew (deref jcid_GeneratorStoreFrontContextView) (deref jsize_GeneratorStoreFrontContextView))
    (GeneratorStoreFrontContextView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeneratorStoreFrontContextView__m_view_1__pS i64 i64 -> i64
fn GeneratorStoreFrontContextView__m_view_1__pS (this p_group)
    returning i64
    let this = (jI this)
    let p_group = (jI p_group)
    local l_group : i64 = p_group
    local l_result : i64 = (jm_generateComponentsFromObjectConfig_3__hUUS (TransformsGeneratorUtil__s_getInstance_0) (GeneratorStoreFrontContextView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this) (deref l_group))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPEXTRAOUTPUT (LogConfigTypeFactory__s_getInstance_0))))
        return (deref l_result)
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig GeneratorStoreFrontContextView__m_view_0 i64 -> i64
fn GeneratorStoreFrontContextView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_view_1__hS this (jgetf_ALL (TransformInfosData__s_getInstance_0)))

