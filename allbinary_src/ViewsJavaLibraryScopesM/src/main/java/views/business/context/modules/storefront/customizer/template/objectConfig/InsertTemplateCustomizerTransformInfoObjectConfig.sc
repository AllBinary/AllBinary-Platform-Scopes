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
# jclass InsertTemplateCustomizerTransformInfoObjectConfig extends NoTemplateTransformInfoObjectConfig
# jfield InsertTemplateCustomizerTransformInfoObjectConfig logUtil
global InsertTemplateCustomizerTransformInfoObjectConfig__sinit = 0:i64
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__clinit -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__clinit ()
    returning i64
    if ((deref InsertTemplateCustomizerTransformInfoObjectConfig__sinit) != 0:i64)
        return 0:i64
    InsertTemplateCustomizerTransformInfoObjectConfig__sinit = 1:i64
    (NoTemplateTransformInfoObjectConfig__clinit)
    return 0:i64
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__initFields i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__initFields (this)
    returning i64
    let this = (jI this)
    (InsertTemplateCustomizerTransformInfoObjectConfig__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__init_1 i64 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (NoTemplateTransformInfoObjectConfig__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InsertTemplateCustomizerTransformInfoObjectConfig__initFields this)
    return 0:i64
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__new_1 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (InsertTemplateCustomizerTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_InsertTemplateCustomizerTransformInfoObjectConfig) (deref jsize_InsertTemplateCustomizerTransformInfoObjectConfig))
    (InsertTemplateCustomizerTransformInfoObjectConfig__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__init_2 i64 i64 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__init_2 (this p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (NoTemplateTransformInfoObjectConfig__init_2 this (deref l_transformInfoInterface) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InsertTemplateCustomizerTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hU this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__new_2 i64 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__new_2 (p_transformInfoInterface p_document)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    (InsertTemplateCustomizerTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_InsertTemplateCustomizerTransformInfoObjectConfig) (deref jsize_InsertTemplateCustomizerTransformInfoObjectConfig))
    (InsertTemplateCustomizerTransformInfoObjectConfig__init_2 (deref this) p_transformInfoInterface p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__init_3 i64 i64 i64 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__init_3 (this p_transformInfoInterface p_name p_type)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    (NoTemplateTransformInfoObjectConfig__init_3 this (deref l_transformInfoInterface) (deref l_name) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InsertTemplateCustomizerTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hU this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__new_3 i64 i64 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__new_3 (p_transformInfoInterface p_name p_type)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    (InsertTemplateCustomizerTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_InsertTemplateCustomizerTransformInfoObjectConfig) (deref jsize_InsertTemplateCustomizerTransformInfoObjectConfig))
    (InsertTemplateCustomizerTransformInfoObjectConfig__init_3 (deref this) p_transformInfoInterface p_name p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InsertTemplateCustomizerTransformInfoObjectConfig__m_set_1__pS i64 i64 -> i64
fn InsertTemplateCustomizerTransformInfoObjectConfig__m_set_1__pS (this p_aParentViewName)
    returning i64
    let this = (jI this)
    let p_aParentViewName = (jI p_aParentViewName)
    local l_aParentViewName : i64 = p_aParentViewName
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InsertTemplateCustomizerTransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Setting: ") (deref l_aParentViewName)) this (jr_str "set()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_document : i64 = (jm_toXmlDoc_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_parentComponentsNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (TransformInfosData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_parentComponentsNodeList) != 0:i64))) and (jt (jb ((jm_getLength_0 (deref l_parentComponentsNodeList)) > 0:i64))))))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InsertTemplateCustomizerTransformInfoObjectConfig__uget_logUtil this) (jr_str "Replacing") this (jr_str "set()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_componentNode : i64 = (jm_item_1__hI (jm_getChildNodes_0 (jm_item_1__hI (deref l_parentComponentsNodeList) 0:i64)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_componentNode) != 0:i64)))
            (jm_removeChild_1__hO__xNode (deref l_document) (deref l_componentNode))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_appendChild_1__hU (jm_item_1__hI (deref l_parentComponentsNodeList) 0:i64) (jm_toXmlNode_1__hO__xDocument (TransformInfoDomNodeView__new_1 (deref l_aParentViewName)) (deref l_document)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InsertTemplateCustomizerTransformInfoObjectConfig__uget_logUtil this) (jr_str "Setting") this (jr_str "set()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_objectConfigNode : i64 = (jm_item_1__hI (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0))) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_parentComponentsNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (TransformInfosData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendChild_1__hO__xNode (deref l_objectConfigNode) (deref l_parentComponentsNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_transformInfoDomNodeView : i64 = (TransformInfoDomNodeView__new_1 (deref l_aParentViewName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendChild_1__hU (deref l_parentComponentsNode) (jm_toXmlNode_1__hO__xDocument (deref l_transformInfoDomNodeView) (deref l_document)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

