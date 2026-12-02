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
# jclass SimpleCompositeShaderUpdater extends CompositeShaderUpdater
global SimpleCompositeShaderUpdater__sinit = 0:i64
# jsig SimpleCompositeShaderUpdater__clinit -> i64
fn SimpleCompositeShaderUpdater__clinit ()
    returning i64
    if ((deref SimpleCompositeShaderUpdater__sinit) != 0:i64)
        return 0:i64
    SimpleCompositeShaderUpdater__sinit = 1:i64
    (CompositeShaderUpdater__clinit)
    return 0:i64
# jsig SimpleCompositeShaderUpdater__initFields i64 -> i64
fn SimpleCompositeShaderUpdater__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleCompositeShaderUpdater__init_4 i64 i64 i64 i64 i64 -> i64
fn SimpleCompositeShaderUpdater__init_4 (this p_uniformBlockArray p_uniformArray p_attributeArray p_attributeHandleArray)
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
    (CompositeShaderUpdater__init_4 this (deref l_uniformBlockArray) (deref l_uniformArray) (deref l_attributeArray) (deref l_attributeHandleArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleCompositeShaderUpdater__initFields this)
    return 0:i64
# jsig SimpleCompositeShaderUpdater__new_4 i64 i64 i64 i64 -> i64
fn SimpleCompositeShaderUpdater__new_4 (p_uniformBlockArray p_uniformArray p_attributeArray p_attributeHandleArray)
    returning i64
    let p_uniformBlockArray = (jI p_uniformBlockArray)
    let p_uniformArray = (jI p_uniformArray)
    let p_attributeArray = (jI p_attributeArray)
    let p_attributeHandleArray = (jI p_attributeHandleArray)
    (SimpleCompositeShaderUpdater__clinit)
    local this : i64 = (jnew (deref jcid_SimpleCompositeShaderUpdater) (deref jsize_SimpleCompositeShaderUpdater))
    (SimpleCompositeShaderUpdater__init_4 (deref this) p_uniformBlockArray p_uniformArray p_attributeArray p_attributeHandleArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

