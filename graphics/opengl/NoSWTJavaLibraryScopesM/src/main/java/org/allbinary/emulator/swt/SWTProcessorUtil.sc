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
# jclass SWTProcessorUtil extends Object
# jfield SWTProcessorUtil swtProcessor
global SWTProcessorUtil__sinit = 0:i64
global SWTProcessorUtil__sv_instance = 0:i64
# jsig SWTProcessorUtil__sget_instance -> i64
fn SWTProcessorUtil__sget_instance ()
    returning i64
    (SWTProcessorUtil__clinit)
    return (deref SWTProcessorUtil__sv_instance)
# jsig SWTProcessorUtil__sset_instance i64 -> i64
fn SWTProcessorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (SWTProcessorUtil__clinit)
    SWTProcessorUtil__sv_instance = v
    return v
# jsig SWTProcessorUtil__clinit -> i64
fn SWTProcessorUtil__clinit ()
    returning i64
    if ((deref SWTProcessorUtil__sinit) != 0:i64)
        return 0:i64
    SWTProcessorUtil__sinit = 1:i64
    (Object__clinit)
    SWTProcessorUtil__sv_instance = (SWTProcessorUtil__new_0)
    return 0:i64
# jsig SWTProcessorUtil__initFields i64 -> i64
fn SWTProcessorUtil__initFields (this)
    returning i64
    let this = (jI this)
    (SWTProcessorUtil__uset_swtProcessor this (SWTProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTProcessorUtil__init_0 i64 -> i64
fn SWTProcessorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SWTProcessorUtil__initFields this)
# jsig SWTProcessorUtil__new_0 -> i64
fn SWTProcessorUtil__new_0 ()
    returning i64
    (SWTProcessorUtil__clinit)
    local this : i64 = (jnew (deref jcid_SWTProcessorUtil) (deref jsize_SWTProcessorUtil))
    (SWTProcessorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SWTProcessorUtil__s_getInstance_0 -> i64
fn SWTProcessorUtil__s_getInstance_0 ()
    returning i64
    (SWTProcessorUtil__clinit)
    return (SWTProcessorUtil__sget_instance)

