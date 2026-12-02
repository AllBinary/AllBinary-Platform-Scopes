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
# jpackage org.allbinary.emulator.device
# jclass TrueTypeFontUtilBase extends Object
global TrueTypeFontUtilBase__sinit = 0:i64
# jsig TrueTypeFontUtilBase__clinit -> i64
fn TrueTypeFontUtilBase__clinit ()
    returning i64
    if ((deref TrueTypeFontUtilBase__sinit) != 0:i64)
        return 0:i64
    TrueTypeFontUtilBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TrueTypeFontUtilBase__initFields i64 -> i64
fn TrueTypeFontUtilBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TrueTypeFontUtilBase__init_1 i64 i64 -> i64
fn TrueTypeFontUtilBase__init_1 (this p_scale)
    returning i64
    let this = (jI this)
    let p_scale = (jI p_scale)
    local l_scale : i64 = p_scale
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__initFields this)
    return 0:i64
# jsig TrueTypeFontUtilBase__new_1 i64 -> i64
fn TrueTypeFontUtilBase__new_1 (p_scale)
    returning i64
    let p_scale = (jI p_scale)
    (TrueTypeFontUtilBase__clinit)
    local this : i64 = (jnew (deref jcid_TrueTypeFontUtilBase) (deref jsize_TrueTypeFontUtilBase))
    (TrueTypeFontUtilBase__init_1 (deref this) p_scale)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrueTypeFontUtilBase__m_getAsTextureSize_1__pI i64 i64 -> i64
fn TrueTypeFontUtilBase__m_getAsTextureSize_1__pI (this p_textureSize)
    returning i64
    let this = (jI this)
    let p_textureSize = (jI p_textureSize)
    local l_textureSize : i64 = p_textureSize
    return -1:i64
# jsig TrueTypeFontUtilBase__m_getCellSize_1__pI i64 i64 -> i64
fn TrueTypeFontUtilBase__m_getCellSize_1__pI (this p_cellSize)
    returning i64
    let this = (jI this)
    let p_cellSize = (jI p_cellSize)
    local l_cellSize : i64 = p_cellSize
    return -1:i64

