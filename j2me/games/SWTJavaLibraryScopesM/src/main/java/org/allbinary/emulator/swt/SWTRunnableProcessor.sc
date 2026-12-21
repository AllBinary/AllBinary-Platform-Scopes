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
# jclass SWTRunnableProcessor extends SWTProcessor
global SWTRunnableProcessor__sinit = 0:i64
global SWTRunnableProcessor__sv_instanceR = 0:i64
# jsig SWTRunnableProcessor__sget_instanceR -> i64
fn SWTRunnableProcessor__sget_instanceR ()
    returning i64
    (SWTRunnableProcessor__clinit)
    return (deref SWTRunnableProcessor__sv_instanceR)
# jsig SWTRunnableProcessor__sset_instanceR i64 -> i64
fn SWTRunnableProcessor__sset_instanceR (v)
    returning i64
    let v = (jI v)
    (SWTRunnableProcessor__clinit)
    SWTRunnableProcessor__sv_instanceR = v
    return v
# jsig SWTRunnableProcessor__clinit -> i64
fn SWTRunnableProcessor__clinit ()
    returning i64
    if ((deref SWTRunnableProcessor__sinit) != 0:i64)
        return 0:i64
    SWTRunnableProcessor__sinit = 1:i64
    (SWTProcessor__clinit)
    SWTRunnableProcessor__sv_instanceR = (SWTRunnableProcessor__new_0)
    return 0:i64
# jsig SWTRunnableProcessor__initFields i64 -> i64
fn SWTRunnableProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTRunnableProcessor__s_getInstance_0 -> i64
fn SWTRunnableProcessor__s_getInstance_0 ()
    returning i64
    (SWTRunnableProcessor__clinit)
    return (SWTRunnableProcessor__sget_instanceR)
# jsig SWTRunnableProcessor__init_0 i64 -> i64
fn SWTRunnableProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (SWTProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SWTRunnableProcessor__initFields this)
    return 0:i64
# jsig SWTRunnableProcessor__new_0 -> i64
fn SWTRunnableProcessor__new_0 ()
    returning i64
    (SWTRunnableProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SWTRunnableProcessor) (deref jsize_SWTRunnableProcessor))
    (SWTRunnableProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SWTRunnableProcessor__m_process_1__pO__xEclipseDisplay i64 i64 -> i64
fn SWTRunnableProcessor__m_process_1__pO__xEclipseDisplay (this p_display)
    returning i64
    let this = (jI this)
    let p_display = (jI p_display)
    local l_display : i64 = p_display
    (jm_run_0 (SWTRunnableProcessor__uget_runnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

