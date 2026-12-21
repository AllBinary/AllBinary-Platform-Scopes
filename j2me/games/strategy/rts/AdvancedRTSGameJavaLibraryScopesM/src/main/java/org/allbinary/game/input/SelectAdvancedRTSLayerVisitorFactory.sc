#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jclass SelectAdvancedRTSLayerVisitorFactory extends Object implements SelectRTSLayerVisitorFactoryInterface
global SelectAdvancedRTSLayerVisitorFactory__sinit = 0:i64
global SelectAdvancedRTSLayerVisitorFactory__sv_instance = 0:i64
# jsig SelectAdvancedRTSLayerVisitorFactory__sget_instance -> i64
fn SelectAdvancedRTSLayerVisitorFactory__sget_instance ()
    returning i64
    (SelectAdvancedRTSLayerVisitorFactory__clinit)
    return (deref SelectAdvancedRTSLayerVisitorFactory__sv_instance)
# jsig SelectAdvancedRTSLayerVisitorFactory__sset_instance i64 -> i64
fn SelectAdvancedRTSLayerVisitorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SelectAdvancedRTSLayerVisitorFactory__clinit)
    SelectAdvancedRTSLayerVisitorFactory__sv_instance = v
    return v
# jsig SelectAdvancedRTSLayerVisitorFactory__clinit -> i64
fn SelectAdvancedRTSLayerVisitorFactory__clinit ()
    returning i64
    if ((deref SelectAdvancedRTSLayerVisitorFactory__sinit) != 0:i64)
        return 0:i64
    SelectAdvancedRTSLayerVisitorFactory__sinit = 1:i64
    (Object__clinit)
    SelectAdvancedRTSLayerVisitorFactory__sv_instance = (SelectAdvancedRTSLayerVisitorFactory__new_0)
    return 0:i64
# jsig SelectAdvancedRTSLayerVisitorFactory__initFields i64 -> i64
fn SelectAdvancedRTSLayerVisitorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectAdvancedRTSLayerVisitorFactory__s_getInstance_0 -> i64
fn SelectAdvancedRTSLayerVisitorFactory__s_getInstance_0 ()
    returning i64
    (SelectAdvancedRTSLayerVisitorFactory__clinit)
    return (SelectAdvancedRTSLayerVisitorFactory__sget_instance)
# jsig SelectAdvancedRTSLayerVisitorFactory__init_0 i64 -> i64
fn SelectAdvancedRTSLayerVisitorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectAdvancedRTSLayerVisitorFactory__initFields this)
    return 0:i64
# jsig SelectAdvancedRTSLayerVisitorFactory__new_0 -> i64
fn SelectAdvancedRTSLayerVisitorFactory__new_0 ()
    returning i64
    (SelectAdvancedRTSLayerVisitorFactory__clinit)
    local this : i64 = (jnew (deref jcid_SelectAdvancedRTSLayerVisitorFactory) (deref jsize_SelectAdvancedRTSLayerVisitorFactory))
    (SelectAdvancedRTSLayerVisitorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectAdvancedRTSLayerVisitorFactory__m_create_1__pO__xSelectedRTSLayersPlayerGameInput i64 i64 -> i64
fn SelectAdvancedRTSLayerVisitorFactory__m_create_1__pO__xSelectedRTSLayersPlayerGameInput (this p_selectedRTSLayersPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    local l_selectedRTSLayersPlayerGameInput : i64 = p_selectedRTSLayersPlayerGameInput
    return (SelectAdvancedRTSLayerVisitor__new_1 (deref l_selectedRTSLayersPlayerGameInput))

