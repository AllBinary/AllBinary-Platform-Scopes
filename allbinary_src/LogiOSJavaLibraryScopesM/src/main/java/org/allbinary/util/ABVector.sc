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
# jclass ABVector extends Vector
global ABVector__sinit = 0:i64
# jsig ABVector__clinit -> i64
fn ABVector__clinit ()
    returning i64
    if ((deref ABVector__sinit) != 0:i64)
        return 0:i64
    ABVector__sinit = 1:i64
    (Vector__clinit)
    return 0:i64
# jsig ABVector__initFields i64 -> i64
fn ABVector__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABVector__init_0 i64 -> i64
fn ABVector__init_0 (this)
    returning i64
    let this = (jI this)
    (Vector__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABVector__initFields this)
# jsig ABVector__new_0 -> i64
fn ABVector__new_0 ()
    returning i64
    (ABVector__clinit)
    local this : i64 = (jnew (deref jcid_ABVector) (deref jsize_ABVector))
    (ABVector__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

