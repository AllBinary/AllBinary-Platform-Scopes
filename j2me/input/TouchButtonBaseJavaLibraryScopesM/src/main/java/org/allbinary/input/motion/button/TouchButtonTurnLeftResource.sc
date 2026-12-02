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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonTurnLeftResource extends TouchButtonResource
global TouchButtonTurnLeftResource__sinit = 0:i64
global TouchButtonTurnLeftResource__sv_instance = 0:i64
# jsig TouchButtonTurnLeftResource__sget_instance -> i64
fn TouchButtonTurnLeftResource__sget_instance ()
    returning i64
    (TouchButtonTurnLeftResource__clinit)
    return (deref TouchButtonTurnLeftResource__sv_instance)
# jsig TouchButtonTurnLeftResource__sset_instance i64 -> i64
fn TouchButtonTurnLeftResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonTurnLeftResource__clinit)
    TouchButtonTurnLeftResource__sv_instance = v
    return v
# jsig TouchButtonTurnLeftResource__clinit -> i64
fn TouchButtonTurnLeftResource__clinit ()
    returning i64
    if ((deref TouchButtonTurnLeftResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonTurnLeftResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonTurnLeftResource__sv_instance = (TouchButtonTurnLeftResource__new_0)
    return 0:i64
# jsig TouchButtonTurnLeftResource__initFields i64 -> i64
fn TouchButtonTurnLeftResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonTurnLeftResource__s_getInstance_0 -> i64
fn TouchButtonTurnLeftResource__s_getInstance_0 ()
    returning i64
    (TouchButtonTurnLeftResource__clinit)
    return (TouchButtonTurnLeftResource__sget_instance)
# jsig TouchButtonTurnLeftResource__init_0 i64 -> i64
fn TouchButtonTurnLeftResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_turn_left_arrow_64_by_64.png") (jr_str "/touch_button_turn_left_arrow_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonTurnLeftResource__initFields this)
    return 0:i64
# jsig TouchButtonTurnLeftResource__new_0 -> i64
fn TouchButtonTurnLeftResource__new_0 ()
    returning i64
    (TouchButtonTurnLeftResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonTurnLeftResource) (deref jsize_TouchButtonTurnLeftResource))
    (TouchButtonTurnLeftResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

