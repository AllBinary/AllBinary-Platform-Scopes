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
# jpackage org.allbinary.dom
# jclass DomHelper extends Object
# jfield DomHelper logUtil
global DomHelper__sinit = 0:i64
global DomHelper__sv_instance = 0:i64
# jsig DomHelper__sget_instance -> i64
fn DomHelper__sget_instance ()
    returning i64
    (DomHelper__clinit)
    return (deref DomHelper__sv_instance)
# jsig DomHelper__sset_instance i64 -> i64
fn DomHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (DomHelper__clinit)
    DomHelper__sv_instance = v
    return v
# jsig DomHelper__clinit -> i64
fn DomHelper__clinit ()
    returning i64
    if ((deref DomHelper__sinit) != 0:i64)
        return 0:i64
    DomHelper__sinit = 1:i64
    (Object__clinit)
    DomHelper__sv_instance = (DomHelper__new_0)
    return 0:i64
# jsig DomHelper__initFields i64 -> i64
fn DomHelper__initFields (this)
    returning i64
    let this = (jI this)
    (DomHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__s_getInstance_0 -> i64
fn DomHelper__s_getInstance_0 ()
    returning i64
    (DomHelper__clinit)
    return (DomHelper__sget_instance)
# jsig DomHelper__init_0 i64 -> i64
fn DomHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomHelper__initFields this)
    return 0:i64
# jsig DomHelper__new_0 -> i64
fn DomHelper__new_0 ()
    returning i64
    (DomHelper__clinit)
    local this : i64 = (jnew (deref jcid_DomHelper) (deref jsize_DomHelper))
    (DomHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DomHelper__m_createDocument_0 i64 -> i64
fn DomHelper__m_createDocument_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_factory : i64 = (DocumentBuilderFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_builder : i64 = (jm_newDocumentBuilder_0 (deref l_factory))
        if ((deref jexc) != 0:i64)
            break;
        local l_document : i64 = (jm_newDocument_0 (deref l_builder))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_document)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__m_createDocument_1__pO__xFile i64 i64 -> i64
fn DomHelper__m_createDocument_1__pO__xFile (this p_xmlFile)
    returning i64
    let this = (jI this)
    let p_xmlFile = (jI p_xmlFile)
    local l_xmlFile : i64 = p_xmlFile
    loop ()
        local l_factory : i64 = (DocumentBuilderFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_builder : i64 = (jm_newDocumentBuilder_0 (deref l_factory))
        if ((deref jexc) != 0:i64)
            break;
        local l_document : i64 = (jm_parse_1__hO__xFile (deref l_builder) (deref l_xmlFile))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_document)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__m_toString_1__pO__xDocument i64 i64 -> i64
fn DomHelper__m_toString_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_domSource : i64 = (DOMSource__new_1 (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        local l_byteArrayOutputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_streamResult : i64 = (StreamResult__new_1 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        local l_copyTransformerFactory : i64 = (TransformerFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_copyTransformer : i64 = (jm_newTransformer_0 (deref l_copyTransformerFactory))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xDOMSource_StreamResult (deref l_copyTransformer) (deref l_domSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_byteArrayOutputStream))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__m_save_2__pOO__xFile_Document i64 i64 i64 -> i64
fn DomHelper__m_save_2__pOO__xFile_Document (this p_file p_document)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_document = (jI p_document)
    local l_file : i64 = p_file
    local l_document : i64 = p_document
    loop ()
        local l_copyTransformerFactory : i64 = (TransformerFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_copyTransformer : i64 = (jm_newTransformer_0 (deref l_copyTransformerFactory))
        if ((deref jexc) != 0:i64)
            break;
        local l_domSource : i64 = (DOMSource__new_1 (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        (jm_createNewFile_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_streamResult : i64 = (StreamResult__new_1 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xDOMSource_StreamResult (deref l_copyTransformer) (deref l_domSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__m_getChildNodeList_2__pSO__xString_NodeList i64 i64 i64 -> i64
fn DomHelper__m_getChildNodeList_2__pSO__xString_NodeList (this p_nodeName p_nodeList)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_numberOfNodes : i64 = (jm_getLength_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71514 : bool = true
    loop ()
        if (not (deref jfirst_N71514))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71514 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfNodes)))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_node)) (deref l_nodeName)) == 0:i64)))
            return (jm_getChildNodes_0 (deref l_node))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_concat (deref l_nodeName) (jr_str " Node Not Found"))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__m_getChildrenWithoutTextNodes_2__pSO__xString_NodeList i64 i64 i64 -> i64
fn DomHelper__m_getChildrenWithoutTextNodes_2__pSO__xString_NodeList (this p_nodeName p_nodeList)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childNodeList : i64 = (jm_getChildNodeList_2__hSO__xString_NodeList this (deref l_nodeName) (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberOfChildren : i64 = (jm_getLength_0 (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71966 : bool = true
    loop ()
        if (not (deref jfirst_N71966))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71966 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfChildren)))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_childNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getNodeType_0 (deref l_node)) != (Node__sget_TEXT_NODE))))
            (jm_add_1__hO__xNode (deref l_list) (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)
# jsig DomHelper__m_getWithoutTextNodes_1__pO__xNodeList i64 i64 -> i64
fn DomHelper__m_getWithoutTextNodes_1__pO__xNodeList (this p_nodeList)
    returning i64
    let this = (jI this)
    let p_nodeList = (jI p_nodeList)
    local l_nodeList : i64 = p_nodeList
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberOfChildren : i64 = (jm_getLength_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72341 : bool = true
    loop ()
        if (not (deref jfirst_N72341))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72341 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfChildren)))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getNodeType_0 (deref l_node)) != (Node__sget_TEXT_NODE))))
            (jm_add_1__hO__xNode (deref l_list) (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)
# jsig DomHelper__m_searchNodeList_2__pSO__xString_NodeList i64 i64 i64 -> i64
fn DomHelper__m_searchNodeList_2__pSO__xString_NodeList (this p_nodeName p_nodeList)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_numberOfNodes : i64 = (jm_getLength_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72660 : bool = true
    loop ()
        if (not (deref jfirst_N72660))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72660 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfNodes)))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (DomHelper__uget_logUtil this) (jr_concat (jr_str "NodeName: ") (jr_strOf (jm_getNodeName_0 (deref l_node)))) this (jr_str "searchNodeList"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_node)) (deref l_nodeName)) == 0:i64)))
            return (deref l_node)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_concat (deref l_nodeName) (jr_str " Node Not Found in search"))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomHelper__m_searchNodeList_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn DomHelper__m_searchNodeList_2__pSO__xString_BasicArrayList (this p_nodeName p_nodeList)
    returning i64
    let this = (jI this)
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_numberOfNodes : i64 = (jm_size_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73066 : bool = true
    loop ()
        if (not (deref jfirst_N73066))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73066 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfNodes)))))
            break;
        local l_node : i64 = (jm_get_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (DomHelper__uget_logUtil this) (jr_concat (jr_str "NodeName: ") (jr_strOf (jm_getNodeName_0 (deref l_node)))) this (jr_str "searchNodeList"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_node)) (deref l_nodeName)) == 0:i64)))
            return (deref l_node)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_concat (deref l_nodeName) (jr_str " Node Not Found in search"))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

