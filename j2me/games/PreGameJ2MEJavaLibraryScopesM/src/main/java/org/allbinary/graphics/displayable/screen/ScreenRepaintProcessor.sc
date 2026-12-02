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
# jpackage org.allbinary.graphics.displayable.screen
# jclass ScreenRepaintProcessor extends Processor
# jfield ScreenRepaintProcessor displayable
global ScreenRepaintProcessor__sinit = 0:i64
# jsig ScreenRepaintProcessor__clinit -> i64
fn ScreenRepaintProcessor__clinit ()
    returning i64
    if ((deref ScreenRepaintProcessor__sinit) != 0:i64)
        return 0:i64
    ScreenRepaintProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig ScreenRepaintProcessor__initFields i64 -> i64
fn ScreenRepaintProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenRepaintProcessor__init_1 i64 i64 -> i64
fn ScreenRepaintProcessor__init_1 (this p_displayable)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    local l_displayable : i64 = p_displayable
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenRepaintProcessor__initFields this)
    (ScreenRepaintProcessor__uset_displayable this (deref l_displayable))
    return 0:i64
# jsig ScreenRepaintProcessor__new_1 i64 -> i64
fn ScreenRepaintProcessor__new_1 (p_displayable)
    returning i64
    let p_displayable = (jI p_displayable)
    (ScreenRepaintProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ScreenRepaintProcessor) (deref jsize_ScreenRepaintProcessor))
    (ScreenRepaintProcessor__init_1 (deref this) p_displayable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenRepaintProcessor__m_process_0 i64 -> i64
fn ScreenRepaintProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (ScreenRepaintUtil__s_repaint_1__hO (ScreenRepaintProcessor__uget_displayable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

