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
# jclass AppRendererShaderUpdaterFactory extends ShaderUpdater
# jfield AppRendererShaderUpdaterFactory NULL_SHADER_COMPOSITE_ARRAY shaderCompositeArray shaderOpenGLProcessorArray
global AppRendererShaderUpdaterFactory__sinit = 0:i64
global AppRendererShaderUpdaterFactory__sv_instanceC = 0:i64
# jsig AppRendererShaderUpdaterFactory__sget_instanceC -> i64
fn AppRendererShaderUpdaterFactory__sget_instanceC ()
    returning i64
    (AppRendererShaderUpdaterFactory__clinit)
    return (deref AppRendererShaderUpdaterFactory__sv_instanceC)
# jsig AppRendererShaderUpdaterFactory__sset_instanceC i64 -> i64
fn AppRendererShaderUpdaterFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (AppRendererShaderUpdaterFactory__clinit)
    AppRendererShaderUpdaterFactory__sv_instanceC = v
    return v
# jsig AppRendererShaderUpdaterFactory__clinit -> i64
fn AppRendererShaderUpdaterFactory__clinit ()
    returning i64
    if ((deref AppRendererShaderUpdaterFactory__sinit) != 0:i64)
        return 0:i64
    AppRendererShaderUpdaterFactory__sinit = 1:i64
    (ShaderUpdater__clinit)
    AppRendererShaderUpdaterFactory__sv_instanceC = (AppRendererShaderUpdaterFactory__new_0)
    return 0:i64
# jsig AppRendererShaderUpdaterFactory__initFields i64 -> i64
fn AppRendererShaderUpdaterFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AppRendererShaderUpdaterFactory__uset_NULL_SHADER_COMPOSITE_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AppRendererShaderUpdaterFactory__uset_shaderCompositeArray this (AppRendererShaderUpdaterFactory__uget_NULL_SHADER_COMPOSITE_ARRAY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AppRendererShaderUpdaterFactory__uset_shaderOpenGLProcessorArray this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AppRendererShaderUpdaterFactory__init_0 i64 -> i64
fn AppRendererShaderUpdaterFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (ShaderUpdater__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AppRendererShaderUpdaterFactory__initFields this)
# jsig AppRendererShaderUpdaterFactory__new_0 -> i64
fn AppRendererShaderUpdaterFactory__new_0 ()
    returning i64
    (AppRendererShaderUpdaterFactory__clinit)
    local this : i64 = (jnew (deref jcid_AppRendererShaderUpdaterFactory) (deref jsize_AppRendererShaderUpdaterFactory))
    (AppRendererShaderUpdaterFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AppRendererShaderUpdaterFactory__s_getInstance_0 -> i64
fn AppRendererShaderUpdaterFactory__s_getInstance_0 ()
    returning i64
    (AppRendererShaderUpdaterFactory__clinit)
    return (AppRendererShaderUpdaterFactory__sget_instanceC)
# jsig AppRendererShaderUpdaterFactory__m_getTestShaders_0 i64 -> i64
fn AppRendererShaderUpdaterFactory__m_getTestShaders_0 (this)
    returning i64
    let this = (jI this)
    return (AppRendererShaderUpdaterFactory__uget_shaderOpenGLProcessorArray this)
# jsig AppRendererShaderUpdaterFactory__m_setShaderComposite_1__pO__xAny i64 i64 -> i64
fn AppRendererShaderUpdaterFactory__m_setShaderComposite_1__pO__xAny (this p_object3d)
    returning i64
    let this = (jI this)
    let p_object3d = (jI p_object3d)
    local l_object3d : i64 = p_object3d
    return 0:i64

