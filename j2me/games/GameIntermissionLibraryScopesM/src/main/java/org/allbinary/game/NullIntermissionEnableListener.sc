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
# jpackage org.allbinary.game
# jclass NullIntermissionEnableListener extends Object implements IntermissionEnableListenerInterface
global NullIntermissionEnableListener__sinit = 0:i64
global NullIntermissionEnableListener__sv_SINGLETON = 0:i64
# jsig NullIntermissionEnableListener__sget_SINGLETON -> i64
fn NullIntermissionEnableListener__sget_SINGLETON ()
    returning i64
    (NullIntermissionEnableListener__clinit)
    return (deref NullIntermissionEnableListener__sv_SINGLETON)
# jsig NullIntermissionEnableListener__sset_SINGLETON i64 -> i64
fn NullIntermissionEnableListener__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullIntermissionEnableListener__clinit)
    NullIntermissionEnableListener__sv_SINGLETON = v
    return v
# jsig NullIntermissionEnableListener__clinit -> i64
fn NullIntermissionEnableListener__clinit ()
    returning i64
    if ((deref NullIntermissionEnableListener__sinit) != 0:i64)
        return 0:i64
    NullIntermissionEnableListener__sinit = 1:i64
    (Object__clinit)
    NullIntermissionEnableListener__sv_SINGLETON = (NullIntermissionEnableListener__new_0)
    return 0:i64
# jsig NullIntermissionEnableListener__initFields i64 -> i64
fn NullIntermissionEnableListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullIntermissionEnableListener__s_getInstance_0 -> i64
fn NullIntermissionEnableListener__s_getInstance_0 ()
    returning i64
    (NullIntermissionEnableListener__clinit)
    return (NullIntermissionEnableListener__sget_SINGLETON)
# jsig NullIntermissionEnableListener__init_0 i64 -> i64
fn NullIntermissionEnableListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullIntermissionEnableListener__initFields this)
    return 0:i64
# jsig NullIntermissionEnableListener__new_0 -> i64
fn NullIntermissionEnableListener__new_0 ()
    returning i64
    (NullIntermissionEnableListener__clinit)
    local this : i64 = (jnew (deref jcid_NullIntermissionEnableListener) (deref jsize_NullIntermissionEnableListener))
    (NullIntermissionEnableListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullIntermissionEnableListener__m_notifyIntermission_1__pZ i64 i64 -> i64
fn NullIntermissionEnableListener__m_notifyIntermission_1__pZ (this p_enable)
    returning i64
    let this = (jI this)
    let p_enable = (jI p_enable)
    local l_enable : i64 = p_enable
    return 0:i64

