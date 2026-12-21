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
# jpackage org.allbinary.graphics.opengles.shader
# jclass ShaderUpdater extends Object
# jfield ShaderUpdater commonStrings rendererStrings
global ShaderUpdater__sinit = 0:i64
global ShaderUpdater__sv_instance = 0:i64
# jsig ShaderUpdater__sget_instance -> i64
fn ShaderUpdater__sget_instance ()
    returning i64
    (ShaderUpdater__clinit)
    return (deref ShaderUpdater__sv_instance)
# jsig ShaderUpdater__sset_instance i64 -> i64
fn ShaderUpdater__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShaderUpdater__clinit)
    ShaderUpdater__sv_instance = v
    return v
# jsig ShaderUpdater__clinit -> i64
fn ShaderUpdater__clinit ()
    returning i64
    if ((deref ShaderUpdater__sinit) != 0:i64)
        return 0:i64
    ShaderUpdater__sinit = 1:i64
    (Object__clinit)
    ShaderUpdater__sv_instance = (ShaderUpdater__new_0)
    return 0:i64
# jsig ShaderUpdater__initFields i64 -> i64
fn ShaderUpdater__initFields (this)
    returning i64
    let this = (jI this)
    (ShaderUpdater__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderUpdater__uset_rendererStrings this (RendererStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShaderUpdater__init_0 i64 -> i64
fn ShaderUpdater__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShaderUpdater__initFields this)
# jsig ShaderUpdater__new_0 -> i64
fn ShaderUpdater__new_0 ()
    returning i64
    (ShaderUpdater__clinit)
    local this : i64 = (jnew (deref jcid_ShaderUpdater) (deref jsize_ShaderUpdater))
    (ShaderUpdater__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderUpdater__s_getInstance_0 -> i64
fn ShaderUpdater__s_getInstance_0 ()
    returning i64
    (ShaderUpdater__clinit)
    return (ShaderUpdater__sget_instance)
# jsig ShaderUpdater__m_onSurfaceCreated_2__pOO__xGL10_EGLConfig i64 i64 i64 -> i64
fn ShaderUpdater__m_onSurfaceCreated_2__pOO__xGL10_EGLConfig (this p_gl p_eglConfig)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_eglConfig = (jI p_eglConfig)
    local l_gl : i64 = p_gl
    local l_eglConfig : i64 = p_eglConfig
    return 0:i64

