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
# jpackage org.allbinary.game.resource
# jclass ResourceInitialization extends Init
global ResourceInitialization__sinit = 0:i64
# jsig ResourceInitialization__clinit -> i64
fn ResourceInitialization__clinit ()
    returning i64
    if ((deref ResourceInitialization__sinit) != 0:i64)
        return 0:i64
    ResourceInitialization__sinit = 1:i64
    (Init__clinit)
    return 0:i64
# jsig ResourceInitialization__initFields i64 -> i64
fn ResourceInitialization__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResourceInitialization__init_0 i64 -> i64
fn ResourceInitialization__init_0 (this)
    returning i64
    let this = (jI this)
    (Init__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ResourceInitialization__initFields this)
# jsig ResourceInitialization__new_0 -> i64
fn ResourceInitialization__new_0 ()
    returning i64
    (ResourceInitialization__clinit)
    local this : i64 = (jnew (deref jcid_ResourceInitialization) (deref jsize_ResourceInitialization))
    (ResourceInitialization__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

