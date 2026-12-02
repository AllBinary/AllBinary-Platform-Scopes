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
# jclass FinalPositionRaceTrackFactory extends Object
global FinalPositionRaceTrackFactory__sinit = 0:i64
global FinalPositionRaceTrackFactory__sv_FIRST_POSITION = 0:i64
# jsig FinalPositionRaceTrackFactory__sget_FIRST_POSITION -> i64
fn FinalPositionRaceTrackFactory__sget_FIRST_POSITION ()
    returning i64
    (FinalPositionRaceTrackFactory__clinit)
    return (deref FinalPositionRaceTrackFactory__sv_FIRST_POSITION)
# jsig FinalPositionRaceTrackFactory__sset_FIRST_POSITION i64 -> i64
fn FinalPositionRaceTrackFactory__sset_FIRST_POSITION (v)
    returning i64
    let v = (jI v)
    (FinalPositionRaceTrackFactory__clinit)
    FinalPositionRaceTrackFactory__sv_FIRST_POSITION = v
    return v
global FinalPositionRaceTrackFactory__sv_index = 0:i64
# jsig FinalPositionRaceTrackFactory__sget_index -> i64
fn FinalPositionRaceTrackFactory__sget_index ()
    returning i64
    (FinalPositionRaceTrackFactory__clinit)
    return (deref FinalPositionRaceTrackFactory__sv_index)
# jsig FinalPositionRaceTrackFactory__sset_index i64 -> i64
fn FinalPositionRaceTrackFactory__sset_index (v)
    returning i64
    let v = (jI v)
    (FinalPositionRaceTrackFactory__clinit)
    FinalPositionRaceTrackFactory__sv_index = v
    return v
# jsig FinalPositionRaceTrackFactory__clinit -> i64
fn FinalPositionRaceTrackFactory__clinit ()
    returning i64
    if ((deref FinalPositionRaceTrackFactory__sinit) != 0:i64)
        return 0:i64
    FinalPositionRaceTrackFactory__sinit = 1:i64
    (Object__clinit)
    FinalPositionRaceTrackFactory__sv_FIRST_POSITION = 1:i64
    FinalPositionRaceTrackFactory__sv_index = (FinalPositionRaceTrackFactory__sget_FIRST_POSITION)
    return 0:i64
# jsig FinalPositionRaceTrackFactory__initFields i64 -> i64
fn FinalPositionRaceTrackFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FinalPositionRaceTrackFactory__init_0 i64 -> i64
fn FinalPositionRaceTrackFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FinalPositionRaceTrackFactory__initFields this)
    return 0:i64
# jsig FinalPositionRaceTrackFactory__new_0 -> i64
fn FinalPositionRaceTrackFactory__new_0 ()
    returning i64
    (FinalPositionRaceTrackFactory__clinit)
    local this : i64 = (jnew (deref jcid_FinalPositionRaceTrackFactory) (deref jsize_FinalPositionRaceTrackFactory))
    (FinalPositionRaceTrackFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FinalPositionRaceTrackFactory__s_getInstance_0 -> i64
fn FinalPositionRaceTrackFactory__s_getInstance_0 ()
    returning i64
    (FinalPositionRaceTrackFactory__clinit)
    return (ji ((FinalPositionRaceTrackFactory__sset_index (ji ((FinalPositionRaceTrackFactory__sget_index) + 1:i64))) - 1:i64))
# jsig FinalPositionRaceTrackFactory__s_reset_0 -> i64
fn FinalPositionRaceTrackFactory__s_reset_0 ()
    returning i64
    (FinalPositionRaceTrackFactory__clinit)
    (FinalPositionRaceTrackFactory__sset_index (FinalPositionRaceTrackFactory__sget_FIRST_POSITION))
    return 0:i64

