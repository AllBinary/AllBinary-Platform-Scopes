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
# jclass TouchButtonUpResource extends TouchButtonResource
global TouchButtonUpResource__sinit = 0:i64
global TouchButtonUpResource__sv_instance = 0:i64
# jsig TouchButtonUpResource__sget_instance -> i64
fn TouchButtonUpResource__sget_instance ()
    returning i64
    (TouchButtonUpResource__clinit)
    return (deref TouchButtonUpResource__sv_instance)
# jsig TouchButtonUpResource__sset_instance i64 -> i64
fn TouchButtonUpResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonUpResource__clinit)
    TouchButtonUpResource__sv_instance = v
    return v
# jsig TouchButtonUpResource__clinit -> i64
fn TouchButtonUpResource__clinit ()
    returning i64
    if ((deref TouchButtonUpResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonUpResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonUpResource__sv_instance = (TouchButtonUpResource__new_0)
    return 0:i64
# jsig TouchButtonUpResource__initFields i64 -> i64
fn TouchButtonUpResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonUpResource__s_getInstance_0 -> i64
fn TouchButtonUpResource__s_getInstance_0 ()
    returning i64
    (TouchButtonUpResource__clinit)
    return (TouchButtonUpResource__sget_instance)
# jsig TouchButtonUpResource__init_0 i64 -> i64
fn TouchButtonUpResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_up_arrow_64_by_64.png") (jr_str "/touch_button_up_arrow_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonUpResource__initFields this)
    return 0:i64
# jsig TouchButtonUpResource__new_0 -> i64
fn TouchButtonUpResource__new_0 ()
    returning i64
    (TouchButtonUpResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonUpResource) (deref jsize_TouchButtonUpResource))
    (TouchButtonUpResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

