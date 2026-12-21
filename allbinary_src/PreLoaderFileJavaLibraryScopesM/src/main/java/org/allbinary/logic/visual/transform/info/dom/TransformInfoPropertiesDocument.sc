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
# jpackage org.allbinary.logic.visual.transform.info.dom
# jclass TransformInfoPropertiesDocument extends Object
# jfield TransformInfoPropertiesDocument logUtil document
global TransformInfoPropertiesDocument__sinit = 0:i64
# jsig TransformInfoPropertiesDocument__clinit -> i64
fn TransformInfoPropertiesDocument__clinit ()
    returning i64
    if ((deref TransformInfoPropertiesDocument__sinit) != 0:i64)
        return 0:i64
    TransformInfoPropertiesDocument__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoPropertiesDocument__initFields i64 -> i64
fn TransformInfoPropertiesDocument__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoPropertiesDocument__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoPropertiesDocument__init_1 i64 i64 -> i64
fn TransformInfoPropertiesDocument__init_1 (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoPropertiesDocument__initFields this)
    local l_xmlFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoPropertiesDocument__uset_document this (DomDocumentFileHelper__s_createDocument_1__hO__xAbFile (deref l_xmlFile)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoPropertiesDocument__new_1 i64 -> i64
fn TransformInfoPropertiesDocument__new_1 (p_filePath)
    returning i64
    let p_filePath = (jI p_filePath)
    (TransformInfoPropertiesDocument__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoPropertiesDocument) (deref jsize_TransformInfoPropertiesDocument))
    (TransformInfoPropertiesDocument__init_1 (deref this) p_filePath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoPropertiesDocument__m_toTransformInfoPropertiesHashMap_0 i64 -> i64
fn TransformInfoPropertiesDocument__m_toTransformInfoPropertiesHashMap_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_transformInfoPropertiesHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfosNode : i64 = (jm_item_1__hI (jm_getElementsByTagName_1__hS (TransformInfoPropertiesDocument__uget_document this) (jgetf_NAME (TransformInfosData__s_getInstance_0))) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfosChildNodeList : i64 = (jm_getChildNodes_0 (deref l_transformInfosNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfoNodeVector : i64 = (DomSearchHelper__s_getAllNodes_2__hSO__xString_NodeList (jgetf_NAME (TransformInfoData__s_getInstance_0)) (deref l_transformInfosChildNodeList))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformInfoPropertiesDocument__uget_logUtil this) (jr_concat (jr_str "Size: ") (jr_strOfLong (jm_size_0 (deref l_transformInfoNodeVector)))) this (jr_str "toTransformInfoPropertiesHashMap()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_size : i64 = (jm_size_0 (deref l_transformInfoNodeVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_node : i64 = 0:i64
        local l_transformInfoProperties : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N73143 : bool = true
        loop ()
            if (not (deref jfirst_N73143))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73143 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_node = (jm_get_1__hI (deref l_transformInfoNodeVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_transformInfoProperties = (jm_getInstance_1__hO__xNode (TransformInfoPropertiesFactory__s_getInstance_0) (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSO__xString_TransformInfoProperties (deref l_transformInfoPropertiesHashMap) (jm_getName_0 (deref l_transformInfoProperties)) (deref l_transformInfoProperties))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_transformInfoPropertiesHashMap)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (TransformInfoPropertiesDocument__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "toTransformInfoPropertiesHashMap()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

