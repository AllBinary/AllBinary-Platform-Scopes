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
# jpackage org.allbinary.business.init
# jclass InitException extends Exception
global InitException__sinit = 0:i64
# jsig InitException__clinit -> i64
fn InitException__clinit ()
    returning i64
    if ((deref InitException__sinit) != 0:i64)
        return 0:i64
    InitException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig InitException__initFields i64 -> i64
fn InitException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InitException__init_0 i64 -> i64
fn InitException__init_0 (this)
    returning i64
    let this = (jI this)
    (Exception__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitException__initFields this)
    return 0:i64
# jsig InitException__new_0 -> i64
fn InitException__new_0 ()
    returning i64
    (InitException__clinit)
    local this : i64 = (jnew (deref jcid_InitException) (deref jsize_InitException))
    (InitException__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitException__init_1 i64 i64 -> i64
fn InitException__init_1 (this p_msg)
    returning i64
    let this = (jI this)
    let p_msg = (jI p_msg)
    local l_msg : i64 = p_msg
    (Exception__init_1 this (deref l_msg))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitException__initFields this)
    return 0:i64
# jsig InitException__new_1 i64 -> i64
fn InitException__new_1 (p_msg)
    returning i64
    let p_msg = (jI p_msg)
    (InitException__clinit)
    local this : i64 = (jnew (deref jcid_InitException) (deref jsize_InitException))
    (InitException__init_1 (deref this) p_msg)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

