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
# jpackage org.allbinary.emulator
# jclass InitEmulatorFactory extends Object
# jfield InitEmulatorFactory initEmulator
global InitEmulatorFactory__sinit = 0:i64
global InitEmulatorFactory__sv_instance = 0:i64
# jsig InitEmulatorFactory__sget_instance -> i64
fn InitEmulatorFactory__sget_instance ()
    returning i64
    (InitEmulatorFactory__clinit)
    return (deref InitEmulatorFactory__sv_instance)
# jsig InitEmulatorFactory__sset_instance i64 -> i64
fn InitEmulatorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InitEmulatorFactory__clinit)
    InitEmulatorFactory__sv_instance = v
    return v
# jsig InitEmulatorFactory__clinit -> i64
fn InitEmulatorFactory__clinit ()
    returning i64
    if ((deref InitEmulatorFactory__sinit) != 0:i64)
        return 0:i64
    InitEmulatorFactory__sinit = 1:i64
    (Object__clinit)
    InitEmulatorFactory__sv_instance = (InitEmulatorFactory__new_0)
    return 0:i64
# jsig InitEmulatorFactory__initFields i64 -> i64
fn InitEmulatorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InitEmulatorFactory__uset_initEmulator this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitEmulatorFactory__init_0 i64 -> i64
fn InitEmulatorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InitEmulatorFactory__initFields this)
# jsig InitEmulatorFactory__new_0 -> i64
fn InitEmulatorFactory__new_0 ()
    returning i64
    (InitEmulatorFactory__clinit)
    local this : i64 = (jnew (deref jcid_InitEmulatorFactory) (deref jsize_InitEmulatorFactory))
    (InitEmulatorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitEmulatorFactory__s_getInstance_0 -> i64
fn InitEmulatorFactory__s_getInstance_0 ()
    returning i64
    (InitEmulatorFactory__clinit)
    return (InitEmulatorFactory__sget_instance)
# jsig InitEmulatorFactory__m_setInitEmulator_1__pZ i64 i64 -> i64
fn InitEmulatorFactory__m_setInitEmulator_1__pZ (this p_initEmulator)
    returning i64
    let this = (jI this)
    let p_initEmulator = (jI p_initEmulator)
    local l_initEmulator : i64 = p_initEmulator
    (InitEmulatorFactory__uset_initEmulator this (deref l_initEmulator))
    return 0:i64
# jsig InitEmulatorFactory__m_isInitEmulator_0 i64 -> i64
fn InitEmulatorFactory__m_isInitEmulator_0 (this)
    returning i64
    let this = (jI this)
    return (InitEmulatorFactory__uget_initEmulator this)

