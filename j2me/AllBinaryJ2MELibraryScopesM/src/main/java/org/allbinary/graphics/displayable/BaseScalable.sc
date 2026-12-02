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
# jpackage org.allbinary.graphics.displayable
# jclass BaseScalable extends Object implements ScalableListener
global BaseScalable__sinit = 0:i64
# jsig BaseScalable__clinit -> i64
fn BaseScalable__clinit ()
    returning i64
    if ((deref BaseScalable__sinit) != 0:i64)
        return 0:i64
    BaseScalable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseScalable__initFields i64 -> i64
fn BaseScalable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseScalable__init_0 i64 -> i64
fn BaseScalable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseScalable__initFields this)
# jsig BaseScalable__new_0 -> i64
fn BaseScalable__new_0 ()
    returning i64
    (BaseScalable__clinit)
    local this : i64 = (jnew (deref jcid_BaseScalable) (deref jsize_BaseScalable))
    (BaseScalable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseScalable__m_getRatio_1__pD i64 i64 -> i64
fn BaseScalable__m_getRatio_1__pD (this p_ratio)
    returning i64
    let this = (jI this)
    let p_ratio = (jI p_ratio)
    local l_ratio : i64 = p_ratio
    return (jd 1.0:f64)
# jsig BaseScalable__m_getLeft_1__pI i64 i64 -> i64
fn BaseScalable__m_getLeft_1__pI (this p_xOffset)
    returning i64
    let this = (jI this)
    let p_xOffset = (jI p_xOffset)
    local l_xOffset : i64 = p_xOffset
    return -1:i64
# jsig BaseScalable__m_getTop_1__pI i64 i64 -> i64
fn BaseScalable__m_getTop_1__pI (this p_yOffset)
    returning i64
    let this = (jI this)
    let p_yOffset = (jI p_yOffset)
    local l_yOffset : i64 = p_yOffset
    return -1:i64
# jsig BaseScalable__m_scale_1__pD i64 i64 -> i64
fn BaseScalable__m_scale_1__pD (this p_ratio)
    returning i64
    let this = (jI this)
    let p_ratio = (jI p_ratio)
    local l_ratio : i64 = p_ratio
    return 0:i64

