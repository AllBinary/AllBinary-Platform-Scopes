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
# jpackage org.allbinary.data.tree.dom
# jclass DomNodeHelper extends Object
global DomNodeHelper__sinit = 0:i64
# jsig DomNodeHelper__clinit -> i64
fn DomNodeHelper__clinit ()
    returning i64
    if ((deref DomNodeHelper__sinit) != 0:i64)
        return 0:i64
    DomNodeHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DomNodeHelper__initFields i64 -> i64
fn DomNodeHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DomNodeHelper__init_0 i64 -> i64
fn DomNodeHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomNodeHelper__initFields this)
    return 0:i64
# jsig DomNodeHelper__new_0 -> i64
fn DomNodeHelper__new_0 ()
    returning i64
    (DomNodeHelper__clinit)
    local this : i64 = (jnew (deref jcid_DomNodeHelper) (deref jsize_DomNodeHelper))
    (DomNodeHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DomNodeHelper__s_getFirstChildElement_1__pO i64 -> i64
fn DomNodeHelper__s_getFirstChildElement_1__pO (p_parentNode)
    returning i64
    let p_parentNode = (jI p_parentNode)
    (DomNodeHelper__clinit)
    local l_parentNode : i64 = p_parentNode
    local l_node : i64 = (jm_getFirstChild_0 (deref l_parentNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_node) != 0:i64))) and (jt (jb ((jm_getNodeType_0 (deref l_node)) != (Node__sget_ELEMENT_NODE)))))))
        local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_parentNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N68371 : bool = true
        loop ()
            if (not (deref jfirst_N68371))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68371 = false
            if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
                break;
            l_node = (jm_item_1__hI (deref l_nodeList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getNodeType_0 (deref l_node)) == 1:i64)))
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_node)
# jsig DomNodeHelper__s_getTextNodeValue_1__pO i64 -> i64
fn DomNodeHelper__s_getTextNodeValue_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (DomNodeHelper__clinit)
    local l_node : i64 = p_node
    local l_nodeTextNode : i64 = (jm_getFirstChild_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_nodeTextNode) != 0:i64)))
        return (jm_getNodeValue_0 (deref l_nodeTextNode))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig DomNodeHelper__s_getTextNodeValue_2__pSO i64 i64 -> i64
fn DomNodeHelper__s_getTextNodeValue_2__pSO (p_nodeName p_nodeList)
    returning i64
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    (DomNodeHelper__clinit)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_node : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (deref l_nodeName) (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_node))
# jsig DomNodeHelper__s_getTextNodesValue_1__pO i64 -> i64
fn DomNodeHelper__s_getTextNodesValue_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (DomNodeHelper__clinit)
    local l_node : i64 = p_node
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69045 : bool = true
    loop ()
        if (not (deref jfirst_N69045))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69045 = false
        if (not (jt (jb ((deref l_index) < (jm_getLength_0 (deref l_nodeList))))))
            break;
        local l_nodeTextNode : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getNodeType_0 (deref l_nodeTextNode)) == (Node__sget_TEXT_NODE))))
            if (jt (jb ((deref l_nodeTextNode) != 0:i64)))
                (jm_append_1__hU (deref l_stringBuffer) (jm_getNodeValue_0 (deref l_nodeTextNode)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

