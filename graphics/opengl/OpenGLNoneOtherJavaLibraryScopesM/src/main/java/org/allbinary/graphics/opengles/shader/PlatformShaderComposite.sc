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
# jclass PlatformShaderComposite extends ShaderComposite
global PlatformShaderComposite__sinit = 0:i64
# jsig PlatformShaderComposite__clinit -> i64
fn PlatformShaderComposite__clinit ()
    returning i64
    if ((deref PlatformShaderComposite__sinit) != 0:i64)
        return 0:i64
    PlatformShaderComposite__sinit = 1:i64
    (ShaderComposite__clinit)
    return 0:i64
# jsig PlatformShaderComposite__initFields i64 -> i64
fn PlatformShaderComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlatformShaderComposite__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformShaderComposite__init_7 (this p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor)
    returning i64
    let this = (jI this)
    let p_requiresOpenGLVersion = (jI p_requiresOpenGLVersion)
    let p_shaderArray = (jI p_shaderArray)
    let p_compositeShaderUpdater = (jI p_compositeShaderUpdater)
    let p_shaderInitializer = (jI p_shaderInitializer)
    let p_modelViewProjection = (jI p_modelViewProjection)
    let p_colorOpenGLProcessor = (jI p_colorOpenGLProcessor)
    let p_vertexOpenGLProcessor = (jI p_vertexOpenGLProcessor)
    local l_requiresOpenGLVersion : i64 = p_requiresOpenGLVersion
    local l_shaderArray : i64 = p_shaderArray
    local l_compositeShaderUpdater : i64 = p_compositeShaderUpdater
    local l_shaderInitializer : i64 = p_shaderInitializer
    local l_modelViewProjection : i64 = p_modelViewProjection
    local l_colorOpenGLProcessor : i64 = p_colorOpenGLProcessor
    local l_vertexOpenGLProcessor : i64 = p_vertexOpenGLProcessor
    (ShaderComposite__init_8 this (deref l_requiresOpenGLVersion) (deref l_shaderArray) (deref l_compositeShaderUpdater) (deref l_shaderInitializer) (deref l_modelViewProjection) (deref l_colorOpenGLProcessor) (deref l_vertexOpenGLProcessor) (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlatformShaderComposite__initFields this)
    return 0:i64
# jsig PlatformShaderComposite__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformShaderComposite__new_7 (p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor)
    returning i64
    let p_requiresOpenGLVersion = (jI p_requiresOpenGLVersion)
    let p_shaderArray = (jI p_shaderArray)
    let p_compositeShaderUpdater = (jI p_compositeShaderUpdater)
    let p_shaderInitializer = (jI p_shaderInitializer)
    let p_modelViewProjection = (jI p_modelViewProjection)
    let p_colorOpenGLProcessor = (jI p_colorOpenGLProcessor)
    let p_vertexOpenGLProcessor = (jI p_vertexOpenGLProcessor)
    (PlatformShaderComposite__clinit)
    local this : i64 = (jnew (deref jcid_PlatformShaderComposite) (deref jsize_PlatformShaderComposite))
    (PlatformShaderComposite__init_7 (deref this) p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

