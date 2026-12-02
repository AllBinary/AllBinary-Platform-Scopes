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
# jclass DomNodeListHelper extends Object
global DomNodeListHelper__sinit = 0:i64
# jsig DomNodeListHelper__clinit -> i64
fn DomNodeListHelper__clinit ()
    returning i64
    if ((deref DomNodeListHelper__sinit) != 0:i64)
        return 0:i64
    DomNodeListHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DomNodeListHelper__initFields i64 -> i64
fn DomNodeListHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DomNodeListHelper__init_0 i64 -> i64
fn DomNodeListHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DomNodeListHelper__initFields this)
# jsig DomNodeListHelper__new_0 -> i64
fn DomNodeListHelper__new_0 ()
    returning i64
    (DomNodeListHelper__clinit)
    local this : i64 = (jnew (deref jcid_DomNodeListHelper) (deref jsize_DomNodeListHelper))
    (DomNodeListHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DomNodeListHelper__s_getVector_1__pO i64 -> i64
fn DomNodeListHelper__s_getVector_1__pO (p_nodeList)
    returning i64
    let p_nodeList = (jI p_nodeList)
    (DomNodeListHelper__clinit)
    local l_nodeList : i64 = p_nodeList
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_getLength_0 (deref l_nodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67539 : bool = true
    loop ()
        if (not (deref jfirst_N67539))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67539 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_add_1__hS (deref l_vector) (DomNodeHelper__s_getTextNodeValue_1__hU (jm_item_1__hI (deref l_nodeList) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

