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
# jclass OpenGLESImageProcessor extends Object
global OpenGLESImageProcessor__sinit = 0:i64
global OpenGLESImageProcessor__sv_instance = 0:i64
# jsig OpenGLESImageProcessor__sget_instance -> i64
fn OpenGLESImageProcessor__sget_instance ()
    returning i64
    (OpenGLESImageProcessor__clinit)
    return (deref OpenGLESImageProcessor__sv_instance)
# jsig OpenGLESImageProcessor__sset_instance i64 -> i64
fn OpenGLESImageProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLESImageProcessor__clinit)
    OpenGLESImageProcessor__sv_instance = v
    return v
# jsig OpenGLESImageProcessor__clinit -> i64
fn OpenGLESImageProcessor__clinit ()
    returning i64
    if ((deref OpenGLESImageProcessor__sinit) != 0:i64)
        return 0:i64
    OpenGLESImageProcessor__sinit = 1:i64
    (Object__clinit)
    OpenGLESImageProcessor__sv_instance = (OpenGLESImageProcessor__new_0)
    return 0:i64
# jsig OpenGLESImageProcessor__initFields i64 -> i64
fn OpenGLESImageProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESImageProcessor__init_0 i64 -> i64
fn OpenGLESImageProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESImageProcessor__initFields this)
# jsig OpenGLESImageProcessor__new_0 -> i64
fn OpenGLESImageProcessor__new_0 ()
    returning i64
    (OpenGLESImageProcessor__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESImageProcessor) (deref jsize_OpenGLESImageProcessor))
    (OpenGLESImageProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESImageProcessor__s_getInstance_0 -> i64
fn OpenGLESImageProcessor__s_getInstance_0 ()
    returning i64
    (OpenGLESImageProcessor__clinit)
    return (OpenGLESImageProcessor__sget_instance)
# jsig OpenGLESImageProcessor__m_translate_3__pODD__xGL10_float_float i64 i64 i64 i64 -> i64
fn OpenGLESImageProcessor__m_translate_3__pODD__xGL10_float_float (this p_gl p_translateX p_translateY)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_translateX = (jI p_translateX)
    let p_translateY = (jI p_translateY)
    local l_gl : i64 = p_gl
    local l_translateX : i64 = p_translateX
    local l_translateY : i64 = p_translateY
    (jm_glTranslatef_3__hDDI (deref l_gl) (deref l_translateX) (deref l_translateY) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImageProcessor__m_rotate_2__pOD__xGL10_float i64 i64 i64 -> i64
fn OpenGLESImageProcessor__m_rotate_2__pOD__xGL10_float (this p_gl p_angle)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_angle = (jI p_angle)
    local l_gl : i64 = p_gl
    local l_angle : i64 = p_angle
    (jm_glRotatef_4__hDIII (deref l_gl) (jd (0.0:f64 - (jf (deref l_angle)))) 0:i64 0:i64 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImageProcessor__m_scale_3__pODD__xGL10_float_float i64 i64 i64 i64 -> i64
fn OpenGLESImageProcessor__m_scale_3__pODD__xGL10_float_float (this p_gl p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_gl : i64 = p_gl
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    (jm_glScalef_3__hDDI (deref l_gl) (deref l_scaleX) (deref l_scaleY) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImageProcessor__m_colorMask_5__pODDDD__xGL10_float_float_float_float i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESImageProcessor__m_colorMask_5__pODDDD__xGL10_float_float_float_float (this p_gl p_red p_green p_blue p_alpha)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_red = (jI p_red)
    let p_green = (jI p_green)
    let p_blue = (jI p_blue)
    let p_alpha = (jI p_alpha)
    local l_gl : i64 = p_gl
    local l_red : i64 = p_red
    local l_green : i64 = p_green
    local l_blue : i64 = p_blue
    local l_alpha : i64 = p_alpha
    return 0:i64

