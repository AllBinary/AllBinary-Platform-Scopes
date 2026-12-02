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
# jpackage org.allbinary.game.layer
# jclass PlayerOwnedRTSLayers extends Object
# jfield PlayerOwnedRTSLayers rtsLayerList
global PlayerOwnedRTSLayers__sinit = 0:i64
# jsig PlayerOwnedRTSLayers__clinit -> i64
fn PlayerOwnedRTSLayers__clinit ()
    returning i64
    if ((deref PlayerOwnedRTSLayers__sinit) != 0:i64)
        return 0:i64
    PlayerOwnedRTSLayers__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PlayerOwnedRTSLayers__initFields i64 -> i64
fn PlayerOwnedRTSLayers__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerOwnedRTSLayers__uset_rtsLayerList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerOwnedRTSLayers__init_0 i64 -> i64
fn PlayerOwnedRTSLayers__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlayerOwnedRTSLayers__initFields this)
# jsig PlayerOwnedRTSLayers__new_0 -> i64
fn PlayerOwnedRTSLayers__new_0 ()
    returning i64
    (PlayerOwnedRTSLayers__clinit)
    local this : i64 = (jnew (deref jcid_PlayerOwnedRTSLayers) (deref jsize_PlayerOwnedRTSLayers))
    (PlayerOwnedRTSLayers__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerOwnedRTSLayers__m_toString_0 i64 -> i64
fn PlayerOwnedRTSLayers__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "All: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (PlayerOwnedRTSLayers__uget_rtsLayerList this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

