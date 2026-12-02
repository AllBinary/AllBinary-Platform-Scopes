#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2026 AllBinary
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
# jpackage org.allbinary.game.displayable.canvas
# jclass InitGameProcessor extends Processor
# jfield InitGameProcessor gameCanvas
global InitGameProcessor__sinit = 0:i64
# jsig InitGameProcessor__clinit -> i64
fn InitGameProcessor__clinit ()
    returning i64
    if ((deref InitGameProcessor__sinit) != 0:i64)
        return 0:i64
    InitGameProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig InitGameProcessor__initFields i64 -> i64
fn InitGameProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InitGameProcessor__init_1 i64 i64 -> i64
fn InitGameProcessor__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitGameProcessor__initFields this)
    (InitGameProcessor__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig InitGameProcessor__new_1 i64 -> i64
fn InitGameProcessor__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (InitGameProcessor__clinit)
    local this : i64 = (jnew (deref jcid_InitGameProcessor) (deref jsize_InitGameProcessor))
    (InitGameProcessor__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitGameProcessor__m_process_0 i64 -> i64
fn InitGameProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isInGame_0 (ProgressCanvasFactory__s_getInstance_0)))
        (jm_setProcessGameProcessorInit_0 (InitGameProcessor__uget_gameCanvas this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

