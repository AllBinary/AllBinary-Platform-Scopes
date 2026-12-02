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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass MultipassState extends Object
# jfield MultipassState step iteration iteration2
global MultipassState__sinit = 0:i64
# jsig MultipassState__clinit -> i64
fn MultipassState__clinit ()
    returning i64
    if ((deref MultipassState__sinit) != 0:i64)
        return 0:i64
    MultipassState__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MultipassState__initFields i64 -> i64
fn MultipassState__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipassState__init_0 i64 -> i64
fn MultipassState__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MultipassState__initFields this)
# jsig MultipassState__new_0 -> i64
fn MultipassState__new_0 ()
    returning i64
    (MultipassState__clinit)
    local this : i64 = (jnew (deref jcid_MultipassState) (deref jsize_MultipassState))
    (MultipassState__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

