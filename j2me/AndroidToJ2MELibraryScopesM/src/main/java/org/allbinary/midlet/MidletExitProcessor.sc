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
# jpackage org.allbinary.midlet
# jclass MidletExitProcessor extends Processor
# jfield MidletExitProcessor midlet
global MidletExitProcessor__sinit = 0:i64
# jsig MidletExitProcessor__clinit -> i64
fn MidletExitProcessor__clinit ()
    returning i64
    if ((deref MidletExitProcessor__sinit) != 0:i64)
        return 0:i64
    MidletExitProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig MidletExitProcessor__initFields i64 -> i64
fn MidletExitProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MidletExitProcessor__init_1 i64 i64 -> i64
fn MidletExitProcessor__init_1 (this p_midlet)
    returning i64
    let this = (jI this)
    let p_midlet = (jI p_midlet)
    local l_midlet : i64 = p_midlet
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MidletExitProcessor__initFields this)
    (MidletExitProcessor__uset_midlet this (deref l_midlet))
    return 0:i64
# jsig MidletExitProcessor__new_1 i64 -> i64
fn MidletExitProcessor__new_1 (p_midlet)
    returning i64
    let p_midlet = (jI p_midlet)
    (MidletExitProcessor__clinit)
    local this : i64 = (jnew (deref jcid_MidletExitProcessor) (deref jsize_MidletExitProcessor))
    (MidletExitProcessor__init_1 (deref this) p_midlet)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MidletExitProcessor__m_process_0 i64 -> i64
fn MidletExitProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_exit_0 (MidletExitProcessor__uget_midlet this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

