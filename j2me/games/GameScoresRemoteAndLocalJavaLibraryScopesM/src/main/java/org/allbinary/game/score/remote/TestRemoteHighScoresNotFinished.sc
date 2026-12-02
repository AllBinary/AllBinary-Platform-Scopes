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
# jclass TestRemoteHighScoresNotFinished extends Object
global TestRemoteHighScoresNotFinished__sinit = 0:i64
global TestRemoteHighScoresNotFinished__sv_PATH = 0:i64
# jsig TestRemoteHighScoresNotFinished__sget_PATH -> i64
fn TestRemoteHighScoresNotFinished__sget_PATH ()
    returning i64
    (TestRemoteHighScoresNotFinished__clinit)
    return (deref TestRemoteHighScoresNotFinished__sv_PATH)
# jsig TestRemoteHighScoresNotFinished__sset_PATH i64 -> i64
fn TestRemoteHighScoresNotFinished__sset_PATH (v)
    returning i64
    let v = (jI v)
    (TestRemoteHighScoresNotFinished__clinit)
    TestRemoteHighScoresNotFinished__sv_PATH = v
    return v
# jsig TestRemoteHighScoresNotFinished__clinit -> i64
fn TestRemoteHighScoresNotFinished__clinit ()
    returning i64
    if ((deref TestRemoteHighScoresNotFinished__sinit) != 0:i64)
        return 0:i64
    TestRemoteHighScoresNotFinished__sinit = 1:i64
    (Object__clinit)
    TestRemoteHighScoresNotFinished__sv_PATH = (jr_str "G:\\mnt\\bc\\mydev\\work\\allbinary_src\\licensing\\data\\")
    return 0:i64
# jsig TestRemoteHighScoresNotFinished__initFields i64 -> i64
fn TestRemoteHighScoresNotFinished__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestRemoteHighScoresNotFinished__init_0 i64 -> i64
fn TestRemoteHighScoresNotFinished__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestRemoteHighScoresNotFinished__initFields this)
    return 0:i64
# jsig TestRemoteHighScoresNotFinished__new_0 -> i64
fn TestRemoteHighScoresNotFinished__new_0 ()
    returning i64
    (TestRemoteHighScoresNotFinished__clinit)
    local this : i64 = (jnew (deref jcid_TestRemoteHighScoresNotFinished) (deref jsize_TestRemoteHighScoresNotFinished))
    (TestRemoteHighScoresNotFinished__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestRemoteHighScoresNotFinished__s_main_1__pA i64 -> i64
fn TestRemoteHighScoresNotFinished__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (TestRemoteHighScoresNotFinished__clinit)
    local l_args : i64 = p_args
    (TestRemoteHighScoresNotFinished__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

