#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jclass PlayersSingletonFactory extends Object
global PlayersSingletonFactory__sinit = 0:i64
global PlayersSingletonFactory__sv_total = 0:i64
# jsig PlayersSingletonFactory__sget_total -> i64
fn PlayersSingletonFactory__sget_total ()
    returning i64
    (PlayersSingletonFactory__clinit)
    return (deref PlayersSingletonFactory__sv_total)
# jsig PlayersSingletonFactory__sset_total i64 -> i64
fn PlayersSingletonFactory__sset_total (v)
    returning i64
    let v = (jI v)
    (PlayersSingletonFactory__clinit)
    PlayersSingletonFactory__sv_total = v
    return v
# jsig PlayersSingletonFactory__clinit -> i64
fn PlayersSingletonFactory__clinit ()
    returning i64
    if ((deref PlayersSingletonFactory__sinit) != 0:i64)
        return 0:i64
    PlayersSingletonFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PlayersSingletonFactory__initFields i64 -> i64
fn PlayersSingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlayersSingletonFactory__init_0 i64 -> i64
fn PlayersSingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlayersSingletonFactory__initFields this)
# jsig PlayersSingletonFactory__new_0 -> i64
fn PlayersSingletonFactory__new_0 ()
    returning i64
    (PlayersSingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlayersSingletonFactory) (deref jsize_PlayersSingletonFactory))
    (PlayersSingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

