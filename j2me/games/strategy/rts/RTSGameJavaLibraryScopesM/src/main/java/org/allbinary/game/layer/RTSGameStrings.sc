#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass RTSGameStrings extends Object
# jfield RTSGameStrings DRAG_TO_SPOT NOT_YOURS NEW_UNIT NEW_WAYPOINT BUILDING UPGRADE DOWNGRADE NO_MONEY SPOT_TAKEN BUILDING_COLLISION STRUCTURE_TO_CLOSE MAP_EDGE ROAD_COLLISION SELECT_BUILD_SPOT BUILD_ON_PATH DRAGGABLE
global RTSGameStrings__sinit = 0:i64
global RTSGameStrings__sv_instance = 0:i64
# jsig RTSGameStrings__sget_instance -> i64
fn RTSGameStrings__sget_instance ()
    returning i64
    (RTSGameStrings__clinit)
    return (deref RTSGameStrings__sv_instance)
# jsig RTSGameStrings__sset_instance i64 -> i64
fn RTSGameStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (RTSGameStrings__clinit)
    RTSGameStrings__sv_instance = v
    return v
# jsig RTSGameStrings__clinit -> i64
fn RTSGameStrings__clinit ()
    returning i64
    if ((deref RTSGameStrings__sinit) != 0:i64)
        return 0:i64
    RTSGameStrings__sinit = 1:i64
    (Object__clinit)
    RTSGameStrings__sv_instance = (RTSGameStrings__new_0)
    return 0:i64
# jsig RTSGameStrings__initFields i64 -> i64
fn RTSGameStrings__initFields (this)
    returning i64
    let this = (jI this)
    (RTSGameStrings__uset_DRAG_TO_SPOT this (jr_str "Please Drag"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_NOT_YOURS this (jr_str "Not Yours"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_NEW_UNIT this (jr_str "New Unit"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_NEW_WAYPOINT this (jr_str "New Waypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_BUILDING this (jr_str "Building"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_UPGRADE this (jr_str "Upgrading"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_DOWNGRADE this (jr_str "Downgrading"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_NO_MONEY this (jr_str "Not Enough Money"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_SPOT_TAKEN this (jr_str "Spot Taken"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_BUILDING_COLLISION this (jr_str "Building Collision"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_STRUCTURE_TO_CLOSE this (jr_str "Building To Close"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_MAP_EDGE this (jr_str "Map Edge"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_ROAD_COLLISION this (jr_str "Road Collision"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_SELECT_BUILD_SPOT this (jr_str "Select Build Spot"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_BUILD_ON_PATH this (jr_str "Not On Path"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameStrings__uset_DRAGGABLE this (jr_str "Draggable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSGameStrings__init_0 i64 -> i64
fn RTSGameStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSGameStrings__initFields this)
# jsig RTSGameStrings__new_0 -> i64
fn RTSGameStrings__new_0 ()
    returning i64
    (RTSGameStrings__clinit)
    local this : i64 = (jnew (deref jcid_RTSGameStrings) (deref jsize_RTSGameStrings))
    (RTSGameStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSGameStrings__s_getInstance_0 -> i64
fn RTSGameStrings__s_getInstance_0 ()
    returning i64
    (RTSGameStrings__clinit)
    return (RTSGameStrings__sget_instance)

