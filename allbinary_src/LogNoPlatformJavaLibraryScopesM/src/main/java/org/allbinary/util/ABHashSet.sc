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
# jclass ABHashSet extends HashSet
global ABHashSet__sinit = 0:i64
# jsig ABHashSet__clinit -> i64
fn ABHashSet__clinit ()
    returning i64
    if ((deref ABHashSet__sinit) != 0:i64)
        return 0:i64
    ABHashSet__sinit = 1:i64
    (HashSet__clinit)
    return 0:i64
# jsig ABHashSet__initFields i64 -> i64
fn ABHashSet__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABHashSet__init_0 i64 -> i64
fn ABHashSet__init_0 (this)
    returning i64
    let this = (jI this)
    (HashSet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABHashSet__initFields this)
# jsig ABHashSet__new_0 -> i64
fn ABHashSet__new_0 ()
    returning i64
    (ABHashSet__clinit)
    local this : i64 = (jnew (deref jcid_ABHashSet) (deref jsize_ABHashSet))
    (ABHashSet__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

