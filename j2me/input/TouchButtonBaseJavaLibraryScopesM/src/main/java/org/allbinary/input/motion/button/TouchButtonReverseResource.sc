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
# jclass TouchButtonReverseResource extends TouchButtonResource
global TouchButtonReverseResource__sinit = 0:i64
global TouchButtonReverseResource__sv_instance = 0:i64
# jsig TouchButtonReverseResource__sget_instance -> i64
fn TouchButtonReverseResource__sget_instance ()
    returning i64
    (TouchButtonReverseResource__clinit)
    return (deref TouchButtonReverseResource__sv_instance)
# jsig TouchButtonReverseResource__sset_instance i64 -> i64
fn TouchButtonReverseResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonReverseResource__clinit)
    TouchButtonReverseResource__sv_instance = v
    return v
# jsig TouchButtonReverseResource__clinit -> i64
fn TouchButtonReverseResource__clinit ()
    returning i64
    if ((deref TouchButtonReverseResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonReverseResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonReverseResource__sv_instance = (TouchButtonReverseResource__new_0)
    return 0:i64
# jsig TouchButtonReverseResource__initFields i64 -> i64
fn TouchButtonReverseResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonReverseResource__s_getInstance_0 -> i64
fn TouchButtonReverseResource__s_getInstance_0 ()
    returning i64
    (TouchButtonReverseResource__clinit)
    return (TouchButtonReverseResource__sget_instance)
# jsig TouchButtonReverseResource__init_0 i64 -> i64
fn TouchButtonReverseResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_reverse_64_by_64.png") (jr_str "/touch_button_reverse_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonReverseResource__initFields this)
    return 0:i64
# jsig TouchButtonReverseResource__new_0 -> i64
fn TouchButtonReverseResource__new_0 ()
    returning i64
    (TouchButtonReverseResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonReverseResource) (deref jsize_TouchButtonReverseResource))
    (TouchButtonReverseResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

