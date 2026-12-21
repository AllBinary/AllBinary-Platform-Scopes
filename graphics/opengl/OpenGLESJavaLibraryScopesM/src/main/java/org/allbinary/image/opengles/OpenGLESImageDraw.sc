#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass OpenGLESImageDraw extends Object
global OpenGLESImageDraw__sinit = 0:i64
global OpenGLESImageDraw__sv_instance = 0:i64
# jsig OpenGLESImageDraw__sget_instance -> i64
fn OpenGLESImageDraw__sget_instance ()
    returning i64
    (OpenGLESImageDraw__clinit)
    return (deref OpenGLESImageDraw__sv_instance)
# jsig OpenGLESImageDraw__sset_instance i64 -> i64
fn OpenGLESImageDraw__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLESImageDraw__clinit)
    OpenGLESImageDraw__sv_instance = v
    return v
# jsig OpenGLESImageDraw__clinit -> i64
fn OpenGLESImageDraw__clinit ()
    returning i64
    if ((deref OpenGLESImageDraw__sinit) != 0:i64)
        return 0:i64
    OpenGLESImageDraw__sinit = 1:i64
    (Object__clinit)
    OpenGLESImageDraw__sv_instance = (OpenGLESImageDraw__new_0)
    return 0:i64
# jsig OpenGLESImageDraw__initFields i64 -> i64
fn OpenGLESImageDraw__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESImageDraw__init_0 i64 -> i64
fn OpenGLESImageDraw__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESImageDraw__initFields this)
# jsig OpenGLESImageDraw__new_0 -> i64
fn OpenGLESImageDraw__new_0 ()
    returning i64
    (OpenGLESImageDraw__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESImageDraw) (deref jsize_OpenGLESImageDraw))
    (OpenGLESImageDraw__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESImageDraw__s_getInstance_0 -> i64
fn OpenGLESImageDraw__s_getInstance_0 ()
    returning i64
    (OpenGLESImageDraw__clinit)
    return (OpenGLESImageDraw__sget_instance)
# jsig OpenGLESImageDraw__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESImageDraw__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int (this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_viewHeight = (jI p_viewHeight)
    let p_x_src = (jI p_x_src)
    let p_y_src = (jI p_y_src)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_gl : i64 = p_gl
    local l_viewHeight : i64 = p_viewHeight
    local l_x_src : i64 = p_x_src
    local l_y_src : i64 = p_y_src
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig OpenGLESImageDraw__m_draw_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLESImageDraw__m_draw_4__pOIII__xGL10_int_int_int (this p_gl p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_gl : i64 = p_gl
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64

