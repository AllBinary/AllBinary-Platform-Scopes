#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.input
# jclass RTSLayerFormFactory extends Object implements RTSLayerFormFactoryInterface
global RTSLayerFormFactory__sinit = 0:i64
# jsig RTSLayerFormFactory__clinit -> i64
fn RTSLayerFormFactory__clinit ()
    returning i64
    if ((deref RTSLayerFormFactory__sinit) != 0:i64)
        return 0:i64
    RTSLayerFormFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RTSLayerFormFactory__initFields i64 -> i64
fn RTSLayerFormFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayerFormFactory__init_0 i64 -> i64
fn RTSLayerFormFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayerFormFactory__initFields this)
# jsig RTSLayerFormFactory__new_0 -> i64
fn RTSLayerFormFactory__new_0 ()
    returning i64
    (RTSLayerFormFactory__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerFormFactory) (deref jsize_RTSLayerFormFactory))
    (RTSLayerFormFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerFormFactory__m_getInstance_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerFormFactory__m_getInstance_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

