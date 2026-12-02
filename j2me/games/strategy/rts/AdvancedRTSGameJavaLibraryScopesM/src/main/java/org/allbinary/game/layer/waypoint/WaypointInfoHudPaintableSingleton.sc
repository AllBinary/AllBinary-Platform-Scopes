#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.waypoint
# jclass WaypointInfoHudPaintableSingleton extends Object
global WaypointInfoHudPaintableSingleton__sinit = 0:i64
global WaypointInfoHudPaintableSingleton__sv_instance = 0:i64
# jsig WaypointInfoHudPaintableSingleton__sget_instance -> i64
fn WaypointInfoHudPaintableSingleton__sget_instance ()
    returning i64
    (WaypointInfoHudPaintableSingleton__clinit)
    return (deref WaypointInfoHudPaintableSingleton__sv_instance)
# jsig WaypointInfoHudPaintableSingleton__sset_instance i64 -> i64
fn WaypointInfoHudPaintableSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (WaypointInfoHudPaintableSingleton__clinit)
    WaypointInfoHudPaintableSingleton__sv_instance = v
    return v
# jsig WaypointInfoHudPaintableSingleton__clinit -> i64
fn WaypointInfoHudPaintableSingleton__clinit ()
    returning i64
    if ((deref WaypointInfoHudPaintableSingleton__sinit) != 0:i64)
        return 0:i64
    WaypointInfoHudPaintableSingleton__sinit = 1:i64
    (Object__clinit)
    WaypointInfoHudPaintableSingleton__sv_instance = (WaypointInfoHudPaintable__new_0)
    return 0:i64
# jsig WaypointInfoHudPaintableSingleton__initFields i64 -> i64
fn WaypointInfoHudPaintableSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointInfoHudPaintableSingleton__init_0 i64 -> i64
fn WaypointInfoHudPaintableSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointInfoHudPaintableSingleton__initFields this)
# jsig WaypointInfoHudPaintableSingleton__new_0 -> i64
fn WaypointInfoHudPaintableSingleton__new_0 ()
    returning i64
    (WaypointInfoHudPaintableSingleton__clinit)
    local this : i64 = (jnew (deref jcid_WaypointInfoHudPaintableSingleton) (deref jsize_WaypointInfoHudPaintableSingleton))
    (WaypointInfoHudPaintableSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointInfoHudPaintableSingleton__s_getInstance_0 -> i64
fn WaypointInfoHudPaintableSingleton__s_getInstance_0 ()
    returning i64
    (WaypointInfoHudPaintableSingleton__clinit)
    return (WaypointInfoHudPaintableSingleton__sget_instance)

