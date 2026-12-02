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
# jpackage org.allbinary.thread
# jclass SynchObject extends Object
global SynchObject__sinit = 0:i64
# jsig SynchObject__clinit -> i64
fn SynchObject__clinit ()
    returning i64
    if ((deref SynchObject__sinit) != 0:i64)
        return 0:i64
    SynchObject__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SynchObject__initFields i64 -> i64
fn SynchObject__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SynchObject__init_0 i64 -> i64
fn SynchObject__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SynchObject__initFields this)
# jsig SynchObject__new_0 -> i64
fn SynchObject__new_0 ()
    returning i64
    (SynchObject__clinit)
    local this : i64 = (jnew (deref jcid_SynchObject) (deref jsize_SynchObject))
    (SynchObject__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

