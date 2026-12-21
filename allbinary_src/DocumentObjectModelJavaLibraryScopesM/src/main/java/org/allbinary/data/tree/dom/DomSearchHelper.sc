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
# jclass DomSearchHelper extends Object
global DomSearchHelper__sinit = 0:i64
# jsig DomSearchHelper__clinit -> i64
fn DomSearchHelper__clinit ()
    returning i64
    if ((deref DomSearchHelper__sinit) != 0:i64)
        return 0:i64
    DomSearchHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DomSearchHelper__initFields i64 -> i64
fn DomSearchHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DomSearchHelper__init_0 i64 -> i64
fn DomSearchHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomSearchHelper__initFields this)
    return 0:i64
# jsig DomSearchHelper__new_0 -> i64
fn DomSearchHelper__new_0 ()
    returning i64
    (DomSearchHelper__clinit)
    local this : i64 = (jnew (deref jcid_DomSearchHelper) (deref jsize_DomSearchHelper))
    (DomSearchHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DomSearchHelper__s_getNodeNoThrow_2__pSO i64 i64 -> i64
fn DomSearchHelper__s_getNodeNoThrow_2__pSO (p_nodeName p_nodeList)
    returning i64
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    (DomSearchHelper__clinit)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_numberOfNodes : i64 = (jm_getLength_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68262 : bool = true
    loop ()
        if (not (deref jfirst_N68262))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68262 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfNodes)))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_node)) (deref l_nodeName)) == 0:i64)))
            return (deref l_node)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomSearchHelper__s_getNode_2__pSO i64 i64 -> i64
fn DomSearchHelper__s_getNode_2__pSO (p_nodeName p_nodeList)
    returning i64
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    (DomSearchHelper__clinit)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_node : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSO__xString_NodeList (deref l_nodeName) (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_node) != 0:i64)))
        return (deref l_node)
    else
        (jthrow (Exception__new_1 (jr_concat (deref l_nodeName) (jr_str " Node Not Found in search"))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DomSearchHelper__s_getChildNodeList_2__pSO i64 i64 -> i64
fn DomSearchHelper__s_getChildNodeList_2__pSO (p_nodeName p_nodeList)
    returning i64
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    (DomSearchHelper__clinit)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_node : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (deref l_nodeName) (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getChildNodes_0 (deref l_node))
# jsig DomSearchHelper__s_getAllNodes_2__pSO i64 i64 -> i64
fn DomSearchHelper__s_getAllNodes_2__pSO (p_nodeName p_nodeList)
    returning i64
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    (DomSearchHelper__clinit)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_vector : i64 = (DomSearchHelper__s_getAllNodesNoThrow_2__hSO__xString_NodeList (deref l_nodeName) (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_vector) == 0:i64)))
        (jthrow (Exception__new_1 (jr_concat (deref l_nodeName) (jr_str " Node Not Found in search"))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        return (deref l_vector)
    return 0:i64
# jsig DomSearchHelper__s_getAllNodesNoThrow_2__pSO i64 i64 -> i64
fn DomSearchHelper__s_getAllNodesNoThrow_2__pSO (p_nodeName p_nodeList)
    returning i64
    let p_nodeName = (jI p_nodeName)
    let p_nodeList = (jI p_nodeList)
    (DomSearchHelper__clinit)
    local l_nodeName : i64 = p_nodeName
    local l_nodeList : i64 = p_nodeList
    local l_nodeVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberOfNodes : i64 = (jm_getLength_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69248 : bool = true
    loop ()
        if (not (deref jfirst_N69248))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69248 = false
        if (not (jt (jb ((deref l_index) < (deref l_numberOfNodes)))))
            break;
        local l_node : i64 = (jm_item_1__hI (deref l_nodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getNodeName_0 (deref l_node)) (deref l_nodeName)) == 0:i64)))
            (jm_add_1__hO__xNode (deref l_nodeVector) (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_nodeVector)

