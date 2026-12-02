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
# jpackage org.allbinary.layer.relationship
# jclass RelativeLayerRelationship extends RelativeRelationship
# jfield RelativeLayerRelationship layer
global RelativeLayerRelationship__sinit = 0:i64
# jsig RelativeLayerRelationship__clinit -> i64
fn RelativeLayerRelationship__clinit ()
    returning i64
    if ((deref RelativeLayerRelationship__sinit) != 0:i64)
        return 0:i64
    RelativeLayerRelationship__sinit = 1:i64
    (RelativeRelationship__clinit)
    return 0:i64
# jsig RelativeLayerRelationship__initFields i64 -> i64
fn RelativeLayerRelationship__initFields (this)
    returning i64
    let this = (jI this)
    (RelativeLayerRelationship__uset_layer this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RelativeLayerRelationship__init_3 i64 i64 i64 i64 -> i64
fn RelativeLayerRelationship__init_3 (this p_layer p_point p_typesAllowedList)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_point = (jI p_point)
    let p_typesAllowedList = (jI p_typesAllowedList)
    local l_layer : i64 = p_layer
    local l_point : i64 = p_point
    local l_typesAllowedList : i64 = p_typesAllowedList
    (RelativeRelationship__init_2 this (deref l_point) (deref l_typesAllowedList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RelativeLayerRelationship__initFields this)
    (RelativeLayerRelationship__uset_layer this (deref l_layer))
    return 0:i64
# jsig RelativeLayerRelationship__new_3 i64 i64 i64 -> i64
fn RelativeLayerRelationship__new_3 (p_layer p_point p_typesAllowedList)
    returning i64
    let p_layer = (jI p_layer)
    let p_point = (jI p_point)
    let p_typesAllowedList = (jI p_typesAllowedList)
    (RelativeLayerRelationship__clinit)
    local this : i64 = (jnew (deref jcid_RelativeLayerRelationship) (deref jsize_RelativeLayerRelationship))
    (RelativeLayerRelationship__init_3 (deref this) p_layer p_point p_typesAllowedList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RelativeLayerRelationship__m_getX_0 i64 -> i64
fn RelativeLayerRelationship__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getXP_0 (RelativeLayerRelationship__uget_layer this)) + (RelativeRelationship__m_getX_0 this)))
# jsig RelativeLayerRelationship__m_getY_0 i64 -> i64
fn RelativeLayerRelationship__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getYP_0 (RelativeLayerRelationship__uget_layer this)) + (RelativeRelationship__m_getY_0 this)))
# jsig RelativeLayerRelationship__m_getZ_0 i64 -> i64
fn RelativeLayerRelationship__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getZP_0 (RelativeLayerRelationship__uget_layer this)) + (RelativeRelationship__m_getZ_0 this)))

