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
# jpackage org.allbinary.emulator.device
# jclass TrueTypeFontUtil extends TrueTypeFontUtilBase
# jfield TrueTypeFontUtil fontImage
global TrueTypeFontUtil__sinit = 0:i64
global TrueTypeFontUtil__sv_instance = 0:i64
# jsig TrueTypeFontUtil__sget_instance -> i64
fn TrueTypeFontUtil__sget_instance ()
    returning i64
    (TrueTypeFontUtil__clinit)
    return (deref TrueTypeFontUtil__sv_instance)
# jsig TrueTypeFontUtil__sset_instance i64 -> i64
fn TrueTypeFontUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TrueTypeFontUtil__clinit)
    TrueTypeFontUtil__sv_instance = v
    return v
# jsig TrueTypeFontUtil__clinit -> i64
fn TrueTypeFontUtil__clinit ()
    returning i64
    if ((deref TrueTypeFontUtil__sinit) != 0:i64)
        return 0:i64
    TrueTypeFontUtil__sinit = 1:i64
    (TrueTypeFontUtilBase__clinit)
    TrueTypeFontUtil__sv_instance = (TrueTypeFontUtil__new_0)
    return 0:i64
# jsig TrueTypeFontUtil__initFields i64 -> i64
fn TrueTypeFontUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TrueTypeFontUtil__uset_fontImage this (OpenGLESImage__sget_NULL_OPENGL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__s_getInstance_0 -> i64
fn TrueTypeFontUtil__s_getInstance_0 ()
    returning i64
    (TrueTypeFontUtil__clinit)
    return (TrueTypeFontUtil__sget_instance)
# jsig TrueTypeFontUtil__init_0 i64 -> i64
fn TrueTypeFontUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (TrueTypeFontUtilBase__init_1 this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtil__initFields this)
    return 0:i64
# jsig TrueTypeFontUtil__new_0 -> i64
fn TrueTypeFontUtil__new_0 ()
    returning i64
    (TrueTypeFontUtil__clinit)
    local this : i64 = (jnew (deref jcid_TrueTypeFontUtil) (deref jsize_TrueTypeFontUtil))
    (TrueTypeFontUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrueTypeFontUtil__m_getAsTextureSize_1__pI i64 i64 -> i64
fn TrueTypeFontUtil__m_getAsTextureSize_1__pI (this p_textureSize)
    returning i64
    let this = (jI this)
    let p_textureSize = (jI p_textureSize)
    local l_textureSize : i64 = p_textureSize
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_getCellSize_1__pI i64 i64 -> i64
fn TrueTypeFontUtil__m_getCellSize_1__pI (this p_cellSize)
    returning i64
    let this = (jI this)
    let p_cellSize = (jI p_cellSize)
    local l_cellSize : i64 = p_cellSize
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_getFontBitmap_4__pSIIO__xString_int_int_BasicColor i64 i64 i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontBitmap_4__pSIIO__xString_int_int_BasicColor (this p_filename p_fontSize p_cellSize p_basicColor)
    returning i64
    let this = (jI this)
    let p_filename = (jI p_filename)
    let p_fontSize = (jI p_fontSize)
    let p_cellSize = (jI p_cellSize)
    let p_basicColor = (jI p_basicColor)
    local l_filename : i64 = p_filename
    local l_fontSize : i64 = p_fontSize
    local l_cellSize : i64 = p_cellSize
    local l_basicColor : i64 = p_basicColor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_saveFontAtlasAsFile_0 i64 -> i64
fn TrueTypeFontUtil__m_saveFontAtlasAsFile_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TrueTypeFontUtil__m_getFontBitmapGL_4__pOSIO__xGL10_String_int_BasicColor i64 i64 i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontBitmapGL_4__pOSIO__xGL10_String_int_BasicColor (this p_gl p_filename p_cellSize p_basicColor)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_filename = (jI p_filename)
    let p_cellSize = (jI p_cellSize)
    let p_basicColor = (jI p_basicColor)
    local l_gl : i64 = p_gl
    local l_filename : i64 = p_filename
    local l_cellSize : i64 = p_cellSize
    local l_basicColor : i64 = p_basicColor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_getFontWidths_2__pSI i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontWidths_2__pSI (this p_filename p_fontSize)
    returning i64
    let this = (jI this)
    let p_filename = (jI p_filename)
    let p_fontSize = (jI p_fontSize)
    local l_filename : i64 = p_filename
    local l_fontSize : i64 = p_fontSize
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

