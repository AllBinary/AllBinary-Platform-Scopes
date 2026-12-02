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
# jclass MyCanvasEvent extends EventObject
global MyCanvasEvent__sinit = 0:i64
# jsig MyCanvasEvent__clinit -> i64
fn MyCanvasEvent__clinit ()
    returning i64
    if ((deref MyCanvasEvent__sinit) != 0:i64)
        return 0:i64
    MyCanvasEvent__sinit = 1:i64
    (EventObject__clinit)
    return 0:i64
# jsig MyCanvasEvent__initFields i64 -> i64
fn MyCanvasEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyCanvasEvent__init_1 i64 i64 -> i64
fn MyCanvasEvent__init_1 (this p_source)
    returning i64
    let this = (jI this)
    let p_source = (jI p_source)
    local l_source : i64 = p_source
    (EventObject__init_1 this (deref l_source))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvasEvent__initFields this)
    return 0:i64
# jsig MyCanvasEvent__new_1 i64 -> i64
fn MyCanvasEvent__new_1 (p_source)
    returning i64
    let p_source = (jI p_source)
    (MyCanvasEvent__clinit)
    local this : i64 = (jnew (deref jcid_MyCanvasEvent) (deref jsize_MyCanvasEvent))
    (MyCanvasEvent__init_1 (deref this) p_source)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyCanvasEvent__m_getSource_0 i64 -> i64
fn MyCanvasEvent__m_getSource_0 (this)
    returning i64
    let this = (jI this)
    return (EventObject__m_getSource_0 this)
# jsig MyCanvasEvent__m_toString_0 i64 -> i64
fn MyCanvasEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (EventObject__m_toString_0 this)
# jsig MyCanvasEvent__m_getCommand_0 i64 -> i64
fn MyCanvasEvent__m_getCommand_0 (this)
    returning i64
    let this = (jI this)
    local l_myEventSource : i64 = (jm_getSource_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCommand_0 (deref l_myEventSource))
# jsig MyCanvasEvent__m_getTreeNode_0 i64 -> i64
fn MyCanvasEvent__m_getTreeNode_0 (this)
    returning i64
    let this = (jI this)
    local l_myEventSource : i64 = (jm_getSource_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getTreeNode_0 (deref l_myEventSource))
# jsig MyCanvasEvent__m_getAngle_0 i64 -> i64
fn MyCanvasEvent__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    local l_myEventSource : i64 = (jm_getSource_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getAngle_0 (deref l_myEventSource))

