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
# jpackage org.allbinary.game.collision
# jclass LayerCollisionUtil extends Object
# jfield LayerCollisionUtil collisionProcessor
global LayerCollisionUtil__sinit = 0:i64
global LayerCollisionUtil__sv_instance = 0:i64
# jsig LayerCollisionUtil__sget_instance -> i64
fn LayerCollisionUtil__sget_instance ()
    returning i64
    (LayerCollisionUtil__clinit)
    return (deref LayerCollisionUtil__sv_instance)
# jsig LayerCollisionUtil__sset_instance i64 -> i64
fn LayerCollisionUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerCollisionUtil__clinit)
    LayerCollisionUtil__sv_instance = v
    return v
# jsig LayerCollisionUtil__clinit -> i64
fn LayerCollisionUtil__clinit ()
    returning i64
    if ((deref LayerCollisionUtil__sinit) != 0:i64)
        return 0:i64
    LayerCollisionUtil__sinit = 1:i64
    (Object__clinit)
    LayerCollisionUtil__sv_instance = (LayerCollisionUtil__new_0)
    return 0:i64
# jsig LayerCollisionUtil__initFields i64 -> i64
fn LayerCollisionUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerCollisionUtil__s_getInstance_0 -> i64
fn LayerCollisionUtil__s_getInstance_0 ()
    returning i64
    (LayerCollisionUtil__clinit)
    return (LayerCollisionUtil__sget_instance)
# jsig LayerCollisionUtil__init_0 i64 -> i64
fn LayerCollisionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerCollisionUtil__initFields this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameFeatureFactory : i64 = (GameFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0))) and (jt (jnot (jm_isFeature_1__hU (deref l_features) (jgetf_COLLISIONS_FORCED_TWO_DIMENSIONAL (deref l_gameFeatureFactory))))))))
        (LayerCollisionUtil__uset_collisionProcessor this (CollisionThreedProcessor__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (LayerCollisionUtil__uset_collisionProcessor this (Collision2DProcessor__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LayerCollisionUtil__new_0 -> i64
fn LayerCollisionUtil__new_0 ()
    returning i64
    (LayerCollisionUtil__clinit)
    local this : i64 = (jnew (deref jcid_LayerCollisionUtil) (deref jsize_LayerCollisionUtil))
    (LayerCollisionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerCollisionUtil__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer i64 i64 i64 -> i64
fn LayerCollisionUtil__m_isCollision_2__pOO__xAllBinaryLayer_AllBinaryLayer (this p_myLayer p_myLayer2)
    returning i64
    let this = (jI this)
    let p_myLayer = (jI p_myLayer)
    let p_myLayer2 = (jI p_myLayer2)
    local l_myLayer : i64 = p_myLayer
    local l_myLayer2 : i64 = p_myLayer2
    return (jm_isCollision_2__hOO__xAllBinaryLayer_AllBinaryLayer (LayerCollisionUtil__uget_collisionProcessor this) (deref l_myLayer) (deref l_myLayer2))

