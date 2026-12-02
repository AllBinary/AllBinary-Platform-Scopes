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
# jclass TouchButtonTurnRightResource extends TouchButtonResource
global TouchButtonTurnRightResource__sinit = 0:i64
global TouchButtonTurnRightResource__sv_instance = 0:i64
# jsig TouchButtonTurnRightResource__sget_instance -> i64
fn TouchButtonTurnRightResource__sget_instance ()
    returning i64
    (TouchButtonTurnRightResource__clinit)
    return (deref TouchButtonTurnRightResource__sv_instance)
# jsig TouchButtonTurnRightResource__sset_instance i64 -> i64
fn TouchButtonTurnRightResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonTurnRightResource__clinit)
    TouchButtonTurnRightResource__sv_instance = v
    return v
# jsig TouchButtonTurnRightResource__clinit -> i64
fn TouchButtonTurnRightResource__clinit ()
    returning i64
    if ((deref TouchButtonTurnRightResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonTurnRightResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonTurnRightResource__sv_instance = (TouchButtonTurnRightResource__new_0)
    return 0:i64
# jsig TouchButtonTurnRightResource__initFields i64 -> i64
fn TouchButtonTurnRightResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonTurnRightResource__s_getInstance_0 -> i64
fn TouchButtonTurnRightResource__s_getInstance_0 ()
    returning i64
    (TouchButtonTurnRightResource__clinit)
    return (TouchButtonTurnRightResource__sget_instance)
# jsig TouchButtonTurnRightResource__init_0 i64 -> i64
fn TouchButtonTurnRightResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_turn_right_arrow_64_by_64.png") (jr_str "/touch_button_turn_right_arrow_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonTurnRightResource__initFields this)
    return 0:i64
# jsig TouchButtonTurnRightResource__new_0 -> i64
fn TouchButtonTurnRightResource__new_0 ()
    returning i64
    (TouchButtonTurnRightResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonTurnRightResource) (deref jsize_TouchButtonTurnRightResource))
    (TouchButtonTurnRightResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

