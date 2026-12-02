#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.graphics.threed
# jclass RatioProcessor extends Object
global RatioProcessor__sinit = 0:i64
# jsig RatioProcessor__clinit -> i64
fn RatioProcessor__clinit ()
    returning i64
    if ((deref RatioProcessor__sinit) != 0:i64)
        return 0:i64
    RatioProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RatioProcessor__initFields i64 -> i64
fn RatioProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RatioProcessor__init_0 i64 -> i64
fn RatioProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RatioProcessor__initFields this)
# jsig RatioProcessor__new_0 -> i64
fn RatioProcessor__new_0 ()
    returning i64
    (RatioProcessor__clinit)
    local this : i64 = (jnew (deref jcid_RatioProcessor) (deref jsize_RatioProcessor))
    (RatioProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RatioProcessor__m_setCustom_3__pIID i64 i64 i64 i64 -> i64
fn RatioProcessor__m_setCustom_3__pIID (this p_width p_height p_ratio)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_ratio = (jI p_ratio)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_ratio : i64 = p_ratio
    return 0:i64

