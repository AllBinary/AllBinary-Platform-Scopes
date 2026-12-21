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
# jpackage org.allbinary.math
# jclass LayerDistanceUtil extends Object
# jfield LayerDistanceUtil mathUtil
global LayerDistanceUtil__sinit = 0:i64
global LayerDistanceUtil__sv_instance = 0:i64
# jsig LayerDistanceUtil__sget_instance -> i64
fn LayerDistanceUtil__sget_instance ()
    returning i64
    (LayerDistanceUtil__clinit)
    return (deref LayerDistanceUtil__sv_instance)
# jsig LayerDistanceUtil__sset_instance i64 -> i64
fn LayerDistanceUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerDistanceUtil__clinit)
    LayerDistanceUtil__sv_instance = v
    return v
# jsig LayerDistanceUtil__clinit -> i64
fn LayerDistanceUtil__clinit ()
    returning i64
    if ((deref LayerDistanceUtil__sinit) != 0:i64)
        return 0:i64
    LayerDistanceUtil__sinit = 1:i64
    (Object__clinit)
    LayerDistanceUtil__sv_instance = (LayerDistanceUtil__new_0)
    return 0:i64
# jsig LayerDistanceUtil__initFields i64 -> i64
fn LayerDistanceUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LayerDistanceUtil__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerDistanceUtil__init_0 i64 -> i64
fn LayerDistanceUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerDistanceUtil__initFields this)
# jsig LayerDistanceUtil__new_0 -> i64
fn LayerDistanceUtil__new_0 ()
    returning i64
    (LayerDistanceUtil__clinit)
    local this : i64 = (jnew (deref jcid_LayerDistanceUtil) (deref jsize_LayerDistanceUtil))
    (LayerDistanceUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerDistanceUtil__s_getInstance_0 -> i64
fn LayerDistanceUtil__s_getInstance_0 ()
    returning i64
    (LayerDistanceUtil__clinit)
    return (LayerDistanceUtil__sget_instance)
# jsig LayerDistanceUtil__m_getDistance_2__pOO__xAllBinaryLayer_AllBinaryLayer i64 i64 i64 -> i64
fn LayerDistanceUtil__m_getDistance_2__pOO__xAllBinaryLayer_AllBinaryLayer (this p_layerInterface p_layerInterface2)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_layerInterface2 = (jI p_layerInterface2)
    local l_layerInterface : i64 = p_layerInterface
    local l_layerInterface2 : i64 = p_layerInterface2
    local l_dx : i64 = (ji ((ji ((jm_getXP_0 (deref l_layerInterface)) + (jm_getHalfWidth_0 (deref l_layerInterface)))) - (ji ((jm_getXP_0 (deref l_layerInterface2)) + (jm_getHalfWidth_0 (deref l_layerInterface2))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dy : i64 = (ji ((ji ((jm_getYP_0 (deref l_layerInterface)) + (jm_getHalfHeight_0 (deref l_layerInterface)))) - (ji ((jm_getYP_0 (deref l_layerInterface2)) + (jm_getHalfHeight_0 (deref l_layerInterface2))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_sqrt_1__hI (LayerDistanceUtil__uget_mathUtil this) (ji ((ji ((deref l_dx) * (deref l_dx))) + (ji ((deref l_dy) * (deref l_dy))))))
# jsig LayerDistanceUtil__m_getDistance3D_2__pOO__xAllBinaryLayer_AllBinaryLayer i64 i64 i64 -> i64
fn LayerDistanceUtil__m_getDistance3D_2__pOO__xAllBinaryLayer_AllBinaryLayer (this p_layerInterface p_layerInterface2)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_layerInterface2 = (jI p_layerInterface2)
    local l_layerInterface : i64 = p_layerInterface
    local l_layerInterface2 : i64 = p_layerInterface2
    local l_dx : i64 = (ji ((ji ((jm_getXP_0 (deref l_layerInterface)) + (jm_getHalfWidth_0 (deref l_layerInterface)))) - (ji ((jm_getXP_0 (deref l_layerInterface2)) + (jm_getHalfWidth_0 (deref l_layerInterface2))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dy : i64 = (ji ((ji ((jm_getYP_0 (deref l_layerInterface)) + (jm_getHalfHeight_0 (deref l_layerInterface)))) - (ji ((jm_getYP_0 (deref l_layerInterface2)) + (jm_getHalfHeight_0 (deref l_layerInterface2))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dz : i64 = (ji ((ji ((jm_getZP_0 (deref l_layerInterface)) + (jm_getHalfDepth_0 (deref l_layerInterface)))) - (ji ((jm_getZP_0 (deref l_layerInterface2)) + (jm_getHalfDepth_0 (deref l_layerInterface2))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_sqrt_1__hI (LayerDistanceUtil__uget_mathUtil this) (ji ((ji ((ji ((deref l_dx) * (deref l_dx))) + (ji ((deref l_dy) * (deref l_dy))))) + (ji ((deref l_dz) * (deref l_dz))))))
# jsig LayerDistanceUtil__m_getDistanceAt_2__pOO__xAllBinaryLayer_GPoint i64 i64 i64 -> i64
fn LayerDistanceUtil__m_getDistanceAt_2__pOO__xAllBinaryLayer_GPoint (this p_layerInterface p_point)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_point = (jI p_point)
    local l_layerInterface : i64 = p_layerInterface
    local l_point : i64 = p_point
    local l_dx : i64 = (ji ((jm_getXP_0 (deref l_layerInterface)) - (jm_getX_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dy : i64 = (ji ((jm_getYP_0 (deref l_layerInterface)) - (jm_getY_0 (deref l_point))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_sqrt_1__hI (LayerDistanceUtil__uget_mathUtil this) (ji ((ji ((deref l_dx) * (deref l_dx))) + (ji ((deref l_dy) * (deref l_dy))))))

