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
# jclass OpenGLESDeviceImageTranslate extends OpenGLESImageTranslate
# jfield OpenGLESDeviceImageTranslate translateX translateY translateX2 translateY2
global OpenGLESDeviceImageTranslate__sinit = 0:i64
# jsig OpenGLESDeviceImageTranslate__clinit -> i64
fn OpenGLESDeviceImageTranslate__clinit ()
    returning i64
    if ((deref OpenGLESDeviceImageTranslate__sinit) != 0:i64)
        return 0:i64
    OpenGLESDeviceImageTranslate__sinit = 1:i64
    (OpenGLESImageTranslate__clinit)
    return 0:i64
# jsig OpenGLESDeviceImageTranslate__initFields i64 -> i64
fn OpenGLESDeviceImageTranslate__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESDeviceImageTranslate__uset_translateX this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESDeviceImageTranslate__uset_translateY this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESDeviceImageTranslate__uset_translateX2 this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESDeviceImageTranslate__uset_translateY2 this (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESDeviceImageTranslate__init_0 i64 -> i64
fn OpenGLESDeviceImageTranslate__init_0 (this)
    returning i64
    let this = (jI this)
    (OpenGLESImageTranslate__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESDeviceImageTranslate__initFields this)
# jsig OpenGLESDeviceImageTranslate__new_0 -> i64
fn OpenGLESDeviceImageTranslate__new_0 ()
    returning i64
    (OpenGLESDeviceImageTranslate__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESDeviceImageTranslate) (deref jsize_OpenGLESDeviceImageTranslate))
    (OpenGLESDeviceImageTranslate__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESDeviceImageTranslate__m_translate_4__pOODD__xGL10_OpenGLESImage_float_float i64 i64 i64 i64 i64 -> i64
fn OpenGLESDeviceImageTranslate__m_translate_4__pOODD__xGL10_OpenGLESImage_float_float (this p_gl p_openGLESImage p_x p_y)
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
    (jm_translate_3__hODD__xGL10_float_float (jgetf_imageProcessor (deref l_openGLESImage)) (deref l_gl) (jd2f (jd ((jf (OpenGLESDeviceImageTranslate__uget_translateX this)) + (jf (jd2f (jd ((jf (jgetf_scaleX (jgetf_openGLESImageProperties (deref l_openGLESImage)))) * (jf (deref l_x))))))))) (jd2f (jd ((jf (OpenGLESDeviceImageTranslate__uget_translateY this)) + (jf (jd2f (jd ((jf (jgetf_scaleY (jgetf_openGLESImageProperties (deref l_openGLESImage)))) * (jf (deref l_y))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESDeviceImageTranslate__m_translate2_2__pOO__xGL10_OpenGLESImage i64 i64 i64 -> i64
fn OpenGLESDeviceImageTranslate__m_translate2_2__pOO__xGL10_OpenGLESImage (this p_gl p_openGLESImage)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_openGLESImage = (jI p_openGLESImage)
    local l_gl : i64 = p_gl
    local l_openGLESImage : i64 = p_openGLESImage
    (jm_translate_3__hODD__xGL10_float_float (jgetf_imageProcessor (deref l_openGLESImage)) (deref l_gl) (OpenGLESDeviceImageTranslate__uget_translateX2 this) (OpenGLESDeviceImageTranslate__uget_translateY2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

