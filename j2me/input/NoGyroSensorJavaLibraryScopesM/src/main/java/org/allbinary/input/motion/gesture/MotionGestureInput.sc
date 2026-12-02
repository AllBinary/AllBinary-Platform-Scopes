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
# jpackage org.allbinary.input.motion.gesture
# jclass MotionGestureInput extends Input
global MotionGestureInput__sinit = 0:i64
# jsig MotionGestureInput__clinit -> i64
fn MotionGestureInput__clinit ()
    returning i64
    if ((deref MotionGestureInput__sinit) != 0:i64)
        return 0:i64
    MotionGestureInput__sinit = 1:i64
    (Input__clinit)
    return 0:i64
# jsig MotionGestureInput__initFields i64 -> i64
fn MotionGestureInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionGestureInput__init_2 i64 i64 i64 -> i64
fn MotionGestureInput__init_2 (this p_id p_name)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    (Input__init_2 this (deref l_id) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureInput__initFields this)
    local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hIO (deref l_inputFactory) (jm_getId_0 this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureInput__new_2 i64 i64 -> i64
fn MotionGestureInput__new_2 (p_id p_name)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    (MotionGestureInput__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureInput) (deref jsize_MotionGestureInput))
    (MotionGestureInput__init_2 (deref this) p_id p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

