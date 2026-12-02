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
# jclass SimpleShaderInitializer extends ShaderInitializer
global SimpleShaderInitializer__sinit = 0:i64
global SimpleShaderInitializer__sv_instanceC = 0:i64
# jsig SimpleShaderInitializer__sget_instanceC -> i64
fn SimpleShaderInitializer__sget_instanceC ()
    returning i64
    (SimpleShaderInitializer__clinit)
    return (deref SimpleShaderInitializer__sv_instanceC)
# jsig SimpleShaderInitializer__sset_instanceC i64 -> i64
fn SimpleShaderInitializer__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (SimpleShaderInitializer__clinit)
    SimpleShaderInitializer__sv_instanceC = v
    return v
# jsig SimpleShaderInitializer__clinit -> i64
fn SimpleShaderInitializer__clinit ()
    returning i64
    if ((deref SimpleShaderInitializer__sinit) != 0:i64)
        return 0:i64
    SimpleShaderInitializer__sinit = 1:i64
    (ShaderInitializer__clinit)
    SimpleShaderInitializer__sv_instanceC = (SimpleShaderInitializer__new_0)
    return 0:i64
# jsig SimpleShaderInitializer__initFields i64 -> i64
fn SimpleShaderInitializer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleShaderInitializer__init_0 i64 -> i64
fn SimpleShaderInitializer__init_0 (this)
    returning i64
    let this = (jI this)
    (ShaderInitializer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimpleShaderInitializer__initFields this)
# jsig SimpleShaderInitializer__new_0 -> i64
fn SimpleShaderInitializer__new_0 ()
    returning i64
    (SimpleShaderInitializer__clinit)
    local this : i64 = (jnew (deref jcid_SimpleShaderInitializer) (deref jsize_SimpleShaderInitializer))
    (SimpleShaderInitializer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleShaderInitializer__s_getInstance_0 -> i64
fn SimpleShaderInitializer__s_getInstance_0 ()
    returning i64
    (SimpleShaderInitializer__clinit)
    return (SimpleShaderInitializer__sget_instanceC)

