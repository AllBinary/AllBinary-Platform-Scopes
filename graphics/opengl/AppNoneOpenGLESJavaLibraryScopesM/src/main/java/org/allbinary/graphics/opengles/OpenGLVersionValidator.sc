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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLVersionValidator extends Object
# jfield OpenGLVersionValidator EGL_CONTEXT_CLIENT_VERSION_VALUE
global OpenGLVersionValidator__sinit = 0:i64
global OpenGLVersionValidator__sv_instance = 0:i64
# jsig OpenGLVersionValidator__sget_instance -> i64
fn OpenGLVersionValidator__sget_instance ()
    returning i64
    (OpenGLVersionValidator__clinit)
    return (deref OpenGLVersionValidator__sv_instance)
# jsig OpenGLVersionValidator__sset_instance i64 -> i64
fn OpenGLVersionValidator__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLVersionValidator__clinit)
    OpenGLVersionValidator__sv_instance = v
    return v
# jsig OpenGLVersionValidator__clinit -> i64
fn OpenGLVersionValidator__clinit ()
    returning i64
    if ((deref OpenGLVersionValidator__sinit) != 0:i64)
        return 0:i64
    OpenGLVersionValidator__sinit = 1:i64
    (Object__clinit)
    OpenGLVersionValidator__sv_instance = (OpenGLVersionValidator__new_0)
    return 0:i64
# jsig OpenGLVersionValidator__initFields i64 -> i64
fn OpenGLVersionValidator__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLVersionValidator__uset_EGL_CONTEXT_CLIENT_VERSION_VALUE this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLVersionValidator__init_0 i64 -> i64
fn OpenGLVersionValidator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLVersionValidator__initFields this)
# jsig OpenGLVersionValidator__new_0 -> i64
fn OpenGLVersionValidator__new_0 ()
    returning i64
    (OpenGLVersionValidator__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLVersionValidator) (deref jsize_OpenGLVersionValidator))
    (OpenGLVersionValidator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLVersionValidator__s_getInstance_0 -> i64
fn OpenGLVersionValidator__s_getInstance_0 ()
    returning i64
    (OpenGLVersionValidator__clinit)
    return (OpenGLVersionValidator__sget_instance)
# jsig OpenGLVersionValidator__m_isGL31OrHigher_0 i64 -> i64
fn OpenGLVersionValidator__m_isGL31OrHigher_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLVersionValidator__m_isAvailable_1__pS i64 i64 -> i64
fn OpenGLVersionValidator__m_isAvailable_1__pS (this p_glVersionRequired)
    returning i64
    let this = (jI this)
    let p_glVersionRequired = (jI p_glVersionRequired)
    local l_glVersionRequired : i64 = p_glVersionRequired
    return 0:i64
# jsig OpenGLVersionValidator__m_setShaderComposite_2__pOO__xShaderComposite_Any i64 i64 i64 -> i64
fn OpenGLVersionValidator__m_setShaderComposite_2__pOO__xShaderComposite_Any (this p_shaderComposite p_anyType)
    returning i64
    let this = (jI this)
    let p_shaderComposite = (jI p_shaderComposite)
    let p_anyType = (jI p_anyType)
    local l_shaderComposite : i64 = p_shaderComposite
    local l_anyType : i64 = p_anyType
    return 0:i64

