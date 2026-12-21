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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLCapabilities extends Object
# jfield OpenGLCapabilities CUSTOM_GL_SURFACE_VIEW VERSION_1_0 VERSION_1_1 VERSION_2_0 VERSION_3_0 VERSION_3_1 VERSION_3_2 VERSION_HIGHER_THAN_EXISTS glVersion shaderVersion glInstanceVersion maxTextureSize
global OpenGLCapabilities__sinit = 0:i64
global OpenGLCapabilities__sv_instance = 0:i64
# jsig OpenGLCapabilities__sget_instance -> i64
fn OpenGLCapabilities__sget_instance ()
    returning i64
    (OpenGLCapabilities__clinit)
    return (deref OpenGLCapabilities__sv_instance)
# jsig OpenGLCapabilities__sset_instance i64 -> i64
fn OpenGLCapabilities__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLCapabilities__clinit)
    OpenGLCapabilities__sv_instance = v
    return v
# jsig OpenGLCapabilities__clinit -> i64
fn OpenGLCapabilities__clinit ()
    returning i64
    if ((deref OpenGLCapabilities__sinit) != 0:i64)
        return 0:i64
    OpenGLCapabilities__sinit = 1:i64
    (Object__clinit)
    OpenGLCapabilities__sv_instance = (OpenGLCapabilities__new_0)
    return 0:i64
# jsig OpenGLCapabilities__initFields i64 -> i64
fn OpenGLCapabilities__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLCapabilities__uset_CUSTOM_GL_SURFACE_VIEW this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_1_0 this (jr_str "1.0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_1_1 this (jr_str "1.1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_2_0 this (jr_str "2.0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_3_0 this (jr_str "3.0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_3_1 this (jr_str "3.1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_3_2 this (jr_str "3.2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_HIGHER_THAN_EXISTS this (jr_str "999.999"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glVersion this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_shaderVersion this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glInstanceVersion this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_maxTextureSize this 64:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLCapabilities__s_getInstance_0 -> i64
fn OpenGLCapabilities__s_getInstance_0 ()
    returning i64
    (OpenGLCapabilities__clinit)
    return (OpenGLCapabilities__sget_instance)
# jsig OpenGLCapabilities__init_0 i64 -> i64
fn OpenGLCapabilities__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__initFields this)
    return 0:i64
# jsig OpenGLCapabilities__new_0 -> i64
fn OpenGLCapabilities__new_0 ()
    returning i64
    (OpenGLCapabilities__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLCapabilities) (deref jsize_OpenGLCapabilities))
    (OpenGLCapabilities__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLCapabilities__m_isInitialized_0 i64 -> i64
fn OpenGLCapabilities__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig OpenGLCapabilities__m_initCapabilities_1__pO__xAny i64 i64 -> i64
fn OpenGLCapabilities__m_initCapabilities_1__pO__xAny (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig OpenGLCapabilities__m_isGlExtensionDrawTexture_0 i64 -> i64
fn OpenGLCapabilities__m_isGlExtensionDrawTexture_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLCapabilities__m_getGlVersion_0 i64 -> i64
fn OpenGLCapabilities__m_getGlVersion_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLCapabilities__uget_glVersion this)
# jsig OpenGLCapabilities__m_isVertexBufferObjectSupport_0 i64 -> i64
fn OpenGLCapabilities__m_isVertexBufferObjectSupport_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLCapabilities__m_isTextureSizeValid_1__pI i64 i64 -> i64
fn OpenGLCapabilities__m_isTextureSizeValid_1__pI (this p_widthAndHeight)
    returning i64
    let this = (jI this)
    let p_widthAndHeight = (jI p_widthAndHeight)
    local l_widthAndHeight : i64 = p_widthAndHeight
    return 1:i64

