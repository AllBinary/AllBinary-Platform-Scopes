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
# jpackage org.allbinary.util
# jclass ABHashMap extends HashMap
global ABHashMap__sinit = 0:i64
# jsig ABHashMap__clinit -> i64
fn ABHashMap__clinit ()
    returning i64
    if ((deref ABHashMap__sinit) != 0:i64)
        return 0:i64
    ABHashMap__sinit = 1:i64
    (HashMap__clinit)
    return 0:i64
# jsig ABHashMap__initFields i64 -> i64
fn ABHashMap__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABHashMap__init_0 i64 -> i64
fn ABHashMap__init_0 (this)
    returning i64
    let this = (jI this)
    (HashMap__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABHashMap__initFields this)
# jsig ABHashMap__new_0 -> i64
fn ABHashMap__new_0 ()
    returning i64
    (ABHashMap__clinit)
    local this : i64 = (jnew (deref jcid_ABHashMap) (deref jsize_ABHashMap))
    (ABHashMap__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

