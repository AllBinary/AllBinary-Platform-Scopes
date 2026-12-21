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
# jclass OpenGLESImageTranslate extends Object
global OpenGLESImageTranslate__sinit = 0:i64
global OpenGLESImageTranslate__sv_instance = 0:i64
# jsig OpenGLESImageTranslate__sget_instance -> i64
fn OpenGLESImageTranslate__sget_instance ()
    returning i64
    (OpenGLESImageTranslate__clinit)
    return (deref OpenGLESImageTranslate__sv_instance)
# jsig OpenGLESImageTranslate__sset_instance i64 -> i64
fn OpenGLESImageTranslate__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLESImageTranslate__clinit)
    OpenGLESImageTranslate__sv_instance = v
    return v
# jsig OpenGLESImageTranslate__clinit -> i64
fn OpenGLESImageTranslate__clinit ()
    returning i64
    if ((deref OpenGLESImageTranslate__sinit) != 0:i64)
        return 0:i64
    OpenGLESImageTranslate__sinit = 1:i64
    (Object__clinit)
    OpenGLESImageTranslate__sv_instance = (OpenGLESImageTranslate__new_0)
    return 0:i64
# jsig OpenGLESImageTranslate__initFields i64 -> i64
fn OpenGLESImageTranslate__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESImageTranslate__init_0 i64 -> i64
fn OpenGLESImageTranslate__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESImageTranslate__initFields this)
# jsig OpenGLESImageTranslate__new_0 -> i64
fn OpenGLESImageTranslate__new_0 ()
    returning i64
    (OpenGLESImageTranslate__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESImageTranslate) (deref jsize_OpenGLESImageTranslate))
    (OpenGLESImageTranslate__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESImageTranslate__s_getInstance_0 -> i64
fn OpenGLESImageTranslate__s_getInstance_0 ()
    returning i64
    (OpenGLESImageTranslate__clinit)
    return (OpenGLESImageTranslate__sget_instance)
# jsig OpenGLESImageTranslate__m_translate_4__pOODD__xGL10_OpenGLESImage_float_float i64 i64 i64 i64 i64 -> i64
fn OpenGLESImageTranslate__m_translate_4__pOODD__xGL10_OpenGLESImage_float_float (this p_gl p_openGLESImage p_x p_y)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_openGLESImage = (jI p_openGLESImage)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_gl : i64 = p_gl
    local l_openGLESImage : i64 = p_openGLESImage
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_translate_3__hODD__xGL10_float_float (jgetf_imageProcessor (deref l_openGLESImage)) (deref l_gl) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImageTranslate__m_translate2_2__pOO__xGL10_OpenGLESImage i64 i64 i64 -> i64
fn OpenGLESImageTranslate__m_translate2_2__pOO__xGL10_OpenGLESImage (this p_gl p_openGLESImage)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_openGLESImage = (jI p_openGLESImage)
    local l_gl : i64 = p_gl
    local l_openGLESImage : i64 = p_openGLESImage
    return 0:i64

