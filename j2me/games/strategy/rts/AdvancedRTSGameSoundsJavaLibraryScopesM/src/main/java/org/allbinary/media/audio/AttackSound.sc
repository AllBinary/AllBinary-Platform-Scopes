#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio
# jclass AttackSound extends CompositeSound
global AttackSound__sinit = 0:i64
global AttackSound__sv_soundInterface = 0:i64
# jsig AttackSound__sget_soundInterface -> i64
fn AttackSound__sget_soundInterface ()
    returning i64
    (AttackSound__clinit)
    return (deref AttackSound__sv_soundInterface)
# jsig AttackSound__sset_soundInterface i64 -> i64
fn AttackSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (AttackSound__clinit)
    AttackSound__sv_soundInterface = v
    return v
# jsig AttackSound__clinit -> i64
fn AttackSound__clinit ()
    returning i64
    if ((deref AttackSound__sinit) != 0:i64)
        return 0:i64
    AttackSound__sinit = 1:i64
    (CompositeSound__clinit)
    AttackSound__sv_soundInterface = (AttackSound__new_0)
    return 0:i64
# jsig AttackSound__initFields i64 -> i64
fn AttackSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AttackSound__init_0 i64 -> i64
fn AttackSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/attack.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AttackSound__initFields this)
    return 0:i64
# jsig AttackSound__new_0 -> i64
fn AttackSound__new_0 ()
    returning i64
    (AttackSound__clinit)
    local this : i64 = (jnew (deref jcid_AttackSound) (deref jsize_AttackSound))
    (AttackSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AttackSound__s_getInstance_0 -> i64
fn AttackSound__s_getInstance_0 ()
    returning i64
    (AttackSound__clinit)
    return (AttackSound__sget_soundInterface)

