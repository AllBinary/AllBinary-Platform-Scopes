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
# jpackage org.allbinary.animation
# jclass VectorAnimationFactory extends Object implements VectorAnimationFactoryInterface
global VectorAnimationFactory__sinit = 0:i64
# jsig VectorAnimationFactory__clinit -> i64
fn VectorAnimationFactory__clinit ()
    returning i64
    if ((deref VectorAnimationFactory__sinit) != 0:i64)
        return 0:i64
    VectorAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VectorAnimationFactory__initFields i64 -> i64
fn VectorAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorAnimationFactory__init_0 i64 -> i64
fn VectorAnimationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VectorAnimationFactory__initFields this)
# jsig VectorAnimationFactory__new_0 -> i64
fn VectorAnimationFactory__new_0 ()
    returning i64
    (VectorAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_VectorAnimationFactory) (deref jsize_VectorAnimationFactory))
    (VectorAnimationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorAnimationFactory__m_getInstance_2__pAO__xintAAA_BasicColor i64 i64 i64 -> i64
fn VectorAnimationFactory__m_getInstance_2__pAO__xintAAA_BasicColor (this p_points p_basicColor)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_basicColor = (jI p_basicColor)
    local l_points : i64 = p_points
    local l_basicColor : i64 = p_basicColor
    return (VectorAnimation__new_3 (deref l_points) (deref l_basicColor) (AnimationBehavior__s_getInstance_0))

