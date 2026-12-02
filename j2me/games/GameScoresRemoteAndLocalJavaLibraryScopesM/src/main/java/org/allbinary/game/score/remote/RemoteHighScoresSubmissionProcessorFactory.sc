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
# jclass RemoteHighScoresSubmissionProcessorFactory extends Object
global RemoteHighScoresSubmissionProcessorFactory__sinit = 0:i64
global RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON = 0:i64
# jsig RemoteHighScoresSubmissionProcessorFactory__sget_SINGLETON -> i64
fn RemoteHighScoresSubmissionProcessorFactory__sget_SINGLETON ()
    returning i64
    (RemoteHighScoresSubmissionProcessorFactory__clinit)
    return (deref RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON)
# jsig RemoteHighScoresSubmissionProcessorFactory__sset_SINGLETON i64 -> i64
fn RemoteHighScoresSubmissionProcessorFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RemoteHighScoresSubmissionProcessorFactory__clinit)
    RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON = v
    return v
# jsig RemoteHighScoresSubmissionProcessorFactory__clinit -> i64
fn RemoteHighScoresSubmissionProcessorFactory__clinit ()
    returning i64
    if ((deref RemoteHighScoresSubmissionProcessorFactory__sinit) != 0:i64)
        return 0:i64
    RemoteHighScoresSubmissionProcessorFactory__sinit = 1:i64
    (Object__clinit)
    RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON = (RemoteHighScoresSubmissionProcessor__new_0)
    return 0:i64
# jsig RemoteHighScoresSubmissionProcessorFactory__initFields i64 -> i64
fn RemoteHighScoresSubmissionProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RemoteHighScoresSubmissionProcessorFactory__init_0 i64 -> i64
fn RemoteHighScoresSubmissionProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RemoteHighScoresSubmissionProcessorFactory__initFields this)
# jsig RemoteHighScoresSubmissionProcessorFactory__new_0 -> i64
fn RemoteHighScoresSubmissionProcessorFactory__new_0 ()
    returning i64
    (RemoteHighScoresSubmissionProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_RemoteHighScoresSubmissionProcessorFactory) (deref jsize_RemoteHighScoresSubmissionProcessorFactory))
    (RemoteHighScoresSubmissionProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteHighScoresSubmissionProcessorFactory__s_getInstance_0 -> i64
fn RemoteHighScoresSubmissionProcessorFactory__s_getInstance_0 ()
    returning i64
    (RemoteHighScoresSubmissionProcessorFactory__clinit)
    return (RemoteHighScoresSubmissionProcessorFactory__sget_SINGLETON)

