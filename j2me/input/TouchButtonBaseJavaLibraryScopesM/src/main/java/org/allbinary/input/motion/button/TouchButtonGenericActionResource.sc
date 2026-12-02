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
# jclass TouchButtonGenericActionResource extends TouchButtonResource
global TouchButtonGenericActionResource__sinit = 0:i64
global TouchButtonGenericActionResource__sv_instance = 0:i64
# jsig TouchButtonGenericActionResource__sget_instance -> i64
fn TouchButtonGenericActionResource__sget_instance ()
    returning i64
    (TouchButtonGenericActionResource__clinit)
    return (deref TouchButtonGenericActionResource__sv_instance)
# jsig TouchButtonGenericActionResource__sset_instance i64 -> i64
fn TouchButtonGenericActionResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonGenericActionResource__clinit)
    TouchButtonGenericActionResource__sv_instance = v
    return v
# jsig TouchButtonGenericActionResource__clinit -> i64
fn TouchButtonGenericActionResource__clinit ()
    returning i64
    if ((deref TouchButtonGenericActionResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonGenericActionResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonGenericActionResource__sv_instance = (TouchButtonGenericActionResource__new_0)
    return 0:i64
# jsig TouchButtonGenericActionResource__initFields i64 -> i64
fn TouchButtonGenericActionResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonGenericActionResource__s_getInstance_0 -> i64
fn TouchButtonGenericActionResource__s_getInstance_0 ()
    returning i64
    (TouchButtonGenericActionResource__clinit)
    return (TouchButtonGenericActionResource__sget_instance)
# jsig TouchButtonGenericActionResource__init_0 i64 -> i64
fn TouchButtonGenericActionResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_generic_action_64_by_64.png") (jr_str "/touch_button_generic_action_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonGenericActionResource__initFields this)
    return 0:i64
# jsig TouchButtonGenericActionResource__new_0 -> i64
fn TouchButtonGenericActionResource__new_0 ()
    returning i64
    (TouchButtonGenericActionResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonGenericActionResource) (deref jsize_TouchButtonGenericActionResource))
    (TouchButtonGenericActionResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

