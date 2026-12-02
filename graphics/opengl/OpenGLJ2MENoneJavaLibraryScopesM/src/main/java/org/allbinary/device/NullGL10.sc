#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.device
# jclass NullGL10 extends Object implements GL10
global NullGL10__sinit = 0:i64
global NullGL10__sv_NULL_GL10 = 0:i64
# jsig NullGL10__sget_NULL_GL10 -> i64
fn NullGL10__sget_NULL_GL10 ()
    returning i64
    (NullGL10__clinit)
    return (deref NullGL10__sv_NULL_GL10)
# jsig NullGL10__sset_NULL_GL10 i64 -> i64
fn NullGL10__sset_NULL_GL10 (v)
    returning i64
    let v = (jI v)
    (NullGL10__clinit)
    NullGL10__sv_NULL_GL10 = v
    return v
# jsig NullGL10__clinit -> i64
fn NullGL10__clinit ()
    returning i64
    if ((deref NullGL10__sinit) != 0:i64)
        return 0:i64
    NullGL10__sinit = 1:i64
    (Object__clinit)
    NullGL10__sv_NULL_GL10 = (NullGL10__new_0)
    return 0:i64
# jsig NullGL10__initFields i64 -> i64
fn NullGL10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullGL10__init_0 i64 -> i64
fn NullGL10__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullGL10__initFields this)
# jsig NullGL10__new_0 -> i64
fn NullGL10__new_0 ()
    returning i64
    (NullGL10__clinit)
    local this : i64 = (jnew (deref jcid_NullGL10) (deref jsize_NullGL10))
    (NullGL10__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

