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
# jclass ModifierOpenGLESImageProcessor extends OpenGLESImageProcessor
global ModifierOpenGLESImageProcessor__sinit = 0:i64
global ModifierOpenGLESImageProcessor__sv_instanceC = 0:i64
# jsig ModifierOpenGLESImageProcessor__sget_instanceC -> i64
fn ModifierOpenGLESImageProcessor__sget_instanceC ()
    returning i64
    (ModifierOpenGLESImageProcessor__clinit)
    return (deref ModifierOpenGLESImageProcessor__sv_instanceC)
# jsig ModifierOpenGLESImageProcessor__sset_instanceC i64 -> i64
fn ModifierOpenGLESImageProcessor__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (ModifierOpenGLESImageProcessor__clinit)
    ModifierOpenGLESImageProcessor__sv_instanceC = v
    return v
# jsig ModifierOpenGLESImageProcessor__clinit -> i64
fn ModifierOpenGLESImageProcessor__clinit ()
    returning i64
    if ((deref ModifierOpenGLESImageProcessor__sinit) != 0:i64)
        return 0:i64
    ModifierOpenGLESImageProcessor__sinit = 1:i64
    (OpenGLESImageProcessor__clinit)
    ModifierOpenGLESImageProcessor__sv_instanceC = (ModifierOpenGLESImageProcessor__new_0)
    return 0:i64
# jsig ModifierOpenGLESImageProcessor__initFields i64 -> i64
fn ModifierOpenGLESImageProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ModifierOpenGLESImageProcessor__init_0 i64 -> i64
fn ModifierOpenGLESImageProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (OpenGLESImageProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModifierOpenGLESImageProcessor__initFields this)
# jsig ModifierOpenGLESImageProcessor__new_0 -> i64
fn ModifierOpenGLESImageProcessor__new_0 ()
    returning i64
    (ModifierOpenGLESImageProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ModifierOpenGLESImageProcessor) (deref jsize_ModifierOpenGLESImageProcessor))
    (ModifierOpenGLESImageProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ModifierOpenGLESImageProcessor__s_getInstance_0 -> i64
fn ModifierOpenGLESImageProcessor__s_getInstance_0 ()
    returning i64
    (ModifierOpenGLESImageProcessor__clinit)
    return (ModifierOpenGLESImageProcessor__sget_instanceC)
# jsig ModifierOpenGLESImageProcessor__m_colorMask_5__pODDDD__xGL10_float_float_float_float i64 i64 i64 i64 i64 i64 -> i64
fn ModifierOpenGLESImageProcessor__m_colorMask_5__pODDDD__xGL10_float_float_float_float (this p_gl p_red p_green p_blue p_alpha)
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
    (jm_glColor4f_4__hDDDD (deref l_gl) (deref l_red) (deref l_green) (deref l_blue) (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

