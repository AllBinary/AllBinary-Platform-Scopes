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
# jclass NullShaderComposite extends ShaderComposite
global NullShaderComposite__sinit = 0:i64
global NullShaderComposite__sv_instance = 0:i64
# jsig NullShaderComposite__sget_instance -> i64
fn NullShaderComposite__sget_instance ()
    returning i64
    (NullShaderComposite__clinit)
    return (deref NullShaderComposite__sv_instance)
# jsig NullShaderComposite__sset_instance i64 -> i64
fn NullShaderComposite__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullShaderComposite__clinit)
    NullShaderComposite__sv_instance = v
    return v
# jsig NullShaderComposite__clinit -> i64
fn NullShaderComposite__clinit ()
    returning i64
    if ((deref NullShaderComposite__sinit) != 0:i64)
        return 0:i64
    NullShaderComposite__sinit = 1:i64
    (ShaderComposite__clinit)
    NullShaderComposite__sv_instance = (NullShaderComposite_1__new_9 0:i64 (jgetf_VERSION_2_0 (OpenGLCapabilities__s_getInstance_0)) (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (Shader__new_0)) (jr_aput ja1 1:i64 (Shader__new_0)) ja1) (CompositeShaderUpdater__s_getInstance_0) (ShaderInitializer__s_getInstance_0) (ModelViewProjection__s_getInstance_0) (NullOpenGLProcessorFactory__s_getInstance_0) (NullOpenGLProcessorFactory__s_getInstance_0) (NullOpenGLProcessorFactory__s_getInstance_0))
    return 0:i64
# jsig NullShaderComposite__initFields i64 -> i64
fn NullShaderComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullShaderComposite__s_getInstance_0 -> i64
fn NullShaderComposite__s_getInstance_0 ()
    returning i64
    (NullShaderComposite__clinit)
    return (NullShaderComposite__sget_instance)
# jsig NullShaderComposite__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullShaderComposite__init_8 (this p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor)
    returning i64
    let this = (jI this)
    let p_requiresOpenGLVersion = (jI p_requiresOpenGLVersion)
    let p_shaderArray = (jI p_shaderArray)
    let p_compositeShaderUpdater = (jI p_compositeShaderUpdater)
    let p_shaderInitializer = (jI p_shaderInitializer)
    let p_modelViewProjection = (jI p_modelViewProjection)
    let p_colorOpenGLProcessor = (jI p_colorOpenGLProcessor)
    let p_vertexOpenGLProcessor = (jI p_vertexOpenGLProcessor)
    let p_disableProgramShaderOpenGLProcessor = (jI p_disableProgramShaderOpenGLProcessor)
    local l_requiresOpenGLVersion : i64 = p_requiresOpenGLVersion
    local l_shaderArray : i64 = p_shaderArray
    local l_compositeShaderUpdater : i64 = p_compositeShaderUpdater
    local l_shaderInitializer : i64 = p_shaderInitializer
    local l_modelViewProjection : i64 = p_modelViewProjection
    local l_colorOpenGLProcessor : i64 = p_colorOpenGLProcessor
    local l_vertexOpenGLProcessor : i64 = p_vertexOpenGLProcessor
    local l_disableProgramShaderOpenGLProcessor : i64 = p_disableProgramShaderOpenGLProcessor
    (ShaderComposite__init_8 this (deref l_requiresOpenGLVersion) (deref l_shaderArray) (deref l_compositeShaderUpdater) (deref l_shaderInitializer) (deref l_modelViewProjection) (deref l_colorOpenGLProcessor) (deref l_vertexOpenGLProcessor) (deref l_disableProgramShaderOpenGLProcessor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullShaderComposite__initFields this)
    (NullShaderComposite__uset_useProgramShaderOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullShaderComposite__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullShaderComposite__new_8 (p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor)
    returning i64
    let p_requiresOpenGLVersion = (jI p_requiresOpenGLVersion)
    let p_shaderArray = (jI p_shaderArray)
    let p_compositeShaderUpdater = (jI p_compositeShaderUpdater)
    let p_shaderInitializer = (jI p_shaderInitializer)
    let p_modelViewProjection = (jI p_modelViewProjection)
    let p_colorOpenGLProcessor = (jI p_colorOpenGLProcessor)
    let p_vertexOpenGLProcessor = (jI p_vertexOpenGLProcessor)
    let p_disableProgramShaderOpenGLProcessor = (jI p_disableProgramShaderOpenGLProcessor)
    (NullShaderComposite__clinit)
    local this : i64 = (jnew (deref jcid_NullShaderComposite) (deref jsize_NullShaderComposite))
    (NullShaderComposite__init_8 (deref this) p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jclass NullShaderComposite_1 extends NullShaderComposite
# jfield NullShaderComposite_1 jouter
# jouter NullShaderComposite_1 NullShaderComposite
# jsig NullShaderComposite_1__clinit -> i64
fn NullShaderComposite_1__clinit ()
    returning i64
    return 0:i64
# jsig NullShaderComposite_1__initFields i64 -> i64
fn NullShaderComposite_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullShaderComposite_1__new_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NullShaderComposite_1__new_9 (p_jouter a1 a2 a3 a4 a5 a6 a7 a8)
    returning i64
    let p_jouter = (jI p_jouter)
    let a1 = (jI a1)
    let a2 = (jI a2)
    let a3 = (jI a3)
    let a4 = (jI a4)
    let a5 = (jI a5)
    let a6 = (jI a6)
    let a7 = (jI a7)
    let a8 = (jI a8)
    local this : i64 = (jnew (deref jcid_NullShaderComposite_1) (deref jsize_NullShaderComposite_1))
    (NullShaderComposite_1__uset_jouter (deref this) p_jouter)
    (NullShaderComposite__init_8 (deref this) a1 a2 a3 a4 a5 a6 a7 a8)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullShaderComposite_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullShaderComposite_1__m_init_1__pO__xGL10 i64 i64 -> i64
fn NullShaderComposite_1__m_init_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64

