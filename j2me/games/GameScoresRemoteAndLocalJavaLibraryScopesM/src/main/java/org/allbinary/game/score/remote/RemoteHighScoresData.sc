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
# jpackage org.allbinary.game.score.remote
# jclass RemoteHighScoresData extends Object
# jfield RemoteHighScoresData HIGH_SCORES CUSTOMER_USER_NAME DISPLAY_NAME SCORE GAME_INFO GAME_CONFIGURATION
global RemoteHighScoresData__sinit = 0:i64
global RemoteHighScoresData__sv_SINGLETON = 0:i64
# jsig RemoteHighScoresData__sget_SINGLETON -> i64
fn RemoteHighScoresData__sget_SINGLETON ()
    returning i64
    (RemoteHighScoresData__clinit)
    return (deref RemoteHighScoresData__sv_SINGLETON)
# jsig RemoteHighScoresData__sset_SINGLETON i64 -> i64
fn RemoteHighScoresData__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RemoteHighScoresData__clinit)
    RemoteHighScoresData__sv_SINGLETON = v
    return v
# jsig RemoteHighScoresData__clinit -> i64
fn RemoteHighScoresData__clinit ()
    returning i64
    if ((deref RemoteHighScoresData__sinit) != 0:i64)
        return 0:i64
    RemoteHighScoresData__sinit = 1:i64
    (Object__clinit)
    RemoteHighScoresData__sv_SINGLETON = (RemoteHighScoresData__new_0)
    return 0:i64
# jsig RemoteHighScoresData__initFields i64 -> i64
fn RemoteHighScoresData__initFields (this)
    returning i64
    let this = (jI this)
    (RemoteHighScoresData__uset_HIGH_SCORES this (jr_str "HIGH_SCORES"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresData__uset_CUSTOMER_USER_NAME this (jr_str "CUSTOMER_USER_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresData__uset_DISPLAY_NAME this (jr_str "DISPLAY_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresData__uset_SCORE this (jr_str "SCORE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresData__uset_GAME_INFO this (jr_str "GAME_INFO"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresData__uset_GAME_CONFIGURATION this (jr_str "GAME_CONFIGURATION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoteHighScoresData__init_0 i64 -> i64
fn RemoteHighScoresData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RemoteHighScoresData__initFields this)
# jsig RemoteHighScoresData__new_0 -> i64
fn RemoteHighScoresData__new_0 ()
    returning i64
    (RemoteHighScoresData__clinit)
    local this : i64 = (jnew (deref jcid_RemoteHighScoresData) (deref jsize_RemoteHighScoresData))
    (RemoteHighScoresData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteHighScoresData__s_getInstance_0 -> i64
fn RemoteHighScoresData__s_getInstance_0 ()
    returning i64
    (RemoteHighScoresData__clinit)
    return (RemoteHighScoresData__sget_SINGLETON)

