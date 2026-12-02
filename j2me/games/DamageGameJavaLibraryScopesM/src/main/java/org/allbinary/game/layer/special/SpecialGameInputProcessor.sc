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
# jpackage org.allbinary.game.layer.special
# jclass SpecialGameInputProcessor extends GameInputProcessor
# jfield SpecialGameInputProcessor collidableDestroyableDamageableLayer
global SpecialGameInputProcessor__sinit = 0:i64
# jsig SpecialGameInputProcessor__clinit -> i64
fn SpecialGameInputProcessor__clinit ()
    returning i64
    if ((deref SpecialGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    SpecialGameInputProcessor__sinit = 1:i64
    (GameInputProcessor__clinit)
    return 0:i64
# jsig SpecialGameInputProcessor__initFields i64 -> i64
fn SpecialGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialGameInputProcessor__init_1 i64 i64 -> i64
fn SpecialGameInputProcessor__init_1 (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (GameInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialGameInputProcessor__initFields this)
    (SpecialGameInputProcessor__uset_collidableDestroyableDamageableLayer this (deref l_collidableDestroyableDamageableLayer))
    return 0:i64
# jsig SpecialGameInputProcessor__new_1 i64 -> i64
fn SpecialGameInputProcessor__new_1 (p_collidableDestroyableDamageableLayer)
    returning i64
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    (SpecialGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SpecialGameInputProcessor) (deref jsize_SpecialGameInputProcessor))
    (SpecialGameInputProcessor__init_1 (deref this) p_collidableDestroyableDamageableLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

