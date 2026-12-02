#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.game.behavior.topview
# jclass InitialJumpBehavior extends Object
global InitialJumpBehavior__sinit = 0:i64
# jsig InitialJumpBehavior__clinit -> i64
fn InitialJumpBehavior__clinit ()
    returning i64
    if ((deref InitialJumpBehavior__sinit) != 0:i64)
        return 0:i64
    InitialJumpBehavior__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InitialJumpBehavior__initFields i64 -> i64
fn InitialJumpBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InitialJumpBehavior__init_0 i64 -> i64
fn InitialJumpBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InitialJumpBehavior__initFields this)
# jsig InitialJumpBehavior__new_0 -> i64
fn InitialJumpBehavior__new_0 ()
    returning i64
    (InitialJumpBehavior__clinit)
    local this : i64 = (jnew (deref jcid_InitialJumpBehavior) (deref jsize_InitialJumpBehavior))
    (InitialJumpBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitialJumpBehavior__m_process_0 i64 -> i64
fn InitialJumpBehavior__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

