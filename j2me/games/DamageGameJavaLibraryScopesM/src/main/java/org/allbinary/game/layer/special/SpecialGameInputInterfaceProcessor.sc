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
# jclass SpecialGameInputInterfaceProcessor extends GameInputProcessor
# jfield SpecialGameInputInterfaceProcessor specialGameInputInterface
global SpecialGameInputInterfaceProcessor__sinit = 0:i64
# jsig SpecialGameInputInterfaceProcessor__clinit -> i64
fn SpecialGameInputInterfaceProcessor__clinit ()
    returning i64
    if ((deref SpecialGameInputInterfaceProcessor__sinit) != 0:i64)
        return 0:i64
    SpecialGameInputInterfaceProcessor__sinit = 1:i64
    (GameInputProcessor__clinit)
    return 0:i64
# jsig SpecialGameInputInterfaceProcessor__initFields i64 -> i64
fn SpecialGameInputInterfaceProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialGameInputInterfaceProcessor__init_1 i64 i64 -> i64
fn SpecialGameInputInterfaceProcessor__init_1 (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (GameInputProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialGameInputInterfaceProcessor__initFields this)
    (SpecialGameInputInterfaceProcessor__uset_specialGameInputInterface this (deref l_collidableDestroyableDamageableLayer))
    return 0:i64
# jsig SpecialGameInputInterfaceProcessor__new_1 i64 -> i64
fn SpecialGameInputInterfaceProcessor__new_1 (p_collidableDestroyableDamageableLayer)
    returning i64
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    (SpecialGameInputInterfaceProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SpecialGameInputInterfaceProcessor) (deref jsize_SpecialGameInputInterfaceProcessor))
    (SpecialGameInputInterfaceProcessor__init_1 (deref this) p_collidableDestroyableDamageableLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

