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
# jclass ShaderComposite extends Object
# jfield ShaderComposite disableProgramShaderOpenGLProcessor requiresOpenGLVersion shaderArray shaderInitializer compositeShaderUpdater modelViewProjection colorOpenGLProcessor vertexOpenGLProcessor useProgramShaderOpenGLProcessor shaderMatrixOpenGLProcessor colorEnableVertexAttribArrayOpenGLProcessor normalEnableVertexAttribArrayOpenGLProcessor vertexEnableVertexAttribArrayOpenGLProcessor textureEnableVertexAttribArrayOpenGLProcessor colorDisableVertexAttribArrayOpenGLProcessor normalDisableVertexAttribArrayOpenGLProcessor vertexDisableVertexAttribArrayOpenGLProcessor textureDisableVertexAttribArrayOpenGLProcessor uniformLightPositionOpenGLProcessor uniformLightColorOpenGLProcessor uniformCameraPositionOpenGLProcessor uniformTextureUnitOpenGLProcessor programHandle
global ShaderComposite__sinit = 0:i64
# jsig ShaderComposite__clinit -> i64
fn ShaderComposite__clinit ()
    returning i64
    if ((deref ShaderComposite__sinit) != 0:i64)
        return 0:i64
    ShaderComposite__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ShaderComposite__initFields i64 -> i64
fn ShaderComposite__initFields (this)
    returning i64
    let this = (jI this)
    (ShaderComposite__uset_useProgramShaderOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_shaderMatrixOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_colorEnableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_normalEnableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_vertexEnableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_textureEnableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_colorDisableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_normalDisableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_vertexDisableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_textureDisableVertexAttribArrayOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_uniformLightPositionOpenGLProcessor this (NullOpenGLTextureProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_uniformLightColorOpenGLProcessor this (NullOpenGLTextureProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_uniformCameraPositionOpenGLProcessor this (NullOpenGLTextureProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__uset_uniformTextureUnitOpenGLProcessor this (NullOpenGLTextureProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShaderComposite__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ShaderComposite__init_8 (this p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor)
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
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShaderComposite__initFields this)
    (ShaderComposite__uset_requiresOpenGLVersion this (deref l_requiresOpenGLVersion))
    (ShaderComposite__uset_shaderArray this (deref l_shaderArray))
    (ShaderComposite__uset_shaderInitializer this (deref l_shaderInitializer))
    (ShaderComposite__uset_compositeShaderUpdater this (deref l_compositeShaderUpdater))
    (ShaderComposite__uset_modelViewProjection this (deref l_modelViewProjection))
    (ShaderComposite__uset_colorOpenGLProcessor this (deref l_colorOpenGLProcessor))
    (ShaderComposite__uset_vertexOpenGLProcessor this (deref l_vertexOpenGLProcessor))
    (ShaderComposite__uset_disableProgramShaderOpenGLProcessor this (deref l_disableProgramShaderOpenGLProcessor))
    return 0:i64
# jsig ShaderComposite__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ShaderComposite__new_8 (p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor)
    returning i64
    let p_requiresOpenGLVersion = (jI p_requiresOpenGLVersion)
    let p_shaderArray = (jI p_shaderArray)
    let p_compositeShaderUpdater = (jI p_compositeShaderUpdater)
    let p_shaderInitializer = (jI p_shaderInitializer)
    let p_modelViewProjection = (jI p_modelViewProjection)
    let p_colorOpenGLProcessor = (jI p_colorOpenGLProcessor)
    let p_vertexOpenGLProcessor = (jI p_vertexOpenGLProcessor)
    let p_disableProgramShaderOpenGLProcessor = (jI p_disableProgramShaderOpenGLProcessor)
    (ShaderComposite__clinit)
    local this : i64 = (jnew (deref jcid_ShaderComposite) (deref jsize_ShaderComposite))
    (ShaderComposite__init_8 (deref this) p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShaderComposite__m_init_1__pO__xGL10 i64 i64 -> i64
fn ShaderComposite__m_init_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (ShaderComposite__uset_programHandle this (jm_init_3__hOAU (ShaderComposite__uget_shaderInitializer this) (deref l_gl) (ShaderComposite__uget_shaderArray this) (jgetf_attributeArray (ShaderComposite__uget_compositeShaderUpdater this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

