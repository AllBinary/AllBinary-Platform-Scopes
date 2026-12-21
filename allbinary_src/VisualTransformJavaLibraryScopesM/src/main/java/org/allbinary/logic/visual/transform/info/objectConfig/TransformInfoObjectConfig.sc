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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig
# jclass TransformInfoObjectConfig extends Object implements TransformInfoObjectConfigInterface
# jfield TransformInfoObjectConfig logUtil commonStrings ownerTransformInfoInterface document outputTypeName
global TransformInfoObjectConfig__sinit = 0:i64
# jsig TransformInfoObjectConfig__clinit -> i64
fn TransformInfoObjectConfig__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfig__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfig__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoObjectConfig__initFields i64 -> i64
fn TransformInfoObjectConfig__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfig__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfig__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfig__init_1 i64 i64 -> i64
fn TransformInfoObjectConfig__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfig__initFields this)
    (TransformInfoObjectConfig__uset_ownerTransformInfoInterface this (deref l_transformInfoInterface))
    (jm_createDocument_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "TransformInfo: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((TransformInfoObjectConfig__uget_ownerTransformInfoInterface this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (TransformInfoObjectConfig__uget_ownerTransformInfoInterface this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "No Owner!?#@"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AConstructed with document: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "Constructor(TransformInfoInterface)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoObjectConfig__new_1 i64 -> i64
fn TransformInfoObjectConfig__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfig) (deref jsize_TransformInfoObjectConfig))
    (TransformInfoObjectConfig__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfig__init_2 i64 i64 i64 -> i64
fn TransformInfoObjectConfig__init_2 (this p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfig__initFields this)
    (TransformInfoObjectConfig__uset_ownerTransformInfoInterface this (deref l_transformInfoInterface))
    (TransformInfoObjectConfig__uset_document this (deref l_document))
    local l_node : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSU (jgetf_NAME (OutputTypeData__s_getInstance_0)) (jm_getChildNodes_0 (jm_getRootNode_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_node) != 0:i64)))
        (jm_setOutputTypeName_1__hS this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "TransformInfo: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((TransformInfoObjectConfig__uget_ownerTransformInfoInterface this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (TransformInfoObjectConfig__uget_ownerTransformInfoInterface this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "No Owner!?#@"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AConstructed with document: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "Constructor(TransformInfoInterface, Document)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoObjectConfig__new_2 i64 i64 -> i64
fn TransformInfoObjectConfig__new_2 (p_transformInfoInterface p_document)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    (TransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfig) (deref jsize_TransformInfoObjectConfig))
    (TransformInfoObjectConfig__init_2 (deref this) p_transformInfoInterface p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfig__init_3 i64 i64 i64 i64 -> i64
fn TransformInfoObjectConfig__init_3 (this p_transformInfoInterface p_name p_type)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfig__initFields this)
    (TransformInfoObjectConfig__uset_ownerTransformInfoInterface this (deref l_transformInfoInterface))
    (jm_createDocument_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_configNameAttr : i64 = (jm_createAttribute_1__hS (TransformInfoObjectConfig__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hS (deref l_configNameAttr) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigNode : i64 = (jm_item_1__hI (jm_getElementsByTagName_1__hS (TransformInfoObjectConfig__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xAttr (deref l_objectConfigNode) (deref l_configNameAttr))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "TransformInfo: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((TransformInfoObjectConfig__uget_ownerTransformInfoInterface this) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (TransformInfoObjectConfig__uget_ownerTransformInfoInterface this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "No Owner!?#@"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AConstructed with document: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "Constructor(TransformInfoInterface, name, type)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoObjectConfig__new_3 i64 i64 i64 -> i64
fn TransformInfoObjectConfig__new_3 (p_transformInfoInterface p_name p_type)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    (TransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfig) (deref jsize_TransformInfoObjectConfig))
    (TransformInfoObjectConfig__init_3 (deref this) p_transformInfoInterface p_name p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfig__m_createDocument_0 i64 -> i64
fn TransformInfoObjectConfig__m_createDocument_0 (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfig__uset_document this (DomDocumentHelper__s_create_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigNode : i64 = (jm_createElement_1__hS (TransformInfoObjectConfig__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (TransformInfoObjectConfig__uget_document this) (deref l_objectConfigNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfig__m_getTransformInfoInterface_0 i64 -> i64
fn TransformInfoObjectConfig__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoObjectConfig__uget_ownerTransformInfoInterface this)
# jsig TransformInfoObjectConfig__m_toXmlDoc_0 i64 -> i64
fn TransformInfoObjectConfig__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoObjectConfig__uget_document this)
# jsig TransformInfoObjectConfig__m_setDocument_1__pO__xDocument i64 i64 -> i64
fn TransformInfoObjectConfig__m_setDocument_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (TransformInfoObjectConfig__uset_document this (deref l_document))
    return 0:i64
# jsig TransformInfoObjectConfig__m_containsView_1__pO__xTransformInfoInterface i64 i64 -> i64
fn TransformInfoObjectConfig__m_containsView_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_objectConfigNode : i64 = (jm_item_1__hI (jm_getElementsByTagName_1__hS (TransformInfoObjectConfig__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewNodeList : i64 = (jm_getChildNodes_0 (deref l_objectConfigNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberOfViews : i64 = (jm_getLength_0 (deref l_viewNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74293 : bool = true
    loop ()
        if (not (deref jfirst_N74293))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74293 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfViews)))))
            break;
        local l_viewNode : i64 = (jm_item_1__hI (deref l_viewNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_viewAttributes : i64 = (jm_getAttributes_0 (deref l_viewNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_attrNode : i64 = (jm_getNamedItem_1__hS (deref l_viewAttributes) (jgetf_NAME (TransformInfoData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hU (jm_getName_0 (deref l_transformInfoInterface)) (jm_getValue_0 (deref l_attrNode))) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfig__m_getTemplateAttributes_0 i64 -> i64
fn TransformInfoObjectConfig__m_getTemplateAttributes_0 (this)
    returning i64
    let this = (jI this)
    local l_componentNode : i64 = (jm_item_1__hI (jm_getElementsByTagName_1__hS (TransformInfoObjectConfig__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getAttributes_0 (deref l_componentNode))
# jsig TransformInfoObjectConfig__m_getName_0 i64 -> i64
fn TransformInfoObjectConfig__m_getName_0 (this)
    returning i64
    let this = (jI this)
    local l_attrNode : i64 = (jm_getNamedItem_1__hS (jm_getTemplateAttributes_0 this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getValue_0 (deref l_attrNode))
# jsig TransformInfoObjectConfig__m_setName_1__pS i64 i64 -> i64
fn TransformInfoObjectConfig__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_attrNode : i64 = (jm_getNamedItem_1__hS (jm_getTemplateAttributes_0 this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hS (deref l_attrNode) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfig__m_getNodeVector_1__pS i64 i64 -> i64
fn TransformInfoObjectConfig__m_getNodeVector_1__pS (this p_nodeName)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    local l_nodeName : i64 = p_nodeName
    local l_componentsNodeList : i64 = (jm_getElementsByTagName_1__hS (TransformInfoObjectConfig__uget_document this) (deref l_nodeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_componentsNodeList) != 0:i64))) and (jt (jb ((jm_getLength_0 (deref l_componentsNodeList)) > 0:i64))))))
        local l_viewNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (TransformInfoData__s_getInstance_0)) (jm_getChildNodes_0 (jm_item_1__hI (deref l_componentsNodeList) 0:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_numberOfViews : i64 = (jm_size_0 (deref l_viewNodeVector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Number Of "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_nodeName))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Nodes: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (deref l_numberOfViews))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getNodeVector(nodename)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_viewNodeVector)
    return (BasicArrayListD__new_0)
# jsig TransformInfoObjectConfig__m_getTransformDomNodes_1__pS i64 i64 -> i64
fn TransformInfoObjectConfig__m_getTransformDomNodes_1__pS (this p_nodeName)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    local l_nodeName : i64 = p_nodeName
    local l_viewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewNodeVector : i64 = (jm_getNodeVector_1__hS this (deref l_nodeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_viewNodeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75885 : bool = true
    loop ()
        if (not (deref jfirst_N75885))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75885 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_viewNode : i64 = (jm_get_1__hI (deref l_viewNodeVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTransformInfoDomNode (deref l_viewVector) (TransformInfoDomNode__new_1 (deref l_viewNode)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_viewVector)
# jsig TransformInfoObjectConfig__m_getTransforms_1__pS i64 i64 -> i64
fn TransformInfoObjectConfig__m_getTransforms_1__pS (this p_nodeName)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    local l_nodeName : i64 = p_nodeName
    local l_viewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewNodeVector : i64 = (jm_getNodeVector_1__hS this (deref l_nodeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_viewNodeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76282 : bool = true
    loop ()
        if (not (deref jfirst_N76282))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76282 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_viewNode : i64 = (jm_get_1__hI (deref l_viewNodeVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_viewVector) (jm_getTransformInfoInterface_0 (TransformInfoDomNode__new_1 (deref l_viewNode))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_viewVector)
# jsig TransformInfoObjectConfig__m_getTransformsGroup_1__pS i64 i64 -> i64
fn TransformInfoObjectConfig__m_getTransformsGroup_1__pS (this p_group)
    returning i64
    let this = (jI this)
    let p_group = (jI p_group)
    local l_group : i64 = p_group
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Started: ") (deref l_group)) this (jr_str "getTransformsGroup()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_viewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_GROUP : i64 = (jgetf_GROUP (TransformInfosData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_componentsNodeList : i64 = (jm_getElementsByTagName_1__hS (TransformInfoObjectConfig__uget_document this) (deref l_GROUP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_componentsNodeList) != 0:i64))) and (jt (jb ((jm_getLength_0 (deref l_componentsNodeList)) > 0:i64))))))
        local l_componentsNode : i64 = (jm_item_1__hI (deref l_componentsNodeList) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_length : i64 = (jm_getLength_0 (deref l_componentsNodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N77135 : bool = true
        loop ()
            if (not (deref jfirst_N77135))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77135 = false
            if (not (jt (jb ((deref l_index) < (deref l_length)))))
                break;
            local l_node : i64 = (jm_item_1__hI (deref l_componentsNodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_attributes : i64 = (jm_getAttributes_0 (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            local l_attrNode : i64 = (jm_getNamedItem_1__hS (deref l_attributes) (deref l_GROUP))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jm_getValue_0 (deref l_attrNode))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_value) (deref l_group)) == 0:i64)))
                l_componentsNode = (deref l_node)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_viewNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSU (jgetf_NAME (TransformInfoData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_componentsNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_numberOfViews : i64 = (jm_size_0 (deref l_viewNodeVector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jr_concat (jr_str "Number Of Nodes: ") (jr_strOfLong (deref l_numberOfViews))) this (jr_str "getTransformsGroup()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_size : i64 = (jm_size_0 (deref l_viewNodeVector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N77773 : bool = true
        loop ()
            if (not (deref jfirst_N77773))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77773 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_viewNode : i64 = (jm_get_1__hI (deref l_viewNodeVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xTransformInfoDomNode (deref l_viewVector) (TransformInfoDomNode__new_1 (deref l_viewNode)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            if (jt (jb ((deref l_componentsNodeList) == 0:i64)))
                (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jr_str "Number Of Nodes: NULL") this (jr_str "getTransformsGroup()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_putF_3__hSOS (TransformInfoObjectConfig__uget_logUtil this) (jr_str "Number Of Nodes: 0") this (jr_str "getTransformsGroup()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (deref l_viewVector)
# jsig TransformInfoObjectConfig__m_getTransformDomNodes_0 i64 -> i64
fn TransformInfoObjectConfig__m_getTransformDomNodes_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTransformDomNodes_1__hS this (jgetf_GROUP (TransformInfosData__s_getInstance_0)))
# jsig TransformInfoObjectConfig__m_getTransforms_0 i64 -> i64
fn TransformInfoObjectConfig__m_getTransforms_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTransforms_1__hS this (jgetf_NAME (TransformInfosData__s_getInstance_0)))
# jsig TransformInfoObjectConfig__m_getGroupTransforms_0 i64 -> i64
fn TransformInfoObjectConfig__m_getGroupTransforms_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTransforms_1__hS this (jgetf_GROUP (TransformInfosData__s_getInstance_0)))
# jsig TransformInfoObjectConfig__m_getParentTransforms_0 i64 -> i64
fn TransformInfoObjectConfig__m_getParentTransforms_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getTransforms_1__hS this (jgetf_PARENT (TransformInfoData__s_getInstance_0)))
# jsig TransformInfoObjectConfig__m_getRootNode_0 i64 -> i64
fn TransformInfoObjectConfig__m_getRootNode_0 (this)
    returning i64
    let this = (jI this)
    return (jm_item_1__hI (jm_getElementsByTagName_1__hS (TransformInfoObjectConfig__uget_document this) (jgetf_NAME (TransformInfoObjectConfigData__s_getInstance_0))) 0:i64)
# jsig TransformInfoObjectConfig__m_setOutputTypeName_1__pS i64 i64 -> i64
fn TransformInfoObjectConfig__m_setOutputTypeName_1__pS (this p_outputTypeName)
    returning i64
    let this = (jI this)
    let p_outputTypeName = (jI p_outputTypeName)
    local l_outputTypeName : i64 = p_outputTypeName
    (TransformInfoObjectConfig__uset_outputTypeName this (deref l_outputTypeName))
    return 0:i64
# jsig TransformInfoObjectConfig__m_getOutputTypeName_0 i64 -> i64
fn TransformInfoObjectConfig__m_getOutputTypeName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoObjectConfig__uget_outputTypeName this)
# jsig TransformInfoObjectConfig__m_getInputOutputTypeName_0 i64 -> i64
fn TransformInfoObjectConfig__m_getInputOutputTypeName_0 (this)
    returning i64
    let this = (jI this)
    local l_node : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (InputOutputTypeData__s_getInstance_0)) (jm_getChildNodes_0 (jm_getRootNode_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))
# jsig TransformInfoObjectConfig__m_getInputOutputTypeFile_0 i64 -> i64
fn TransformInfoObjectConfig__m_getInputOutputTypeFile_0 (this)
    returning i64
    let this = (jI this)
    local l_node : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_FILE (InputOutputTypeData__s_getInstance_0)) (jm_getChildNodes_0 (jm_getRootNode_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))
# jsig TransformInfoObjectConfig__m_getImportUriPath_0 i64 -> i64
fn TransformInfoObjectConfig__m_getImportUriPath_0 (this)
    returning i64
    let this = (jI this)
    local l_node : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_ROOT_IMPORT_URI (XslData__s_getInstance_0)) (jm_getChildNodes_0 (jm_getRootNode_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))
# jsig TransformInfoObjectConfig__m_toString_0 i64 -> i64
fn TransformInfoObjectConfig__m_toString_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((TransformInfoObjectConfig__uget_document this) != 0:i64)))
            return (XmlDocumentHelper__s_toString_1__hO (TransformInfoObjectConfig__uget_document this))
        else
            return 0:i64

