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
# jclass TouchButtonUpgradeResource extends TouchButtonResource
global TouchButtonUpgradeResource__sinit = 0:i64
global TouchButtonUpgradeResource__sv_instance = 0:i64
# jsig TouchButtonUpgradeResource__sget_instance -> i64
fn TouchButtonUpgradeResource__sget_instance ()
    returning i64
    (TouchButtonUpgradeResource__clinit)
    return (deref TouchButtonUpgradeResource__sv_instance)
# jsig TouchButtonUpgradeResource__sset_instance i64 -> i64
fn TouchButtonUpgradeResource__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchButtonUpgradeResource__clinit)
    TouchButtonUpgradeResource__sv_instance = v
    return v
# jsig TouchButtonUpgradeResource__clinit -> i64
fn TouchButtonUpgradeResource__clinit ()
    returning i64
    if ((deref TouchButtonUpgradeResource__sinit) != 0:i64)
        return 0:i64
    TouchButtonUpgradeResource__sinit = 1:i64
    (TouchButtonResource__clinit)
    TouchButtonUpgradeResource__sv_instance = (TouchButtonUpgradeResource__new_0)
    return 0:i64
# jsig TouchButtonUpgradeResource__initFields i64 -> i64
fn TouchButtonUpgradeResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonUpgradeResource__s_getInstance_0 -> i64
fn TouchButtonUpgradeResource__s_getInstance_0 ()
    returning i64
    (TouchButtonUpgradeResource__clinit)
    return (TouchButtonUpgradeResource__sget_instance)
# jsig TouchButtonUpgradeResource__init_0 i64 -> i64
fn TouchButtonUpgradeResource__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonResource__init_2 this (jr_str "/touch_button_upgrade_64_by_64.png") (jr_str "/touch_button_upgrade_hint_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonUpgradeResource__initFields this)
    return 0:i64
# jsig TouchButtonUpgradeResource__new_0 -> i64
fn TouchButtonUpgradeResource__new_0 ()
    returning i64
    (TouchButtonUpgradeResource__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonUpgradeResource) (deref jsize_TouchButtonUpgradeResource))
    (TouchButtonUpgradeResource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

