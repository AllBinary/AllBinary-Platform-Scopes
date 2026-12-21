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
# jclass UniformLightPositionOpenGLProcessor extends OpenGLObject3dProcessor
global UniformLightPositionOpenGLProcessor__sinit = 0:i64
# jsig UniformLightPositionOpenGLProcessor__clinit -> i64
fn UniformLightPositionOpenGLProcessor__clinit ()
    returning i64
    if ((deref UniformLightPositionOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    UniformLightPositionOpenGLProcessor__sinit = 1:i64
    (OpenGLObject3dProcessor__clinit)
    return 0:i64
# jsig UniformLightPositionOpenGLProcessor__initFields i64 -> i64
fn UniformLightPositionOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UniformLightPositionOpenGLProcessor__init_2 i64 i64 i64 -> i64
fn UniformLightPositionOpenGLProcessor__init_2 (this p_shaderComposite p_handleIndex)
    returning i64
    let this = (jI this)
    let p_shaderComposite = (jI p_shaderComposite)
    let p_handleIndex = (jI p_handleIndex)
    local l_shaderComposite : i64 = p_shaderComposite
    local l_handleIndex : i64 = p_handleIndex
    (OpenGLObject3dProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniformLightPositionOpenGLProcessor__initFields this)
    return 0:i64
# jsig UniformLightPositionOpenGLProcessor__new_2 i64 i64 -> i64
fn UniformLightPositionOpenGLProcessor__new_2 (p_shaderComposite p_handleIndex)
    returning i64
    let p_shaderComposite = (jI p_shaderComposite)
    let p_handleIndex = (jI p_handleIndex)
    (UniformLightPositionOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_UniformLightPositionOpenGLProcessor) (deref jsize_UniformLightPositionOpenGLProcessor))
    (UniformLightPositionOpenGLProcessor__init_2 (deref this) p_shaderComposite p_handleIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UniformLightPositionOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn UniformLightPositionOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_unused)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_unused = (jI p_unused)
    local l_gl : i64 = p_gl
    local l_unused : i64 = p_unused
    return 0:i64

