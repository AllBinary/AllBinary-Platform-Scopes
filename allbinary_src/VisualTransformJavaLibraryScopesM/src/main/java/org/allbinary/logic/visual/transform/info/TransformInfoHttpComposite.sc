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
# jpackage org.allbinary.logic.visual.transform.info
# jclass TransformInfoHttpComposite extends Object
# jfield TransformInfoHttpComposite logUtil commonStrings transformInfoInterface
global TransformInfoHttpComposite__sinit = 0:i64
# jsig TransformInfoHttpComposite__clinit -> i64
fn TransformInfoHttpComposite__clinit ()
    returning i64
    if ((deref TransformInfoHttpComposite__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpComposite__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoHttpComposite__initFields i64 -> i64
fn TransformInfoHttpComposite__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoHttpComposite__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpComposite__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpComposite__init_1 i64 i64 -> i64
fn TransformInfoHttpComposite__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpComposite__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoHttpComposite__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (TransformInfoHttpComposite__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (TransformInfoHttpComposite__uset_transformInfoInterface this (deref l_transformInfoInterface))
    return 0:i64
# jsig TransformInfoHttpComposite__new_1 i64 -> i64
fn TransformInfoHttpComposite__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TransformInfoHttpComposite__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpComposite) (deref jsize_TransformInfoHttpComposite))
    (TransformInfoHttpComposite__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpComposite__m_getTransformInfoInterface_0 i64 -> i64
fn TransformInfoHttpComposite__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoHttpComposite__uget_transformInfoInterface this)
# jsig TransformInfoHttpComposite__m_getWeblisketSession_0 i64 -> i64
fn TransformInfoHttpComposite__m_getWeblisketSession_0 (this)
    returning i64
    let this = (jI this)
    return (WeblisketSession__new_2 (jm_getPropertiesHashMap_0 this) (jm_getPageContext_0 this))
# jsig TransformInfoHttpComposite__m_getPageContext_0 i64 -> i64
fn TransformInfoHttpComposite__m_getPageContext_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPageContext_0 (TransformInfoHttpComposite__uget_transformInfoInterface this))
# jsig TransformInfoHttpComposite__m_getPropertiesHashMap_0 i64 -> i64
fn TransformInfoHttpComposite__m_getPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getPropertiesHashMap_0 (TransformInfoHttpComposite__uget_transformInfoInterface this))

