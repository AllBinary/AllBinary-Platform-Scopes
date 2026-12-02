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
# jpackage org.allbinary.game.score
# jclass LastFetchHighScoresFactory extends Object
# jfield LastFetchHighScoresFactory highScoresArray
global LastFetchHighScoresFactory__sinit = 0:i64
global LastFetchHighScoresFactory__sv_instance = 0:i64
# jsig LastFetchHighScoresFactory__sget_instance -> i64
fn LastFetchHighScoresFactory__sget_instance ()
    returning i64
    (LastFetchHighScoresFactory__clinit)
    return (deref LastFetchHighScoresFactory__sv_instance)
# jsig LastFetchHighScoresFactory__sset_instance i64 -> i64
fn LastFetchHighScoresFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LastFetchHighScoresFactory__clinit)
    LastFetchHighScoresFactory__sv_instance = v
    return v
# jsig LastFetchHighScoresFactory__clinit -> i64
fn LastFetchHighScoresFactory__clinit ()
    returning i64
    if ((deref LastFetchHighScoresFactory__sinit) != 0:i64)
        return 0:i64
    LastFetchHighScoresFactory__sinit = 1:i64
    (Object__clinit)
    LastFetchHighScoresFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig LastFetchHighScoresFactory__initFields i64 -> i64
fn LastFetchHighScoresFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LastFetchHighScoresFactory__uset_highScoresArray this (jgetf_NO_HIGH_SCORES (NoHighScoresFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LastFetchHighScoresFactory__init_0 i64 -> i64
fn LastFetchHighScoresFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LastFetchHighScoresFactory__initFields this)
# jsig LastFetchHighScoresFactory__new_0 -> i64
fn LastFetchHighScoresFactory__new_0 ()
    returning i64
    (LastFetchHighScoresFactory__clinit)
    local this : i64 = (jnew (deref jcid_LastFetchHighScoresFactory) (deref jsize_LastFetchHighScoresFactory))
    (LastFetchHighScoresFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LastFetchHighScoresFactory__s_getInstance_0 -> i64
fn LastFetchHighScoresFactory__s_getInstance_0 ()
    returning i64
    (LastFetchHighScoresFactory__clinit)
    if (jt (jb ((LastFetchHighScoresFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (LastFetchHighScoresFactory__sset_instance (LastFetchHighScoresFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (LastFetchHighScoresFactory__sget_instance)

