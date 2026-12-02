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
# jpackage org.allbinary.graphics.j2me.workarea.canvas.event
# jclass MyCanvasEventSource extends Object
# jfield MyCanvasEventSource command treeNode angle
global MyCanvasEventSource__sinit = 0:i64
# jsig MyCanvasEventSource__clinit -> i64
fn MyCanvasEventSource__clinit ()
    returning i64
    if ((deref MyCanvasEventSource__sinit) != 0:i64)
        return 0:i64
    MyCanvasEventSource__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MyCanvasEventSource__initFields i64 -> i64
fn MyCanvasEventSource__initFields (this)
    returning i64
    let this = (jI this)
    (MyCanvasEventSource__uset_angle this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvasEventSource__init_2 i64 i64 i64 -> i64
fn MyCanvasEventSource__init_2 (this p_command p_treeNode)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_treeNode = (jI p_treeNode)
    local l_command : i64 = p_command
    local l_treeNode : i64 = p_treeNode
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvasEventSource__initFields this)
    (MyCanvasEventSource__uset_command this (deref l_command))
    (MyCanvasEventSource__uset_treeNode this (deref l_treeNode))
    return 0:i64
# jsig MyCanvasEventSource__new_2 i64 i64 -> i64
fn MyCanvasEventSource__new_2 (p_command p_treeNode)
    returning i64
    let p_command = (jI p_command)
    let p_treeNode = (jI p_treeNode)
    (MyCanvasEventSource__clinit)
    local this : i64 = (jnew (deref jcid_MyCanvasEventSource) (deref jsize_MyCanvasEventSource))
    (MyCanvasEventSource__init_2 (deref this) p_command p_treeNode)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyCanvasEventSource__init_3 i64 i64 i64 i64 -> i64
fn MyCanvasEventSource__init_3 (this p_command p_angle p_treeNode)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_angle = (jI p_angle)
    let p_treeNode = (jI p_treeNode)
    local l_command : i64 = p_command
    local l_angle : i64 = p_angle
    local l_treeNode : i64 = p_treeNode
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvasEventSource__initFields this)
    (MyCanvasEventSource__uset_command this (deref l_command))
    (MyCanvasEventSource__uset_treeNode this (deref l_treeNode))
    (jm_setAngle_1__hD this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvasEventSource__new_3 i64 i64 i64 -> i64
fn MyCanvasEventSource__new_3 (p_command p_angle p_treeNode)
    returning i64
    let p_command = (jI p_command)
    let p_angle = (jI p_angle)
    let p_treeNode = (jI p_treeNode)
    (MyCanvasEventSource__clinit)
    local this : i64 = (jnew (deref jcid_MyCanvasEventSource) (deref jsize_MyCanvasEventSource))
    (MyCanvasEventSource__init_3 (deref this) p_command p_angle p_treeNode)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyCanvasEventSource__m_getCommand_0 i64 -> i64
fn MyCanvasEventSource__m_getCommand_0 (this)
    returning i64
    let this = (jI this)
    return (MyCanvasEventSource__uget_command this)
# jsig MyCanvasEventSource__m_getTreeNode_0 i64 -> i64
fn MyCanvasEventSource__m_getTreeNode_0 (this)
    returning i64
    let this = (jI this)
    return (MyCanvasEventSource__uget_treeNode this)
# jsig MyCanvasEventSource__m_getAngle_0 i64 -> i64
fn MyCanvasEventSource__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (MyCanvasEventSource__uget_angle this)
# jsig MyCanvasEventSource__m_setAngle_1__pD i64 i64 -> i64
fn MyCanvasEventSource__m_setAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (MyCanvasEventSource__uset_angle this (deref l_angle))
    return 0:i64

