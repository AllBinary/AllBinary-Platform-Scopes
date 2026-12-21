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
# jclass CompositeShaderUpdater extends ShaderUpdater
# jfield CompositeShaderUpdater commonSeps shaderStrings uniformBlockHandleArray uniformBlockArray uniformHandleArray uniformArray attributeHandleArray attributeArray
global CompositeShaderUpdater__sinit = 0:i64
global CompositeShaderUpdater__sv_instanceC = 0:i64
# jsig CompositeShaderUpdater__sget_instanceC -> i64
fn CompositeShaderUpdater__sget_instanceC ()
    returning i64
    (CompositeShaderUpdater__clinit)
    return (deref CompositeShaderUpdater__sv_instanceC)
# jsig CompositeShaderUpdater__sset_instanceC i64 -> i64
fn CompositeShaderUpdater__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (CompositeShaderUpdater__clinit)
    CompositeShaderUpdater__sv_instanceC = v
    return v
# jsig CompositeShaderUpdater__clinit -> i64
fn CompositeShaderUpdater__clinit ()
    returning i64
    if ((deref CompositeShaderUpdater__sinit) != 0:i64)
        return 0:i64
    CompositeShaderUpdater__sinit = 1:i64
    (ShaderUpdater__clinit)
    CompositeShaderUpdater__sv_instanceC = (CompositeShaderUpdater__new_4 (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)) (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)) (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)) (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    return 0:i64
# jsig CompositeShaderUpdater__initFields i64 -> i64
fn CompositeShaderUpdater__initFields (this)
    returning i64
    let this = (jI this)
    (CompositeShaderUpdater__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeShaderUpdater__uset_shaderStrings this (ShaderStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeShaderUpdater__s_getInstance_0 -> i64
fn CompositeShaderUpdater__s_getInstance_0 ()
    returning i64
    (CompositeShaderUpdater__clinit)
    return (CompositeShaderUpdater__sget_instanceC)
# jsig CompositeShaderUpdater__init_4 i64 i64 i64 i64 i64 -> i64
fn CompositeShaderUpdater__init_4 (this p_uniformBlockArray p_uniformArray p_attributeArray p_attributeHandleArray)
    returning i64
    let this = (jI this)
    let p_uniformBlockArray = (jI p_uniformBlockArray)
    let p_uniformArray = (jI p_uniformArray)
    let p_attributeArray = (jI p_attributeArray)
    let p_attributeHandleArray = (jI p_attributeHandleArray)
    local l_uniformBlockArray : i64 = p_uniformBlockArray
    local l_uniformArray : i64 = p_uniformArray
    local l_attributeArray : i64 = p_attributeArray
    local l_attributeHandleArray : i64 = p_attributeHandleArray
    (ShaderUpdater__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeShaderUpdater__initFields this)
    (CompositeShaderUpdater__uset_uniformBlockArray this (deref l_uniformBlockArray))
    (CompositeShaderUpdater__uset_uniformBlockHandleArray this (jr_newArray (jr_alen (CompositeShaderUpdater__uget_uniformBlockArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeShaderUpdater__uset_uniformArray this (deref l_uniformArray))
    (CompositeShaderUpdater__uset_uniformHandleArray this (jr_newArray (jr_alen (CompositeShaderUpdater__uget_uniformArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeShaderUpdater__uset_attributeArray this (deref l_attributeArray))
    (CompositeShaderUpdater__uset_attributeHandleArray this (deref l_attributeHandleArray))
    return 0:i64
# jsig CompositeShaderUpdater__new_4 i64 i64 i64 i64 -> i64
fn CompositeShaderUpdater__new_4 (p_uniformBlockArray p_uniformArray p_attributeArray p_attributeHandleArray)
    returning i64
    let p_uniformBlockArray = (jI p_uniformBlockArray)
    let p_uniformArray = (jI p_uniformArray)
    let p_attributeArray = (jI p_attributeArray)
    let p_attributeHandleArray = (jI p_attributeHandleArray)
    (CompositeShaderUpdater__clinit)
    local this : i64 = (jnew (deref jcid_CompositeShaderUpdater) (deref jsize_CompositeShaderUpdater))
    (CompositeShaderUpdater__init_4 (deref this) p_uniformBlockArray p_uniformArray p_attributeArray p_attributeHandleArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompositeShaderUpdater__m_onSurfaceCreated_3__pOOI__xGL10_EGLConfig_int i64 i64 i64 i64 -> i64
fn CompositeShaderUpdater__m_onSurfaceCreated_3__pOOI__xGL10_EGLConfig_int (this p_gl p_eglConfig p_programHandle)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_eglConfig = (jI p_eglConfig)
    let p_programHandle = (jI p_programHandle)
    local l_gl : i64 = p_gl
    local l_eglConfig : i64 = p_eglConfig
    local l_programHandle : i64 = p_programHandle
    return 0:i64
# jsig CompositeShaderUpdater__m_onSurfaceDestroyed_1__pO__xGL10 i64 i64 -> i64
fn CompositeShaderUpdater__m_onSurfaceDestroyed_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64

