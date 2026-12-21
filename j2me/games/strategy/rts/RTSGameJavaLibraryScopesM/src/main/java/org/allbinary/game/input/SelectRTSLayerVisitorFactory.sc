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
# jclass SelectRTSLayerVisitorFactory extends Object implements SelectRTSLayerVisitorFactoryInterface
global SelectRTSLayerVisitorFactory__sinit = 0:i64
global SelectRTSLayerVisitorFactory__sv_instance = 0:i64
# jsig SelectRTSLayerVisitorFactory__sget_instance -> i64
fn SelectRTSLayerVisitorFactory__sget_instance ()
    returning i64
    (SelectRTSLayerVisitorFactory__clinit)
    return (deref SelectRTSLayerVisitorFactory__sv_instance)
# jsig SelectRTSLayerVisitorFactory__sset_instance i64 -> i64
fn SelectRTSLayerVisitorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SelectRTSLayerVisitorFactory__clinit)
    SelectRTSLayerVisitorFactory__sv_instance = v
    return v
# jsig SelectRTSLayerVisitorFactory__clinit -> i64
fn SelectRTSLayerVisitorFactory__clinit ()
    returning i64
    if ((deref SelectRTSLayerVisitorFactory__sinit) != 0:i64)
        return 0:i64
    SelectRTSLayerVisitorFactory__sinit = 1:i64
    (Object__clinit)
    SelectRTSLayerVisitorFactory__sv_instance = (SelectRTSLayerVisitorFactory__new_0)
    return 0:i64
# jsig SelectRTSLayerVisitorFactory__initFields i64 -> i64
fn SelectRTSLayerVisitorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectRTSLayerVisitorFactory__s_getInstance_0 -> i64
fn SelectRTSLayerVisitorFactory__s_getInstance_0 ()
    returning i64
    (SelectRTSLayerVisitorFactory__clinit)
    return (SelectRTSLayerVisitorFactory__sget_instance)
# jsig SelectRTSLayerVisitorFactory__init_0 i64 -> i64
fn SelectRTSLayerVisitorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectRTSLayerVisitorFactory__initFields this)
    return 0:i64
# jsig SelectRTSLayerVisitorFactory__new_0 -> i64
fn SelectRTSLayerVisitorFactory__new_0 ()
    returning i64
    (SelectRTSLayerVisitorFactory__clinit)
    local this : i64 = (jnew (deref jcid_SelectRTSLayerVisitorFactory) (deref jsize_SelectRTSLayerVisitorFactory))
    (SelectRTSLayerVisitorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectRTSLayerVisitorFactory__m_create_1__pO__xSelectedRTSLayersPlayerGameInput i64 i64 -> i64
fn SelectRTSLayerVisitorFactory__m_create_1__pO__xSelectedRTSLayersPlayerGameInput (this p_selectedRTSLayersPlayerGameInput)
    returning i64
    let this = (jI this)
    let p_selectedRTSLayersPlayerGameInput = (jI p_selectedRTSLayersPlayerGameInput)
    local l_selectedRTSLayersPlayerGameInput : i64 = p_selectedRTSLayersPlayerGameInput
    return (SelectRTSLayerVisitor__new_0)

