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
# jclass RemoteHighScoresProcessorFactory extends Object
global RemoteHighScoresProcessorFactory__sinit = 0:i64
global RemoteHighScoresProcessorFactory__sv_SINGLETON = 0:i64
# jsig RemoteHighScoresProcessorFactory__sget_SINGLETON -> i64
fn RemoteHighScoresProcessorFactory__sget_SINGLETON ()
    returning i64
    (RemoteHighScoresProcessorFactory__clinit)
    return (deref RemoteHighScoresProcessorFactory__sv_SINGLETON)
# jsig RemoteHighScoresProcessorFactory__sset_SINGLETON i64 -> i64
fn RemoteHighScoresProcessorFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RemoteHighScoresProcessorFactory__clinit)
    RemoteHighScoresProcessorFactory__sv_SINGLETON = v
    return v
# jsig RemoteHighScoresProcessorFactory__clinit -> i64
fn RemoteHighScoresProcessorFactory__clinit ()
    returning i64
    if ((deref RemoteHighScoresProcessorFactory__sinit) != 0:i64)
        return 0:i64
    RemoteHighScoresProcessorFactory__sinit = 1:i64
    (Object__clinit)
    RemoteHighScoresProcessorFactory__sv_SINGLETON = (RemoteHighScoresProcessor__new_0)
    return 0:i64
# jsig RemoteHighScoresProcessorFactory__initFields i64 -> i64
fn RemoteHighScoresProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RemoteHighScoresProcessorFactory__init_0 i64 -> i64
fn RemoteHighScoresProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RemoteHighScoresProcessorFactory__initFields this)
# jsig RemoteHighScoresProcessorFactory__new_0 -> i64
fn RemoteHighScoresProcessorFactory__new_0 ()
    returning i64
    (RemoteHighScoresProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_RemoteHighScoresProcessorFactory) (deref jsize_RemoteHighScoresProcessorFactory))
    (RemoteHighScoresProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteHighScoresProcessorFactory__s_getInstance_0 -> i64
fn RemoteHighScoresProcessorFactory__s_getInstance_0 ()
    returning i64
    (RemoteHighScoresProcessorFactory__clinit)
    return (RemoteHighScoresProcessorFactory__sget_SINGLETON)

