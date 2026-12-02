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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass RaceTrackGameFeature extends GameFeature
global RaceTrackGameFeature__sinit = 0:i64
global RaceTrackGameFeature__sv_MINI_MAP = 0:i64
# jsig RaceTrackGameFeature__sget_MINI_MAP -> i64
fn RaceTrackGameFeature__sget_MINI_MAP ()
    returning i64
    (RaceTrackGameFeature__clinit)
    return (deref RaceTrackGameFeature__sv_MINI_MAP)
# jsig RaceTrackGameFeature__sset_MINI_MAP i64 -> i64
fn RaceTrackGameFeature__sset_MINI_MAP (v)
    returning i64
    let v = (jI v)
    (RaceTrackGameFeature__clinit)
    RaceTrackGameFeature__sv_MINI_MAP = v
    return v
global RaceTrackGameFeature__sv_AUTO_FINISH_AI = 0:i64
# jsig RaceTrackGameFeature__sget_AUTO_FINISH_AI -> i64
fn RaceTrackGameFeature__sget_AUTO_FINISH_AI ()
    returning i64
    (RaceTrackGameFeature__clinit)
    return (deref RaceTrackGameFeature__sv_AUTO_FINISH_AI)
# jsig RaceTrackGameFeature__sset_AUTO_FINISH_AI i64 -> i64
fn RaceTrackGameFeature__sset_AUTO_FINISH_AI (v)
    returning i64
    let v = (jI v)
    (RaceTrackGameFeature__clinit)
    RaceTrackGameFeature__sv_AUTO_FINISH_AI = v
    return v
# jsig RaceTrackGameFeature__clinit -> i64
fn RaceTrackGameFeature__clinit ()
    returning i64
    if ((deref RaceTrackGameFeature__sinit) != 0:i64)
        return 0:i64
    RaceTrackGameFeature__sinit = 1:i64
    (GameFeature__clinit)
    RaceTrackGameFeature__sv_MINI_MAP = (RaceTrackGameFeature__new_1 (jr_str "Mini Map"))
    RaceTrackGameFeature__sv_AUTO_FINISH_AI = (RaceTrackGameFeature__new_1 (jr_str "Auto Finish AI"))
    return 0:i64
# jsig RaceTrackGameFeature__initFields i64 -> i64
fn RaceTrackGameFeature__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackGameFeature__init_1 i64 i64 -> i64
fn RaceTrackGameFeature__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GameFeature__init_1 this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGameFeature__initFields this)
    return 0:i64
# jsig RaceTrackGameFeature__new_1 i64 -> i64
fn RaceTrackGameFeature__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (RaceTrackGameFeature__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackGameFeature) (deref jsize_RaceTrackGameFeature))
    (RaceTrackGameFeature__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

