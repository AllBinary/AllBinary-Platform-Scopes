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
# jclass TransformInfoDomNodeView extends TransformInfoDomNode implements DomNodeInterface
global TransformInfoDomNodeView__sinit = 0:i64
# jsig TransformInfoDomNodeView__clinit -> i64
fn TransformInfoDomNodeView__clinit ()
    returning i64
    if ((deref TransformInfoDomNodeView__sinit) != 0:i64)
        return 0:i64
    TransformInfoDomNodeView__sinit = 1:i64
    (TransformInfoDomNode__clinit)
    return 0:i64
# jsig TransformInfoDomNodeView__initFields i64 -> i64
fn TransformInfoDomNodeView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoDomNodeView__init_2 i64 i64 i64 -> i64
fn TransformInfoDomNodeView__init_2 (this p_transformInfoInterface p_mapping)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_mapping = (jI p_mapping)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_mapping : i64 = p_mapping
    (TransformInfoDomNode__init_2 this (deref l_transformInfoInterface) (deref l_mapping))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNodeView__initFields this)
    return 0:i64
# jsig TransformInfoDomNodeView__new_2 i64 i64 -> i64
fn TransformInfoDomNodeView__new_2 (p_transformInfoInterface p_mapping)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_mapping = (jI p_mapping)
    (TransformInfoDomNodeView__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNodeView) (deref jsize_TransformInfoDomNodeView))
    (TransformInfoDomNodeView__init_2 (deref this) p_transformInfoInterface p_mapping)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNodeView__init_1 i64 i64 -> i64
fn TransformInfoDomNodeView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TransformInfoDomNode__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNodeView__initFields this)
    return 0:i64
# jsig TransformInfoDomNodeView__new_1 i64 -> i64
fn TransformInfoDomNodeView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TransformInfoDomNodeView__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNodeView) (deref jsize_TransformInfoDomNodeView))
    (TransformInfoDomNodeView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNodeView__init_b_2 i64 i64 i64 -> i64
fn TransformInfoDomNodeView__init_b_2 (this p_name p_mappedName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_mappedName = (jI p_mappedName)
    local l_name : i64 = p_name
    local l_mappedName : i64 = p_mappedName
    (TransformInfoDomNode__init_2 this (deref l_name) (deref l_mappedName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNodeView__initFields this)
    return 0:i64
# jsig TransformInfoDomNodeView__new_b_2 i64 i64 -> i64
fn TransformInfoDomNodeView__new_b_2 (p_name p_mappedName)
    returning i64
    let p_name = (jI p_name)
    let p_mappedName = (jI p_mappedName)
    (TransformInfoDomNodeView__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNodeView) (deref jsize_TransformInfoDomNodeView))
    (TransformInfoDomNodeView__init_b_2 (deref this) p_name p_mappedName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNodeView__init_b_1 i64 i64 -> i64
fn TransformInfoDomNodeView__init_b_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (TransformInfoDomNode__init_2 this (deref l_name) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDomNodeView__initFields this)
    return 0:i64
# jsig TransformInfoDomNodeView__new_b_1 i64 -> i64
fn TransformInfoDomNodeView__new_b_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (TransformInfoDomNodeView__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDomNodeView) (deref jsize_TransformInfoDomNodeView))
    (TransformInfoDomNodeView__init_b_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoDomNodeView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TransformInfoDomNodeView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_subViewNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewNameAttr : i64 = (jm_createAttribute_1__hS (deref l_document) (jgetf_NAME (deref l_transformInfoData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hS (deref l_viewNameAttr) (jm_getName_0 (jm_getTransformInfoInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_componentNodeAttributes : i64 = (jm_getAttributes_0 (deref l_subViewNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setNamedItem_1__hO__xAttr (deref l_componentNodeAttributes) (deref l_viewNameAttr))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getMappedName_0 this) != 0:i64)))
        local l_mappedNameAttr : i64 = (jm_createAttribute_1__hS (deref l_document) (jgetf_MAPPED (deref l_transformInfoData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setValue_1__hU (deref l_mappedNameAttr) (jm_getMappedName_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setNamedItem_1__hO__xAttr (deref l_componentNodeAttributes) (deref l_mappedNameAttr))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_subViewNode)

