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
# jclass UniformTextureOpenGLProcessor extends OpenGLObject3dProcessor
global UniformTextureOpenGLProcessor__sinit = 0:i64
# jsig UniformTextureOpenGLProcessor__clinit -> i64
fn UniformTextureOpenGLProcessor__clinit ()
    returning i64
    if ((deref UniformTextureOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    UniformTextureOpenGLProcessor__sinit = 1:i64
    (OpenGLObject3dProcessor__clinit)
    return 0:i64
# jsig UniformTextureOpenGLProcessor__initFields i64 -> i64
fn UniformTextureOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UniformTextureOpenGLProcessor__init_2 i64 i64 i64 -> i64
fn UniformTextureOpenGLProcessor__init_2 (this p_shaderComposite p_handleIndex)
    returning i64
    let this = (jI this)
    let p_shaderComposite = (jI p_shaderComposite)
    let p_handleIndex = (jI p_handleIndex)
    local l_shaderComposite : i64 = p_shaderComposite
    local l_handleIndex : i64 = p_handleIndex
    (OpenGLObject3dProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniformTextureOpenGLProcessor__initFields this)
    return 0:i64
# jsig UniformTextureOpenGLProcessor__new_2 i64 i64 -> i64
fn UniformTextureOpenGLProcessor__new_2 (p_shaderComposite p_handleIndex)
    returning i64
    let p_shaderComposite = (jI p_shaderComposite)
    let p_handleIndex = (jI p_handleIndex)
    (UniformTextureOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_UniformTextureOpenGLProcessor) (deref jsize_UniformTextureOpenGLProcessor))
    (UniformTextureOpenGLProcessor__init_2 (deref this) p_shaderComposite p_handleIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UniformTextureOpenGLProcessor__m_process_3__pOOI__xGL10_Any_int i64 i64 i64 i64 -> i64
fn UniformTextureOpenGLProcessor__m_process_3__pOOI__xGL10_Any_int (this p_gl p_unused p_index)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_unused = (jI p_unused)
    let p_index = (jI p_index)
    local l_gl : i64 = p_gl
    local l_unused : i64 = p_unused
    local l_index : i64 = p_index
    return 0:i64

