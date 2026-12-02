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
# jpackage org.allbinary.graphics.j2me.workarea
# jclass WorkAreaDom extends Object
# jfield WorkAreaDom name canvasNodeList
global WorkAreaDom__sinit = 0:i64
global WorkAreaDom__sv_WORKAREA = 0:i64
# jsig WorkAreaDom__sget_WORKAREA -> i64
fn WorkAreaDom__sget_WORKAREA ()
    returning i64
    (WorkAreaDom__clinit)
    return (deref WorkAreaDom__sv_WORKAREA)
# jsig WorkAreaDom__sset_WORKAREA i64 -> i64
fn WorkAreaDom__sset_WORKAREA (v)
    returning i64
    let v = (jI v)
    (WorkAreaDom__clinit)
    WorkAreaDom__sv_WORKAREA = v
    return v
global WorkAreaDom__sv_NAME = 0:i64
# jsig WorkAreaDom__sget_NAME -> i64
fn WorkAreaDom__sget_NAME ()
    returning i64
    (WorkAreaDom__clinit)
    return (deref WorkAreaDom__sv_NAME)
# jsig WorkAreaDom__sset_NAME i64 -> i64
fn WorkAreaDom__sset_NAME (v)
    returning i64
    let v = (jI v)
    (WorkAreaDom__clinit)
    WorkAreaDom__sv_NAME = v
    return v
global WorkAreaDom__sv_FRAMES = 0:i64
# jsig WorkAreaDom__sget_FRAMES -> i64
fn WorkAreaDom__sget_FRAMES ()
    returning i64
    (WorkAreaDom__clinit)
    return (deref WorkAreaDom__sv_FRAMES)
# jsig WorkAreaDom__sset_FRAMES i64 -> i64
fn WorkAreaDom__sset_FRAMES (v)
    returning i64
    let v = (jI v)
    (WorkAreaDom__clinit)
    WorkAreaDom__sv_FRAMES = v
    return v
# jsig WorkAreaDom__clinit -> i64
fn WorkAreaDom__clinit ()
    returning i64
    if ((deref WorkAreaDom__sinit) != 0:i64)
        return 0:i64
    WorkAreaDom__sinit = 1:i64
    (Object__clinit)
    WorkAreaDom__sv_WORKAREA = (jr_str "workArea")
    WorkAreaDom__sv_NAME = (jr_str "name")
    WorkAreaDom__sv_FRAMES = (jr_str "frames")
    return 0:i64
# jsig WorkAreaDom__initFields i64 -> i64
fn WorkAreaDom__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WorkAreaDom__init_1 i64 i64 -> i64
fn WorkAreaDom__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkAreaDom__initFields this)
    local l_workAreaNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (WorkAreaDom__uget_WORKAREA this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_workAreaNodeList) != 0:i64)))
        local l_numberOfworkAreas : i64 = (jm_getLength_0 (deref l_workAreaNodeList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_numberOfworkAreas) == 1:i64)))
            local l_numberOfNodes : i64 = (jm_getLength_0 (deref l_workAreaNodeList))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_nameNode : i64 = (jm_searchNodeList_2__hSU (DomHelper__s_getInstance_0) (WorkAreaDom__uget_NAME this) (jm_getChildNodes_0 (jm_item_1__hI (deref l_workAreaNodeList) 0:i64)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_nameTextNode : i64 = (jm_getFirstChild_0 (deref l_nameNode))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (WorkAreaDom__uset_name this (jm_getNodeValue_0 (deref l_nameTextNode)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jthrow (Exception__new_1 (jr_concat (jr_str "Wrong Number of WorkAreas: ") (jr_strOfLong (deref l_numberOfworkAreas)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (WorkAreaDom__uset_canvasNodeList this (jm_getChildrenWithoutTextNodes_2__hSU (DomHelper__s_getInstance_0) (WorkAreaDom__sget_FRAMES) (jm_getChildNodes_0 (jm_item_1__hI (deref l_workAreaNodeList) 0:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "workArea Node Not Found")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WorkAreaDom__new_1 i64 -> i64
fn WorkAreaDom__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (WorkAreaDom__clinit)
    local this : i64 = (jnew (deref jcid_WorkAreaDom) (deref jsize_WorkAreaDom))
    (WorkAreaDom__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkAreaDom__m_getName_0 i64 -> i64
fn WorkAreaDom__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (WorkAreaDom__uget_name this)
# jsig WorkAreaDom__m_getCanvasNodes_0 i64 -> i64
fn WorkAreaDom__m_getCanvasNodes_0 (this)
    returning i64
    let this = (jI this)
    return (WorkAreaDom__uget_canvasNodeList this)

