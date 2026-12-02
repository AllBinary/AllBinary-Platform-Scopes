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
# jpackage org.allbinary.game.layer.unit
# jclass UnitGameInputProcessor extends GameInputProcessor
# jfield UnitGameInputProcessor unitLayer
global UnitGameInputProcessor__sinit = 0:i64
# jsig UnitGameInputProcessor__clinit -> i64
fn UnitGameInputProcessor__clinit ()
    returning i64
    if ((deref UnitGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    UnitGameInputProcessor__sinit = 1:i64
    (GameInputProcessor__clinit)
    return 0:i64
# jsig UnitGameInputProcessor__initFields i64 -> i64
fn UnitGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UnitGameInputProcessor__init_1 i64 i64 -> i64
fn UnitGameInputProcessor__init_1 (this p_unitLayer)
    returning i64
    let this = (jI this)
    let p_unitLayer = (jI p_unitLayer)
    local l_unitLayer : i64 = p_unitLayer
    (GameInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitGameInputProcessor__initFields this)
    (UnitGameInputProcessor__uset_unitLayer this (deref l_unitLayer))
    return 0:i64
# jsig UnitGameInputProcessor__new_1 i64 -> i64
fn UnitGameInputProcessor__new_1 (p_unitLayer)
    returning i64
    let p_unitLayer = (jI p_unitLayer)
    (UnitGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_UnitGameInputProcessor) (deref jsize_UnitGameInputProcessor))
    (UnitGameInputProcessor__init_1 (deref this) p_unitLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

