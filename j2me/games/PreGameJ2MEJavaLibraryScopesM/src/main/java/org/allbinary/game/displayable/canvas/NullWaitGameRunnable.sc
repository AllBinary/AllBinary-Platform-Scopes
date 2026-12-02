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
# jpackage org.allbinary.game.displayable.canvas
# jclass NullWaitGameRunnable extends GameRunnable
global NullWaitGameRunnable__sinit = 0:i64
global NullWaitGameRunnable__sv_instance = 0:i64
# jsig NullWaitGameRunnable__sget_instance -> i64
fn NullWaitGameRunnable__sget_instance ()
    returning i64
    (NullWaitGameRunnable__clinit)
    return (deref NullWaitGameRunnable__sv_instance)
# jsig NullWaitGameRunnable__sset_instance i64 -> i64
fn NullWaitGameRunnable__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullWaitGameRunnable__clinit)
    NullWaitGameRunnable__sv_instance = v
    return v
# jsig NullWaitGameRunnable__clinit -> i64
fn NullWaitGameRunnable__clinit ()
    returning i64
    if ((deref NullWaitGameRunnable__sinit) != 0:i64)
        return 0:i64
    NullWaitGameRunnable__sinit = 1:i64
    (GameRunnable__clinit)
    NullWaitGameRunnable__sv_instance = (NullWaitGameRunnable__new_0)
    return 0:i64
# jsig NullWaitGameRunnable__initFields i64 -> i64
fn NullWaitGameRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullWaitGameRunnable__init_0 i64 -> i64
fn NullWaitGameRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (GameRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullWaitGameRunnable__initFields this)
# jsig NullWaitGameRunnable__new_0 -> i64
fn NullWaitGameRunnable__new_0 ()
    returning i64
    (NullWaitGameRunnable__clinit)
    local this : i64 = (jnew (deref jcid_NullWaitGameRunnable) (deref jsize_NullWaitGameRunnable))
    (NullWaitGameRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullWaitGameRunnable__s_getInstance_0 -> i64
fn NullWaitGameRunnable__s_getInstance_0 ()
    returning i64
    (NullWaitGameRunnable__clinit)
    return (NullWaitGameRunnable__sget_instance)

