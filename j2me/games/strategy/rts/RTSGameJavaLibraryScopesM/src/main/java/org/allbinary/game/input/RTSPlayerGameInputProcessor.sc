#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.input
# jclass RTSPlayerGameInputProcessor extends GameInputProcessor
# jfield RTSPlayerGameInputProcessor rtsPlayerGameInput
global RTSPlayerGameInputProcessor__sinit = 0:i64
# jsig RTSPlayerGameInputProcessor__clinit -> i64
fn RTSPlayerGameInputProcessor__clinit ()
    returning i64
    if ((deref RTSPlayerGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    RTSPlayerGameInputProcessor__sinit = 1:i64
    (GameInputProcessor__clinit)
    return 0:i64
# jsig RTSPlayerGameInputProcessor__initFields i64 -> i64
fn RTSPlayerGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSPlayerGameInputProcessor__init_1 i64 i64 -> i64
fn RTSPlayerGameInputProcessor__init_1 (this p_rtsPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_rtsPlayerGameInput = (jI p_rtsPlayerGameInput)
    local l_rtsPlayerGameInput : i64 = p_rtsPlayerGameInput
    (GameInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSPlayerGameInputProcessor__initFields this)
    (RTSPlayerGameInputProcessor__uset_rtsPlayerGameInput this (deref l_rtsPlayerGameInput))
    return 0:i64
# jsig RTSPlayerGameInputProcessor__new_1 i64 -> i64
fn RTSPlayerGameInputProcessor__new_1 (p_rtsPlayerGameInput)
    returning i64
    let p_rtsPlayerGameInput = (jI p_rtsPlayerGameInput)
    (RTSPlayerGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_RTSPlayerGameInputProcessor) (deref jsize_RTSPlayerGameInputProcessor))
    (RTSPlayerGameInputProcessor__init_1 (deref this) p_rtsPlayerGameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

