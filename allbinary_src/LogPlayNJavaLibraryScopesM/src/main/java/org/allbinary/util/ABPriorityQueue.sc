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
# jclass ABPriorityQueue extends PriorityQueue
global ABPriorityQueue__sinit = 0:i64
# jsig ABPriorityQueue__clinit -> i64
fn ABPriorityQueue__clinit ()
    returning i64
    if ((deref ABPriorityQueue__sinit) != 0:i64)
        return 0:i64
    ABPriorityQueue__sinit = 1:i64
    (PriorityQueue__clinit)
    return 0:i64
# jsig ABPriorityQueue__initFields i64 -> i64
fn ABPriorityQueue__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABPriorityQueue__init_0 i64 -> i64
fn ABPriorityQueue__init_0 (this)
    returning i64
    let this = (jI this)
    (PriorityQueue__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABPriorityQueue__initFields this)
# jsig ABPriorityQueue__new_0 -> i64
fn ABPriorityQueue__new_0 ()
    returning i64
    (ABPriorityQueue__clinit)
    local this : i64 = (jnew (deref jcid_ABPriorityQueue) (deref jsize_ABPriorityQueue))
    (ABPriorityQueue__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

