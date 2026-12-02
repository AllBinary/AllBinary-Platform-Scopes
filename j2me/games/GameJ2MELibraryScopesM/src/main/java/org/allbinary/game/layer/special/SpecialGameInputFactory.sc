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
# jpackage org.allbinary.game.layer.special
# jclass SpecialGameInputFactory extends Object
global SpecialGameInputFactory__sinit = 0:i64
global SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT = 0:i64
# jsig SpecialGameInputFactory__sget_NO_SPECIAL_GAME_INPUT -> i64
fn SpecialGameInputFactory__sget_NO_SPECIAL_GAME_INPUT ()
    returning i64
    (SpecialGameInputFactory__clinit)
    return (deref SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT)
# jsig SpecialGameInputFactory__sset_NO_SPECIAL_GAME_INPUT i64 -> i64
fn SpecialGameInputFactory__sset_NO_SPECIAL_GAME_INPUT (v)
    returning i64
    let v = (jI v)
    (SpecialGameInputFactory__clinit)
    SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT = v
    return v
# jsig SpecialGameInputFactory__clinit -> i64
fn SpecialGameInputFactory__clinit ()
    returning i64
    if ((deref SpecialGameInputFactory__sinit) != 0:i64)
        return 0:i64
    SpecialGameInputFactory__sinit = 1:i64
    (Object__clinit)
    SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT = (SpecialGameInput__new_0)
    return 0:i64
# jsig SpecialGameInputFactory__initFields i64 -> i64
fn SpecialGameInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialGameInputFactory__init_0 i64 -> i64
fn SpecialGameInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpecialGameInputFactory__initFields this)
# jsig SpecialGameInputFactory__new_0 -> i64
fn SpecialGameInputFactory__new_0 ()
    returning i64
    (SpecialGameInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_SpecialGameInputFactory) (deref jsize_SpecialGameInputFactory))
    (SpecialGameInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

