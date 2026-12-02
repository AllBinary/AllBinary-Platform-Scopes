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
# jpackage org.allbinary.canvas
# jclass RunnableCanvasRefreshHelper extends Processor
# jfield RunnableCanvasRefreshHelper runnableCanvas
global RunnableCanvasRefreshHelper__sinit = 0:i64
# jsig RunnableCanvasRefreshHelper__clinit -> i64
fn RunnableCanvasRefreshHelper__clinit ()
    returning i64
    if ((deref RunnableCanvasRefreshHelper__sinit) != 0:i64)
        return 0:i64
    RunnableCanvasRefreshHelper__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig RunnableCanvasRefreshHelper__initFields i64 -> i64
fn RunnableCanvasRefreshHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunnableCanvasRefreshHelper__init_1 i64 i64 -> i64
fn RunnableCanvasRefreshHelper__init_1 (this p_runnableCanvas)
    returning i64
    let this = (jI this)
    let p_runnableCanvas = (jI p_runnableCanvas)
    local l_runnableCanvas : i64 = p_runnableCanvas
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvasRefreshHelper__initFields this)
    (RunnableCanvasRefreshHelper__uset_runnableCanvas this (deref l_runnableCanvas))
    return 0:i64
# jsig RunnableCanvasRefreshHelper__new_1 i64 -> i64
fn RunnableCanvasRefreshHelper__new_1 (p_runnableCanvas)
    returning i64
    let p_runnableCanvas = (jI p_runnableCanvas)
    (RunnableCanvasRefreshHelper__clinit)
    local this : i64 = (jnew (deref jcid_RunnableCanvasRefreshHelper) (deref jsize_RunnableCanvasRefreshHelper))
    (RunnableCanvasRefreshHelper__init_1 (deref this) p_runnableCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RunnableCanvasRefreshHelper__m_process_0 i64 -> i64
fn RunnableCanvasRefreshHelper__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_repaint_0 (RunnableCanvasRefreshHelper__uget_runnableCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

