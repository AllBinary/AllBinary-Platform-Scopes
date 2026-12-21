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
# jclass UniformLightColorOpenGLProcessor extends OpenGLObject3dProcessor
global UniformLightColorOpenGLProcessor__sinit = 0:i64
# jsig UniformLightColorOpenGLProcessor__clinit -> i64
fn UniformLightColorOpenGLProcessor__clinit ()
    returning i64
    if ((deref UniformLightColorOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    UniformLightColorOpenGLProcessor__sinit = 1:i64
    (OpenGLObject3dProcessor__clinit)
    return 0:i64
# jsig UniformLightColorOpenGLProcessor__initFields i64 -> i64
fn UniformLightColorOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UniformLightColorOpenGLProcessor__init_2 i64 i64 i64 -> i64
fn UniformLightColorOpenGLProcessor__init_2 (this p_shaderComposite p_handleIndex)
    returning i64
    let this = (jI this)
    let p_shaderComposite = (jI p_shaderComposite)
    let p_handleIndex = (jI p_handleIndex)
    local l_shaderComposite : i64 = p_shaderComposite
    local l_handleIndex : i64 = p_handleIndex
    (OpenGLObject3dProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniformLightColorOpenGLProcessor__initFields this)
    return 0:i64
# jsig UniformLightColorOpenGLProcessor__new_2 i64 i64 -> i64
fn UniformLightColorOpenGLProcessor__new_2 (p_shaderComposite p_handleIndex)
    returning i64
    let p_shaderComposite = (jI p_shaderComposite)
    let p_handleIndex = (jI p_handleIndex)
    (UniformLightColorOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_UniformLightColorOpenGLProcessor) (deref jsize_UniformLightColorOpenGLProcessor))
    (UniformLightColorOpenGLProcessor__init_2 (deref this) p_shaderComposite p_handleIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UniformLightColorOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn UniformLightColorOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_unused)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_unused = (jI p_unused)
    local l_gl : i64 = p_gl
    local l_unused : i64 = p_unused
    return 0:i64

