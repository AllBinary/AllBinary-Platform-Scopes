#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media.graphics.geography.map.topview
# jclass BasicTopViewGeographicMapStrings extends Object
# jfield BasicTopViewGeographicMapStrings DEFAULT OTHER WALL OFF_MAP FLOOR DOOR STAIRS_UP STAIRS_DOWN
global BasicTopViewGeographicMapStrings__sinit = 0:i64
global BasicTopViewGeographicMapStrings__sv_instance = 0:i64
# jsig BasicTopViewGeographicMapStrings__sget_instance -> i64
fn BasicTopViewGeographicMapStrings__sget_instance ()
    returning i64
    (BasicTopViewGeographicMapStrings__clinit)
    return (deref BasicTopViewGeographicMapStrings__sv_instance)
# jsig BasicTopViewGeographicMapStrings__sset_instance i64 -> i64
fn BasicTopViewGeographicMapStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicTopViewGeographicMapStrings__clinit)
    BasicTopViewGeographicMapStrings__sv_instance = v
    return v
# jsig BasicTopViewGeographicMapStrings__clinit -> i64
fn BasicTopViewGeographicMapStrings__clinit ()
    returning i64
    if ((deref BasicTopViewGeographicMapStrings__sinit) != 0:i64)
        return 0:i64
    BasicTopViewGeographicMapStrings__sinit = 1:i64
    (Object__clinit)
    BasicTopViewGeographicMapStrings__sv_instance = (BasicTopViewGeographicMapStrings__new_0)
    return 0:i64
# jsig BasicTopViewGeographicMapStrings__initFields i64 -> i64
fn BasicTopViewGeographicMapStrings__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTopViewGeographicMapStrings__uset_DEFAULT this (jr_str "Default"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_OTHER this (jr_str "Other"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_WALL this (jr_str "Wall"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_OFF_MAP this (jr_str "OffMap"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_FLOOR this (jr_str "Floor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_DOOR this (jr_str "Door"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_STAIRS_UP this (jr_str "StairsUp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTopViewGeographicMapStrings__uset_STAIRS_DOWN this (jr_str "StairsDown"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTopViewGeographicMapStrings__init_0 i64 -> i64
fn BasicTopViewGeographicMapStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicTopViewGeographicMapStrings__initFields this)
# jsig BasicTopViewGeographicMapStrings__new_0 -> i64
fn BasicTopViewGeographicMapStrings__new_0 ()
    returning i64
    (BasicTopViewGeographicMapStrings__clinit)
    local this : i64 = (jnew (deref jcid_BasicTopViewGeographicMapStrings) (deref jsize_BasicTopViewGeographicMapStrings))
    (BasicTopViewGeographicMapStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTopViewGeographicMapStrings__s_getInstance_0 -> i64
fn BasicTopViewGeographicMapStrings__s_getInstance_0 ()
    returning i64
    (BasicTopViewGeographicMapStrings__clinit)
    return (BasicTopViewGeographicMapStrings__sget_instance)

