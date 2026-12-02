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
# jclass PreviewGeneratorStoreFrontContextView extends GeneratorStoreFrontContextView
# jfield PreviewGeneratorStoreFrontContextView logUtil
global PreviewGeneratorStoreFrontContextView__sinit = 0:i64
# jsig PreviewGeneratorStoreFrontContextView__clinit -> i64
fn PreviewGeneratorStoreFrontContextView__clinit ()
    returning i64
    if ((deref PreviewGeneratorStoreFrontContextView__sinit) != 0:i64)
        return 0:i64
    PreviewGeneratorStoreFrontContextView__sinit = 1:i64
    (GeneratorStoreFrontContextView__clinit)
    return 0:i64
# jsig PreviewGeneratorStoreFrontContextView__initFields i64 -> i64
fn PreviewGeneratorStoreFrontContextView__initFields (this)
    returning i64
    let this = (jI this)
    (PreviewGeneratorStoreFrontContextView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreviewGeneratorStoreFrontContextView__init_1 i64 i64 -> i64
fn PreviewGeneratorStoreFrontContextView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (GeneratorStoreFrontContextView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreviewGeneratorStoreFrontContextView__initFields this)
    return 0:i64
# jsig PreviewGeneratorStoreFrontContextView__new_1 i64 -> i64
fn PreviewGeneratorStoreFrontContextView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (PreviewGeneratorStoreFrontContextView__clinit)
    local this : i64 = (jnew (deref jcid_PreviewGeneratorStoreFrontContextView) (deref jsize_PreviewGeneratorStoreFrontContextView))
    (PreviewGeneratorStoreFrontContextView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreviewGeneratorStoreFrontContextView__m_view_0 i64 -> i64
fn PreviewGeneratorStoreFrontContextView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jgetf_PARTIAL (TransformInfoData__s_getInstance_0)) (jr_concat (jgetf_SPACE (CommonSeps__s_getInstance_0)) (jgetf_PREVIEW (TransformInfosData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_view_1__hS this (jgetf_PREVIEW (TransformInfosData__s_getInstance_0)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PreviewGeneratorStoreFrontContextView__uget_logUtil this) (jgetf_EXCEPTION (PreviewGeneratorStoreFrontContextView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

