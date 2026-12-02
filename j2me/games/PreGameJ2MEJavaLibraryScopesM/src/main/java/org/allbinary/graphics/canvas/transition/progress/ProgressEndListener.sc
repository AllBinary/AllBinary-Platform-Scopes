#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass ProgressEndListener extends Object
global ProgressEndListener__sinit = 0:i64
global ProgressEndListener__sv_instance = 0:i64
# jsig ProgressEndListener__sget_instance -> i64
fn ProgressEndListener__sget_instance ()
    returning i64
    (ProgressEndListener__clinit)
    return (deref ProgressEndListener__sv_instance)
# jsig ProgressEndListener__sset_instance i64 -> i64
fn ProgressEndListener__sset_instance (v)
    returning i64
    let v = (jI v)
    (ProgressEndListener__clinit)
    ProgressEndListener__sv_instance = v
    return v
# jsig ProgressEndListener__clinit -> i64
fn ProgressEndListener__clinit ()
    returning i64
    if ((deref ProgressEndListener__sinit) != 0:i64)
        return 0:i64
    ProgressEndListener__sinit = 1:i64
    (Object__clinit)
    ProgressEndListener__sv_instance = (ProgressEndListener__new_0)
    return 0:i64
# jsig ProgressEndListener__initFields i64 -> i64
fn ProgressEndListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressEndListener__init_0 i64 -> i64
fn ProgressEndListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ProgressEndListener__initFields this)
# jsig ProgressEndListener__new_0 -> i64
fn ProgressEndListener__new_0 ()
    returning i64
    (ProgressEndListener__clinit)
    local this : i64 = (jnew (deref jcid_ProgressEndListener) (deref jsize_ProgressEndListener))
    (ProgressEndListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressEndListener__m_onEndEvent_0 i64 -> i64
fn ProgressEndListener__m_onEndEvent_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

