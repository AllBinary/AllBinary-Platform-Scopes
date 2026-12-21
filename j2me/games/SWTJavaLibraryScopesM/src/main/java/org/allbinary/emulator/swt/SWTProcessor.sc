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
# jpackage org.allbinary.emulator.swt
# jclass SWTProcessor extends Object
# jfield SWTProcessor runnable
global SWTProcessor__sinit = 0:i64
global SWTProcessor__sv_instance = 0:i64
# jsig SWTProcessor__sget_instance -> i64
fn SWTProcessor__sget_instance ()
    returning i64
    (SWTProcessor__clinit)
    return (deref SWTProcessor__sv_instance)
# jsig SWTProcessor__sset_instance i64 -> i64
fn SWTProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (SWTProcessor__clinit)
    SWTProcessor__sv_instance = v
    return v
# jsig SWTProcessor__clinit -> i64
fn SWTProcessor__clinit ()
    returning i64
    if ((deref SWTProcessor__sinit) != 0:i64)
        return 0:i64
    SWTProcessor__sinit = 1:i64
    (Object__clinit)
    SWTProcessor__sv_instance = (SWTProcessor__new_0)
    return 0:i64
# jsig SWTProcessor__initFields i64 -> i64
fn SWTProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (SWTProcessor__uset_runnable this (NullRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTProcessor__s_getInstance_0 -> i64
fn SWTProcessor__s_getInstance_0 ()
    returning i64
    (SWTProcessor__clinit)
    return (SWTProcessor__sget_instance)
# jsig SWTProcessor__init_0 i64 -> i64
fn SWTProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SWTProcessor__initFields this)
    return 0:i64
# jsig SWTProcessor__new_0 -> i64
fn SWTProcessor__new_0 ()
    returning i64
    (SWTProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SWTProcessor) (deref jsize_SWTProcessor))
    (SWTProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SWTProcessor__m_process_1__pO__xEclipseDisplay i64 i64 -> i64
fn SWTProcessor__m_process_1__pO__xEclipseDisplay (this p_display)
    returning i64
    let this = (jI this)
    let p_display = (jI p_display)
    local l_display : i64 = p_display
    (jm_sleep_0 (deref l_display))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

