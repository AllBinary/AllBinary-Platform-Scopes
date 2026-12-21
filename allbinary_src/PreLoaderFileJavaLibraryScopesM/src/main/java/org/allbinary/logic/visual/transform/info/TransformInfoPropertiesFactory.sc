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
# jclass TransformInfoPropertiesFactory extends Object
# jfield TransformInfoPropertiesFactory logUtil
global TransformInfoPropertiesFactory__sinit = 0:i64
global TransformInfoPropertiesFactory__sv_instance = 0:i64
# jsig TransformInfoPropertiesFactory__sget_instance -> i64
fn TransformInfoPropertiesFactory__sget_instance ()
    returning i64
    (TransformInfoPropertiesFactory__clinit)
    return (deref TransformInfoPropertiesFactory__sv_instance)
# jsig TransformInfoPropertiesFactory__sset_instance i64 -> i64
fn TransformInfoPropertiesFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoPropertiesFactory__clinit)
    TransformInfoPropertiesFactory__sv_instance = v
    return v
# jsig TransformInfoPropertiesFactory__clinit -> i64
fn TransformInfoPropertiesFactory__clinit ()
    returning i64
    if ((deref TransformInfoPropertiesFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoPropertiesFactory__sinit = 1:i64
    (Object__clinit)
    TransformInfoPropertiesFactory__sv_instance = (TransformInfoPropertiesFactory__new_0)
    return 0:i64
# jsig TransformInfoPropertiesFactory__initFields i64 -> i64
fn TransformInfoPropertiesFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoPropertiesFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoPropertiesFactory__s_getInstance_0 -> i64
fn TransformInfoPropertiesFactory__s_getInstance_0 ()
    returning i64
    (TransformInfoPropertiesFactory__clinit)
    return (TransformInfoPropertiesFactory__sget_instance)
# jsig TransformInfoPropertiesFactory__init_0 i64 -> i64
fn TransformInfoPropertiesFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoPropertiesFactory__initFields this)
    return 0:i64
# jsig TransformInfoPropertiesFactory__new_0 -> i64
fn TransformInfoPropertiesFactory__new_0 ()
    returning i64
    (TransformInfoPropertiesFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoPropertiesFactory) (deref jsize_TransformInfoPropertiesFactory))
    (TransformInfoPropertiesFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoPropertiesFactory__m_getInstance_1__pO__xNode i64 i64 -> i64
fn TransformInfoPropertiesFactory__m_getInstance_1__pO__xNode (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    local l_transformInfoChildNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (TransformInfoPropertiesFactory__uget_logUtil this) (jr_concat (jr_concat (jgetf_NEXT (CommonLabels__s_getInstance_0)) (jr_str " View Name: ")) (deref l_name)) this (jr_str "toTransformInfoPropertiesHashMap()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_labelNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSO__xString_NodeList (jgetf_LABEL (deref l_transformInfoData)) (deref l_transformInfoChildNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_label : i64 = (DomNodeHelper__s_getTextNodesValue_1__hO__xNode (deref l_labelNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_label) == 0:i64)))
        l_label = (deref l_name)
        _;
    local l_descriptionNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_DESCRIPTION (deref l_transformInfoData)) (deref l_transformInfoChildNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_description : i64 = (DomNodeHelper__s_getTextNodesValue_1__hO__xNode (deref l_descriptionNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectFileNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_OBJECTFILENAME (deref l_transformInfoData)) (deref l_transformInfoChildNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_objectFileNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigFileNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_OBJECTCONFIGFILENAME (deref l_transformInfoData)) (deref l_transformInfoChildNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfigFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_objectConfigFileNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_templateFileNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_TEMPLATEFILENAME (deref l_transformInfoData)) (deref l_transformInfoChildNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_templateFileName : i64 = (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_templateFileNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_transformInfoProperties : i64 = (TransformInfoProperties__new_6 (deref l_name) (deref l_label) (deref l_description) (deref l_objectFileName) (deref l_objectConfigFileName) (deref l_templateFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_transformInfoProperties)

