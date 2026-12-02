#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.input.form
# jclass NullRTSFormInputFactory extends Object
global NullRTSFormInputFactory__sinit = 0:i64
global NullRTSFormInputFactory__sv_SINGLETON = 0:i64
# jsig NullRTSFormInputFactory__sget_SINGLETON -> i64
fn NullRTSFormInputFactory__sget_SINGLETON ()
    returning i64
    (NullRTSFormInputFactory__clinit)
    return (deref NullRTSFormInputFactory__sv_SINGLETON)
# jsig NullRTSFormInputFactory__sset_SINGLETON i64 -> i64
fn NullRTSFormInputFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullRTSFormInputFactory__clinit)
    NullRTSFormInputFactory__sv_SINGLETON = v
    return v
# jsig NullRTSFormInputFactory__clinit -> i64
fn NullRTSFormInputFactory__clinit ()
    returning i64
    if ((deref NullRTSFormInputFactory__sinit) != 0:i64)
        return 0:i64
    NullRTSFormInputFactory__sinit = 1:i64
    (Object__clinit)
    NullRTSFormInputFactory__sv_SINGLETON = (RTSFormInput__new_1 (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0)))
    return 0:i64
# jsig NullRTSFormInputFactory__initFields i64 -> i64
fn NullRTSFormInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRTSFormInputFactory__init_0 i64 -> i64
fn NullRTSFormInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullRTSFormInputFactory__initFields this)
# jsig NullRTSFormInputFactory__new_0 -> i64
fn NullRTSFormInputFactory__new_0 ()
    returning i64
    (NullRTSFormInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullRTSFormInputFactory) (deref jsize_NullRTSFormInputFactory))
    (NullRTSFormInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRTSFormInputFactory__s_getInstance_0 -> i64
fn NullRTSFormInputFactory__s_getInstance_0 ()
    returning i64
    (NullRTSFormInputFactory__clinit)
    return (NullRTSFormInputFactory__sget_SINGLETON)

