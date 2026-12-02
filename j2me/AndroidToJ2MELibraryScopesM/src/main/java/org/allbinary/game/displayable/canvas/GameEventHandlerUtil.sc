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
# jclass GameEventHandlerUtil extends Object
global GameEventHandlerUtil__sinit = 0:i64
# jsig GameEventHandlerUtil__clinit -> i64
fn GameEventHandlerUtil__clinit ()
    returning i64
    if ((deref GameEventHandlerUtil__sinit) != 0:i64)
        return 0:i64
    GameEventHandlerUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameEventHandlerUtil__initFields i64 -> i64
fn GameEventHandlerUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameEventHandlerUtil__init_0 i64 -> i64
fn GameEventHandlerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameEventHandlerUtil__initFields this)
# jsig GameEventHandlerUtil__new_0 -> i64
fn GameEventHandlerUtil__new_0 ()
    returning i64
    (GameEventHandlerUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameEventHandlerUtil) (deref jsize_GameEventHandlerUtil))
    (GameEventHandlerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameEventHandlerUtil__s_removeAllListeners_0 -> i64
fn GameEventHandlerUtil__s_removeAllListeners_0 ()
    returning i64
    (GameEventHandlerUtil__clinit)
    (jm_removeAllListeners_0 (BasicMotionGesturesHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (GameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_0 (GameInputMotionEventProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

