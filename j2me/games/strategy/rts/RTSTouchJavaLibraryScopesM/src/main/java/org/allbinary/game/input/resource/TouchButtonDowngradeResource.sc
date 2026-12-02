#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2007 AllBinary 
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
# jpackage org.allbinary.game.input.resource
# jclass TouchButtonDowngradeResource extends TouchButtonResource
global TouchButtonDowngradeResource__sinit = 0:i64
global TouchButtonDowngradeResource__sv_instance = 0:i64
# jsig TouchButtonDowngradeResource__sget_instance -> i64
fn TouchButtonDowngradeResource__sget_instance ()
    returning i64
    (TouchButtonDowngradeResource__clinit)
    return (deref TouchButtonDowngradeResource__sv_instance)
# jsig TouchButtonDowngradeResource__sset_instance i64 -> i64
fn TouchButtonDowngradeResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonDowngradeResource__clinit)
    TouchButtonDowngradeResource__sv_instance = v
    return v
# jsig TouchButtonDowngradeResource__clinit -> i64
fn TouchButtonDowngradeResource__clinit ()
    returning i64
    if ((deref TouchButtonDowngradeResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonDowngradeResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonDowngradeResource__sv_instance = (TouchButtonDowngradeResource__new_0)
    return 0:i64
# jsig TouchButtonDowngradeResource__initFields i64 -> i64
fn TouchButtonDowngradeResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonDowngradeResource__s_getInstance_0 -> i64
fn TouchButtonDowngradeResource__s_getInstance_0 ()
    returning i64
    (TouchButtonDowngradeResource__clinit)
    return (TouchButtonDowngradeResource__sget_instance)
# jsig TouchButtonDowngradeResource__init_0 i64 -> i64
fn TouchButtonDowngradeResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_downgrade_64_by_64.png") (jr_str "/touch_button_downgrade_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonDowngradeResource__initFields this)
    return 0:i64
# jsig TouchButtonDowngradeResource__new_0 -> i64
fn TouchButtonDowngradeResource__new_0 ()
    returning i64
    (TouchButtonDowngradeResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonDowngradeResource) (deref jsize_TouchButtonDowngradeResource))
    (TouchButtonDowngradeResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

