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
# jpackage org.allbinary.graphics.j2me.workarea.tools.event
# jclass MyGraphicItemEventSource extends Object
# jfield MyGraphicItemEventSource command treeNode angle
global MyGraphicItemEventSource__sinit = 0:i64
# jsig MyGraphicItemEventSource__clinit -> i64
fn MyGraphicItemEventSource__clinit ()
    returning i64
    if ((deref MyGraphicItemEventSource__sinit) != 0:i64)
        return 0:i64
    MyGraphicItemEventSource__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MyGraphicItemEventSource__initFields i64 -> i64
fn MyGraphicItemEventSource__initFields (this)
    returning i64
    let this = (jI this)
    (MyGraphicItemEventSource__uset_angle this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyGraphicItemEventSource__init_2 i64 i64 i64 -> i64
fn MyGraphicItemEventSource__init_2 (this p_command p_treeNode)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_treeNode = (jI p_treeNode)
    local l_command : i64 = p_command
    local l_treeNode : i64 = p_treeNode
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyGraphicItemEventSource__initFields this)
    (MyGraphicItemEventSource__uset_command this (deref l_command))
    (MyGraphicItemEventSource__uset_treeNode this (deref l_treeNode))
    return 0:i64
# jsig MyGraphicItemEventSource__new_2 i64 i64 -> i64
fn MyGraphicItemEventSource__new_2 (p_command p_treeNode)
    returning i64
    let p_command = (jI p_command)
    let p_treeNode = (jI p_treeNode)
    (MyGraphicItemEventSource__clinit)
    local this : i64 = (jnew (deref jcid_MyGraphicItemEventSource) (deref jsize_MyGraphicItemEventSource))
    (MyGraphicItemEventSource__init_2 (deref this) p_command p_treeNode)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyGraphicItemEventSource__init_3 i64 i64 i64 i64 -> i64
fn MyGraphicItemEventSource__init_3 (this p_command p_angle p_treeNode)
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
    (MyGraphicItemEventSource__initFields this)
    (MyGraphicItemEventSource__uset_command this (deref l_command))
    (MyGraphicItemEventSource__uset_treeNode this (deref l_treeNode))
    (jm_setAngle_1__hD this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyGraphicItemEventSource__new_3 i64 i64 i64 -> i64
fn MyGraphicItemEventSource__new_3 (p_command p_angle p_treeNode)
    returning i64
    let p_command = (jI p_command)
    let p_angle = (jI p_angle)
    let p_treeNode = (jI p_treeNode)
    (MyGraphicItemEventSource__clinit)
    local this : i64 = (jnew (deref jcid_MyGraphicItemEventSource) (deref jsize_MyGraphicItemEventSource))
    (MyGraphicItemEventSource__init_3 (deref this) p_command p_angle p_treeNode)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyGraphicItemEventSource__m_getCommand_0 i64 -> i64
fn MyGraphicItemEventSource__m_getCommand_0 (this)
    returning i64
    let this = (jI this)
    return (MyGraphicItemEventSource__uget_command this)
# jsig MyGraphicItemEventSource__m_getTreeNode_0 i64 -> i64
fn MyGraphicItemEventSource__m_getTreeNode_0 (this)
    returning i64
    let this = (jI this)
    return (MyGraphicItemEventSource__uget_treeNode this)
# jsig MyGraphicItemEventSource__m_getAngle_0 i64 -> i64
fn MyGraphicItemEventSource__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (MyGraphicItemEventSource__uget_angle this)
# jsig MyGraphicItemEventSource__m_setAngle_1__pD i64 i64 -> i64
fn MyGraphicItemEventSource__m_setAngle_1__pD (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (MyGraphicItemEventSource__uset_angle this (deref l_angle))
    return 0:i64

