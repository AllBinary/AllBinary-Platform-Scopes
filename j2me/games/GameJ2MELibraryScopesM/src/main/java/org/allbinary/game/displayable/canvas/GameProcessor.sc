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
# jpackage org.allbinary.game.displayable.canvas
# jclass GameProcessor extends Processor
# jfield GameProcessor gameCanvas
global GameProcessor__sinit = 0:i64
# jsig GameProcessor__clinit -> i64
fn GameProcessor__clinit ()
    returning i64
    if ((deref GameProcessor__sinit) != 0:i64)
        return 0:i64
    GameProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig GameProcessor__initFields i64 -> i64
fn GameProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameProcessor__init_1 i64 i64 -> i64
fn GameProcessor__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameProcessor__initFields this)
    (GameProcessor__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig GameProcessor__new_1 i64 -> i64
fn GameProcessor__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (GameProcessor__clinit)
    local this : i64 = (jnew (deref jcid_GameProcessor) (deref jsize_GameProcessor))
    (GameProcessor__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameProcessor__m_process_0 i64 -> i64
fn GameProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_processPlayingGame_0 (GameProcessor__uget_gameCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

