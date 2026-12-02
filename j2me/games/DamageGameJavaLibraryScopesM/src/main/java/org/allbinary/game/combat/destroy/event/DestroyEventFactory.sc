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
# jpackage org.allbinary.game.combat.destroy.event
# jclass DestroyEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
# jfield DestroyEventFactory combatGameCanvas
global DestroyEventFactory__sinit = 0:i64
# jsig DestroyEventFactory__clinit -> i64
fn DestroyEventFactory__clinit ()
    returning i64
    if ((deref DestroyEventFactory__sinit) != 0:i64)
        return 0:i64
    DestroyEventFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DestroyEventFactory__initFields i64 -> i64
fn DestroyEventFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DestroyEventFactory__init_1 i64 i64 -> i64
fn DestroyEventFactory__init_1 (this p_combatGameCanvas)
    returning i64
    let this = (jI this)
    let p_combatGameCanvas = (jI p_combatGameCanvas)
    local l_combatGameCanvas : i64 = p_combatGameCanvas
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyEventFactory__initFields this)
    (DestroyEventFactory__uset_combatGameCanvas this (deref l_combatGameCanvas))
    return 0:i64
# jsig DestroyEventFactory__new_1 i64 -> i64
fn DestroyEventFactory__new_1 (p_combatGameCanvas)
    returning i64
    let p_combatGameCanvas = (jI p_combatGameCanvas)
    (DestroyEventFactory__clinit)
    local this : i64 = (jnew (deref jcid_DestroyEventFactory) (deref jsize_DestroyEventFactory))
    (DestroyEventFactory__init_1 (deref this) p_combatGameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyEventFactory__m_getInstance_0 i64 -> i64
fn DestroyEventFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (DestroyedEvent__new_1 (DestroyEventFactory__uget_combatGameCanvas this))

