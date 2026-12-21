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
# jpackage views.business.context.modules.storefront.customizer.template.objectConfig
# jclass NoTemplateTransformInfoObjectConfig extends TransformInfoObjectConfig
# jfield NoTemplateTransformInfoObjectConfig logUtil
global NoTemplateTransformInfoObjectConfig__sinit = 0:i64
# jsig NoTemplateTransformInfoObjectConfig__clinit -> i64
fn NoTemplateTransformInfoObjectConfig__clinit ()
    returning i64
    if ((deref NoTemplateTransformInfoObjectConfig__sinit) != 0:i64)
        return 0:i64
    NoTemplateTransformInfoObjectConfig__sinit = 1:i64
    (TransformInfoObjectConfig__clinit)
    return 0:i64
# jsig NoTemplateTransformInfoObjectConfig__initFields i64 -> i64
fn NoTemplateTransformInfoObjectConfig__initFields (this)
    returning i64
    let this = (jI this)
    (NoTemplateTransformInfoObjectConfig__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoTemplateTransformInfoObjectConfig__init_1 i64 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TransformInfoObjectConfig__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoTemplateTransformInfoObjectConfig__initFields this)
    return 0:i64
# jsig NoTemplateTransformInfoObjectConfig__new_1 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (NoTemplateTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_NoTemplateTransformInfoObjectConfig) (deref jsize_NoTemplateTransformInfoObjectConfig))
    (NoTemplateTransformInfoObjectConfig__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoTemplateTransformInfoObjectConfig__init_2 i64 i64 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__init_2 (this p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (TransformInfoObjectConfig__init_2 this (deref l_transformInfoInterface) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoTemplateTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hO this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoTemplateTransformInfoObjectConfig__new_2 i64 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__new_2 (p_transformInfoInterface p_document)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    (NoTemplateTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_NoTemplateTransformInfoObjectConfig) (deref jsize_NoTemplateTransformInfoObjectConfig))
    (NoTemplateTransformInfoObjectConfig__init_2 (deref this) p_transformInfoInterface p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoTemplateTransformInfoObjectConfig__init_3 i64 i64 i64 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__init_3 (this p_transformInfoInterface p_name p_type)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    (TransformInfoObjectConfig__init_3 this (deref l_transformInfoInterface) (deref l_name) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoTemplateTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hO this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoTemplateTransformInfoObjectConfig__new_3 i64 i64 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__new_3 (p_transformInfoInterface p_name p_type)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    (NoTemplateTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_NoTemplateTransformInfoObjectConfig) (deref jsize_NoTemplateTransformInfoObjectConfig))
    (NoTemplateTransformInfoObjectConfig__init_3 (deref this) p_transformInfoInterface p_name p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoTemplateTransformInfoObjectConfig__m_generate_1__pO__xDocument i64 i64 -> i64
fn NoTemplateTransformInfoObjectConfig__m_generate_1__pO__xDocument (this p_objectConfigDocument)
    returning i64
    let this = (jI this)
    let p_objectConfigDocument = (jI p_objectConfigDocument)
    local l_objectConfigDocument : i64 = p_objectConfigDocument
    local l_docString : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_objectConfigDocument))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NoTemplateTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Initial ObjectConfig: ") (deref l_docString)) this (jr_str "generate()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_storeName : i64 = (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewName : i64 = (jm_getName_0 (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_VARKEY : i64 = (jgetf_VARKEY (TransformInfoObjectConfigData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_concat (deref l_VARKEY) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_concat (deref l_VARKEY) (jgetf_OWNER (TransformInfoData__s_getInstance_0))) (deref l_viewName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pageName : i64 = (jm_getPageNameHack_2__hSS (TransformTemplateCustomizerUtil__s_getInstance_0) (jm_getName_0 (jm_getTransformInfoInterface_0 this)) (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_concat (deref l_VARKEY) (jgetf_PARTIAL (TransformInfoData__s_getInstance_0))) (deref l_pageName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_replace : i64 = (Replace__new_1 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newObjectConfigDocument : i64 = (DomDocumentHelper__s_create_1__hS (jm_all_1__hS (deref l_replace) (deref l_docString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (NoTemplateTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Final ObjectConfig: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_newObjectConfigDocument))) this (jr_str "generate()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_newObjectConfigDocument)

