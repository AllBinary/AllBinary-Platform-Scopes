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
# jpackage org.allbinary.game.combat.destroy
# jclass DestroyableSimpleBehavior extends DestroyableBaseBehavior
# jfield DestroyableSimpleBehavior ownerLayer destroyed
global DestroyableSimpleBehavior__sinit = 0:i64
# jsig DestroyableSimpleBehavior__clinit -> i64
fn DestroyableSimpleBehavior__clinit ()
    returning i64
    if ((deref DestroyableSimpleBehavior__sinit) != 0:i64)
        return 0:i64
    DestroyableSimpleBehavior__sinit = 1:i64
    (DestroyableBaseBehavior__clinit)
    return 0:i64
# jsig DestroyableSimpleBehavior__initFields i64 -> i64
fn DestroyableSimpleBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (DestroyableSimpleBehavior__uset_destroyed this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyableSimpleBehavior__init_1 i64 i64 -> i64
fn DestroyableSimpleBehavior__init_1 (this p_ownerLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    (DestroyableBaseBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyableSimpleBehavior__initFields this)
    (DestroyableSimpleBehavior__uset_ownerLayer this (deref l_ownerLayer))
    return 0:i64
# jsig DestroyableSimpleBehavior__new_1 i64 -> i64
fn DestroyableSimpleBehavior__new_1 (p_ownerLayer)
    returning i64
    let p_ownerLayer = (jI p_ownerLayer)
    (DestroyableSimpleBehavior__clinit)
    local this : i64 = (jnew (deref jcid_DestroyableSimpleBehavior) (deref jsize_DestroyableSimpleBehavior))
    (DestroyableSimpleBehavior__init_1 (deref this) p_ownerLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyableSimpleBehavior__m_isDestroyed_0 i64 -> i64
fn DestroyableSimpleBehavior__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    return (DestroyableSimpleBehavior__uget_destroyed this)
# jsig DestroyableSimpleBehavior__m_setDestroyed_1__pZ i64 i64 -> i64
fn DestroyableSimpleBehavior__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (DestroyableSimpleBehavior__uset_destroyed this (deref l_destroyed))
    if (jt (jm_isDestroyed_0 this))
        (jm_add_1__hO (DestroyedLayerProcessor__s_getInstance_0) (DestroyableSimpleBehavior__uget_ownerLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

