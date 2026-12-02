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
# jclass TouchButtonDownResource extends TouchButtonResource
global TouchButtonDownResource__sinit = 0:i64
global TouchButtonDownResource__sv_instance = 0:i64
# jsig TouchButtonDownResource__sget_instance -> i64
fn TouchButtonDownResource__sget_instance ()
    returning i64
    (TouchButtonDownResource__clinit)
    return (deref TouchButtonDownResource__sv_instance)
# jsig TouchButtonDownResource__sset_instance i64 -> i64
fn TouchButtonDownResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonDownResource__clinit)
    TouchButtonDownResource__sv_instance = v
    return v
# jsig TouchButtonDownResource__clinit -> i64
fn TouchButtonDownResource__clinit ()
    returning i64
    if ((deref TouchButtonDownResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonDownResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonDownResource__sv_instance = (TouchButtonDownResource__new_0)
    return 0:i64
# jsig TouchButtonDownResource__initFields i64 -> i64
fn TouchButtonDownResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonDownResource__s_getInstance_0 -> i64
fn TouchButtonDownResource__s_getInstance_0 ()
    returning i64
    (TouchButtonDownResource__clinit)
    return (TouchButtonDownResource__sget_instance)
# jsig TouchButtonDownResource__init_0 i64 -> i64
fn TouchButtonDownResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_down_arrow_64_by_64.png") (jr_str "/touch_button_down_arrow_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonDownResource__initFields this)
    return 0:i64
# jsig TouchButtonDownResource__new_0 -> i64
fn TouchButtonDownResource__new_0 ()
    returning i64
    (TouchButtonDownResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonDownResource) (deref jsize_TouchButtonDownResource))
    (TouchButtonDownResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

