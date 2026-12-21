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
# jclass TransformInfoDomNode extends Object
# jfield TransformInfoDomNode logUtil transformInfoInterface mappedName
global TransformInfoDomNode__sinit = 0:i64
# jsig TransformInfoDomNode__clinit -> i64
fn TransformInfoDomNode__clinit ()
    returning i64
    if ((deref TransformInfoDomNode__sinit) != 0:i64)
        return 0:i64
    TransformInfoDomNode__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoDomNode__initFields i64 -> i64
fn TransformInfoDomNode__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoDomNode__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoDomNode__init_1 i64 i64 -> i64
fn TransformInfoDomNode__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNode__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoDomNode__uget_logUtil this) (jr_concat (jr_str "Constructing TransformInfo From TransformInfoDomNode: ") (jr_strOf (jm_getNodeName_0 (deref l_node)))) this (jr_str "TransformInfoDomNode(Node node)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attributes : i64 = (jm_getAttributes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attrNode : i64 = (jm_getNamedItem_1__hS (deref l_attributes) (jgetf_NAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = (jm_getValue_0 (deref l_attrNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getLength_0 (deref l_nodeList)) > 1:i64)))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Constructing Complete TransformInfo Node For: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_name))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " with "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hU (deref l_stringBuffer) (ji (jm_getLength_0 (deref l_nodeList))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " children"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (TransformInfoDomNode__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "TransformInfoObjectConfigComponent(Node node)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_objectFileNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_OBJECTFILENAME (deref l_transformInfoData)) (deref l_nodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_objectFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_objectFileNameNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_objectConfigFileNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData)) (deref l_nodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_objectConfigFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_objectConfigFileNameNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_templateFileNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_TEMPLATEFILENAME (deref l_transformInfoData)) (deref l_nodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_templateFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_templateFileNameNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_dataFileNameNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_DATAFILENAME (deref l_transformInfoData)) (deref l_nodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_dataFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_dataFileNameNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TransformInfoDomNode__uset_transformInfoInterface this (TransformInfo__new_5 (deref l_name) (deref l_objectFileName) (deref l_objectConfigFileName) (deref l_templateFileName) (deref l_dataFileName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Constructing Partial TransformInfo Node For: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_name))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " with "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hU (deref l_stringBuffer) (ji (jm_getLength_0 (deref l_nodeList))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " children"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (TransformInfoDomNode__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "TransformInfoObjectConfigComponent(Node node)"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (TransformInfoDomNode__uset_transformInfoInterface this (TransformInfo__new_1 (deref l_name)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_templateAttrNode : i64 = (jm_getNamedItem_1__hS (deref l_attributes) (jgetf_MAPPED (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_templateAttrNode) != 0:i64)))
        (TransformInfoDomNode__uset_mappedName this (jm_getValue_0 (deref l_templateAttrNode)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (TransformInfoDomNode__uset_mappedName this (jm_getName_0 (jm_getTransformInfoInterface_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TransformInfoDomNode__new_1 i64 -> i64
fn TransformInfoDomNode__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TransformInfoDomNode__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNode) (deref jsize_TransformInfoDomNode))
    (TransformInfoDomNode__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNode__init_b_1 i64 i64 -> i64
fn TransformInfoDomNode__init_b_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNode__initFields this)
    (TransformInfoDomNode__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (TransformInfoDomNode__uset_mappedName this (jm_getName_0 (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoDomNode__new_b_1 i64 -> i64
fn TransformInfoDomNode__new_b_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TransformInfoDomNode__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNode) (deref jsize_TransformInfoDomNode))
    (TransformInfoDomNode__init_b_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNode__init_2 i64 i64 i64 -> i64
fn TransformInfoDomNode__init_2 (this p_transformInfoInterface p_mappedName)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_mappedName = (jI p_mappedName)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_mappedName : i64 = p_mappedName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNode__initFields this)
    (TransformInfoDomNode__uset_transformInfoInterface this (deref l_transformInfoInterface))
    (TransformInfoDomNode__uset_mappedName this (deref l_mappedName))
    return 0:i64
# jsig TransformInfoDomNode__new_2 i64 i64 -> i64
fn TransformInfoDomNode__new_2 (p_transformInfoInterface p_mappedName)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_mappedName = (jI p_mappedName)
    (TransformInfoDomNode__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNode) (deref jsize_TransformInfoDomNode))
    (TransformInfoDomNode__init_2 (deref this) p_transformInfoInterface p_mappedName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNode__init_b_2 i64 i64 i64 -> i64
fn TransformInfoDomNode__init_b_2 (this p_name p_mappedName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_mappedName = (jI p_mappedName)
    local l_name : i64 = p_name
    local l_mappedName : i64 = p_mappedName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNode__initFields this)
    (TransformInfoDomNode__uset_transformInfoInterface this (TransformInfo__new_1 (deref l_name)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNode__uset_mappedName this (deref l_mappedName))
    return 0:i64
# jsig TransformInfoDomNode__new_b_2 i64 i64 -> i64
fn TransformInfoDomNode__new_b_2 (p_name p_mappedName)
    returning i64
    let p_name = (jI p_name)
    let p_mappedName = (jI p_mappedName)
    (TransformInfoDomNode__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNode) (deref jsize_TransformInfoDomNode))
    (TransformInfoDomNode__init_b_2 (deref this) p_name p_mappedName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNode__m_getTransformInfoInterface_0 i64 -> i64
fn TransformInfoDomNode__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoDomNode__uget_transformInfoInterface this)
# jsig TransformInfoDomNode__m_getMappedName_0 i64 -> i64
fn TransformInfoDomNode__m_getMappedName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoDomNode__uget_mappedName this)
# jsig TransformInfoDomNode__m_getReplaceKey_0 i64 -> i64
fn TransformInfoDomNode__m_getReplaceKey_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "<transform:component name=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "body"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\"/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_key : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoDomNode__uget_logUtil this) (jr_concat (jr_str "Component Key: ") (deref l_key)) this (jr_str "getReplaceKey()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_key)

