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
# jpackage org.allbinary.image.opengles
# jclass OpenGLESGL11ExtImage extends OpenGLESImage
# jfield OpenGLESGL11ExtImage logUtil a rectangle
global OpenGLESGL11ExtImage__sinit = 0:i64
# jsig OpenGLESGL11ExtImage__clinit -> i64
fn OpenGLESGL11ExtImage__clinit ()
    returning i64
    if ((deref OpenGLESGL11ExtImage__sinit) != 0:i64)
        return 0:i64
    OpenGLESGL11ExtImage__sinit = 1:i64
    (OpenGLESImage__clinit)
    return 0:i64
# jsig OpenGLESGL11ExtImage__initFields i64 -> i64
fn OpenGLESGL11ExtImage__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESGL11ExtImage__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL11ExtImage__init_3 i64 i64 i64 i64 -> i64
fn OpenGLESGL11ExtImage__init_3 (this p_image p_bitmapFactory p_textureFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    local l_image : i64 = p_image
    local l_bitmapFactory : i64 = p_bitmapFactory
    local l_textureFactory : i64 = p_textureFactory
    (OpenGLESImage__init_3 this (deref l_image) (deref l_bitmapFactory) (deref l_textureFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11ExtImage__initFields this)
    (jm_onDisplayChangeEvent_1__hU this (jgetf_displayChangeEvent (DisplayInfoSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11ExtImage__uset_rectangle this (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 0:i64) (jr_aput ja1 1:i64 (jm_getHeight_0 this)) (jr_aput ja1 2:i64 (jm_getWidth_0 this)) (jr_aput ja1 3:i64 (ji (0:i64 - (jm_getHeight_0 this)))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL11ExtImage__new_3 i64 i64 i64 -> i64
fn OpenGLESGL11ExtImage__new_3 (p_image p_bitmapFactory p_textureFactory)
    returning i64
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    (OpenGLESGL11ExtImage__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGL11ExtImage) (deref jsize_OpenGLESGL11ExtImage))
    (OpenGLESGL11ExtImage__init_3 (deref this) p_image p_bitmapFactory p_textureFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGL11ExtImage__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn OpenGLESGL11ExtImage__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    loop ()
        (jm_putF_3__hSOS (OpenGLESGL11ExtImage__uget_logUtil this) (jgetf_START (OpenGLESGL11ExtImage__uget_commonStrings this)) this (jr_str "onResize"))
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLESGL11ExtImage__uset_a this (ji ((jm_getLastHeight_0 (DisplayInfoSingleton__s_getInstance_0)) - (jm_getHeight_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (OpenGLESGL11ExtImage__uget_logUtil this) (jgetf_EXCEPTION (OpenGLESGL11ExtImage__uget_commonStrings this)) this (jr_str "onResize") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL11ExtImage__m_set_1__pO__xGL i64 i64 -> i64
fn OpenGLESGL11ExtImage__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (jm_onDisplayChangeEvent_1__hU this (jgetf_displayChangeEvent (DisplayInfoSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gl11 : i64 = (deref l_gl)
    if (jt (OpenGLESImage__m_initTexture_1__hO__xGL11 this (deref l_gl11)))
        (jm_load_6__hOIIOIZ (OpenGLESGL11ExtImage__uget_textureFactory this) (deref l_gl11) (GL10__sget_GL_TEXTURE_2D) 0:i64 this 0:i64 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_glTexParameteriv_4__hIIAI (deref l_gl11) (GL10__sget_GL_TEXTURE_2D) (GL11Ext__sget_GL_TEXTURE_CROP_RECT_OES) (OpenGLESGL11ExtImage__uget_rectangle this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_glDisable_1__hI (deref l_gl11) (GL10__sget_GL_TEXTURE_2D))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_logError_2__hOO (OpenGLLogUtil__s_getInstance_0) (deref l_gl11) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OpenGLESGL11ExtImage__m_draw_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL11ExtImage__m_draw_4__pOIII__xGL10_int_int_int (this p_gl p_x p_y p_z)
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
    (jm_glEnable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glBindTexture_2__hII (deref l_gl) (GL10__sget_GL_TEXTURE_2D) (jgetf_textureID (OpenGLESGL11ExtImage__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gl11Ext : i64 = (deref l_gl)
    (jm_glDrawTexfOES_5__hDDDDD (deref l_gl11Ext) (jd2f (jl2d (deref l_x))) (jd2f (jl2d (ji ((OpenGLESGL11ExtImage__uget_a this) - (deref l_y))))) (jd2f (jl2d (deref l_z))) (jd2f (jl2d (jm_getWidth_0 this))) (jd2f (jl2d (jm_getHeight_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

