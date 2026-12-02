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
# jclass TouchButtonStrafeLeftResource extends TouchButtonResource
global TouchButtonStrafeLeftResource__sinit = 0:i64
global TouchButtonStrafeLeftResource__sv_instance = 0:i64
# jsig TouchButtonStrafeLeftResource__sget_instance -> i64
fn TouchButtonStrafeLeftResource__sget_instance ()
    returning i64
    (TouchButtonStrafeLeftResource__clinit)
    return (deref TouchButtonStrafeLeftResource__sv_instance)
# jsig TouchButtonStrafeLeftResource__sset_instance i64 -> i64
fn TouchButtonStrafeLeftResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonStrafeLeftResource__clinit)
    TouchButtonStrafeLeftResource__sv_instance = v
    return v
# jsig TouchButtonStrafeLeftResource__clinit -> i64
fn TouchButtonStrafeLeftResource__clinit ()
    returning i64
    if ((deref TouchButtonStrafeLeftResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonStrafeLeftResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonStrafeLeftResource__sv_instance = (TouchButtonStrafeLeftResource__new_0)
    return 0:i64
# jsig TouchButtonStrafeLeftResource__initFields i64 -> i64
fn TouchButtonStrafeLeftResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonStrafeLeftResource__s_getInstance_0 -> i64
fn TouchButtonStrafeLeftResource__s_getInstance_0 ()
    returning i64
    (TouchButtonStrafeLeftResource__clinit)
    return (TouchButtonStrafeLeftResource__sget_instance)
# jsig TouchButtonStrafeLeftResource__init_0 i64 -> i64
fn TouchButtonStrafeLeftResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_strafe_left_arrow_64_by_64.png") (jr_str "/touch_button_strafe_left_arrow_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonStrafeLeftResource__initFields this)
    return 0:i64
# jsig TouchButtonStrafeLeftResource__new_0 -> i64
fn TouchButtonStrafeLeftResource__new_0 ()
    returning i64
    (TouchButtonStrafeLeftResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonStrafeLeftResource) (deref jsize_TouchButtonStrafeLeftResource))
    (TouchButtonStrafeLeftResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

