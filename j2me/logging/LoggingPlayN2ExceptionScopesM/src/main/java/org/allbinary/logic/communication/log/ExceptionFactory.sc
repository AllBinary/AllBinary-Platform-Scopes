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
# jpackage org.allbinary.logic.communication.log
# jclass ExceptionFactory extends Object
global ExceptionFactory__sinit = 0:i64
# jsig ExceptionFactory__clinit -> i64
fn ExceptionFactory__clinit ()
    returning i64
    if ((deref ExceptionFactory__sinit) != 0:i64)
        return 0:i64
    ExceptionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ExceptionFactory__initFields i64 -> i64
fn ExceptionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ExceptionFactory__init_0 i64 -> i64
fn ExceptionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ExceptionFactory__initFields this)
# jsig ExceptionFactory__new_0 -> i64
fn ExceptionFactory__new_0 ()
    returning i64
    (ExceptionFactory__clinit)
    local this : i64 = (jnew (deref jcid_ExceptionFactory) (deref jsize_ExceptionFactory))
    (ExceptionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ExceptionFactory__s_createThrowable_1__pS i64 -> i64
fn ExceptionFactory__s_createThrowable_1__pS (p_message)
    returning i64
    let p_message = (jI p_message)
    (ExceptionFactory__clinit)
    local l_message : i64 = p_message
    return (Throwable__new_1 (deref l_message))

