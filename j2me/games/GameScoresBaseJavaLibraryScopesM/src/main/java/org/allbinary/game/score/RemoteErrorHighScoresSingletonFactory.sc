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
# jpackage org.allbinary.game.score
# jclass RemoteErrorHighScoresSingletonFactory extends Object
global RemoteErrorHighScoresSingletonFactory__sinit = 0:i64
global RemoteErrorHighScoresSingletonFactory__sv_SINGLETON = 0:i64
# jsig RemoteErrorHighScoresSingletonFactory__sget_SINGLETON -> i64
fn RemoteErrorHighScoresSingletonFactory__sget_SINGLETON ()
    returning i64
    (RemoteErrorHighScoresSingletonFactory__clinit)
    return (deref RemoteErrorHighScoresSingletonFactory__sv_SINGLETON)
# jsig RemoteErrorHighScoresSingletonFactory__sset_SINGLETON i64 -> i64
fn RemoteErrorHighScoresSingletonFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RemoteErrorHighScoresSingletonFactory__clinit)
    RemoteErrorHighScoresSingletonFactory__sv_SINGLETON = v
    return v
# jsig RemoteErrorHighScoresSingletonFactory__clinit -> i64
fn RemoteErrorHighScoresSingletonFactory__clinit ()
    returning i64
    if ((deref RemoteErrorHighScoresSingletonFactory__sinit) != 0:i64)
        return 0:i64
    RemoteErrorHighScoresSingletonFactory__sinit = 1:i64
    (Object__clinit)
    RemoteErrorHighScoresSingletonFactory__sv_SINGLETON = (HighScores__new_3 (jgetf_LOADING (CommonStrings__s_getInstance_0)) (jr_str "Remote High Scores Did Not Load") (jgetf_PERIODS (CommonStrings__s_getInstance_0)))
    return 0:i64
# jsig RemoteErrorHighScoresSingletonFactory__initFields i64 -> i64
fn RemoteErrorHighScoresSingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RemoteErrorHighScoresSingletonFactory__init_0 i64 -> i64
fn RemoteErrorHighScoresSingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RemoteErrorHighScoresSingletonFactory__initFields this)
# jsig RemoteErrorHighScoresSingletonFactory__new_0 -> i64
fn RemoteErrorHighScoresSingletonFactory__new_0 ()
    returning i64
    (RemoteErrorHighScoresSingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_RemoteErrorHighScoresSingletonFactory) (deref jsize_RemoteErrorHighScoresSingletonFactory))
    (RemoteErrorHighScoresSingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteErrorHighScoresSingletonFactory__s_getInstance_0 -> i64
fn RemoteErrorHighScoresSingletonFactory__s_getInstance_0 ()
    returning i64
    (RemoteErrorHighScoresSingletonFactory__clinit)
    return (RemoteErrorHighScoresSingletonFactory__sget_SINGLETON)

