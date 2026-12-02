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
# jpackage org.allbinary.game.input.event
# jclass GameKeyEventUtil extends Object
global GameKeyEventUtil__sinit = 0:i64
# jsig GameKeyEventUtil__clinit -> i64
fn GameKeyEventUtil__clinit ()
    returning i64
    if ((deref GameKeyEventUtil__sinit) != 0:i64)
        return 0:i64
    GameKeyEventUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameKeyEventUtil__initFields i64 -> i64
fn GameKeyEventUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameKeyEventUtil__init_0 i64 -> i64
fn GameKeyEventUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventUtil__initFields this)
    return 0:i64
# jsig GameKeyEventUtil__new_0 -> i64
fn GameKeyEventUtil__new_0 ()
    returning i64
    (GameKeyEventUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyEventUtil) (deref jsize_GameKeyEventUtil))
    (GameKeyEventUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyEventUtil__s_getKey_1__pO i64 -> i64
fn GameKeyEventUtil__s_getKey_1__pO (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (GameKeyEventUtil__clinit)
    local l_anyType : i64 = p_anyType
    local l_gameKeyEvent : i64 = (deref l_anyType)
    return (jm_getKey_0 (deref l_gameKeyEvent))

