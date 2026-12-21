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
# jpackage org.allbinary.image.opengles
# jclass OpenGLImageUtilBase extends Object
global OpenGLImageUtilBase__sinit = 0:i64
# jsig OpenGLImageUtilBase__clinit -> i64
fn OpenGLImageUtilBase__clinit ()
    returning i64
    if ((deref OpenGLImageUtilBase__sinit) != 0:i64)
        return 0:i64
    OpenGLImageUtilBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLImageUtilBase__initFields i64 -> i64
fn OpenGLImageUtilBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLImageUtilBase__init_0 i64 -> i64
fn OpenGLImageUtilBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLImageUtilBase__initFields this)
# jsig OpenGLImageUtilBase__new_0 -> i64
fn OpenGLImageUtilBase__new_0 ()
    returning i64
    (OpenGLImageUtilBase__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLImageUtilBase) (deref jsize_OpenGLImageUtilBase))
    (OpenGLImageUtilBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLImageUtilBase__m_paint_3__pOOI__xOpenGLBitmap_OpenGLBitmap_int i64 i64 i64 i64 -> i64
fn OpenGLImageUtilBase__m_paint_3__pOOI__xOpenGLBitmap_OpenGLBitmap_int (this p_alphaBitmap p_originalBitmap p_index)
    returning i64
    let this = (jI this)
    let p_alphaBitmap = (jI p_alphaBitmap)
    let p_originalBitmap = (jI p_originalBitmap)
    let p_index = (jI p_index)
    local l_alphaBitmap : i64 = p_alphaBitmap
    local l_originalBitmap : i64 = p_originalBitmap
    local l_index : i64 = p_index
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageUtilBase__m_paint_4__pOOIO__xOpenGLBitmap_OpenGLBitmap_int_BasicColor i64 i64 i64 i64 i64 -> i64
fn OpenGLImageUtilBase__m_paint_4__pOOIO__xOpenGLBitmap_OpenGLBitmap_int_BasicColor (this p_colorBitmap p_originalBitmap p_alpha p_basicColor)
    returning i64
    let this = (jI this)
    let p_colorBitmap = (jI p_colorBitmap)
    let p_originalBitmap = (jI p_originalBitmap)
    let p_alpha = (jI p_alpha)
    let p_basicColor = (jI p_basicColor)
    local l_colorBitmap : i64 = p_colorBitmap
    local l_originalBitmap : i64 = p_originalBitmap
    local l_alpha : i64 = p_alpha
    local l_basicColor : i64 = p_basicColor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageUtilBase__m_createImage_1__pS i64 i64 -> i64
fn OpenGLImageUtilBase__m_createImage_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLImageUtilBase__m_createImageFromInputStream_1__pO__xInputStream i64 i64 -> i64
fn OpenGLImageUtilBase__m_createImageFromInputStream_1__pO__xInputStream (this p_inputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    local l_inputStream : i64 = p_inputStream
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

