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
# jclass LoadedShaderManager extends Object
global LoadedShaderManager__sinit = 0:i64
global LoadedShaderManager__sv_instance = 0:i64
# jsig LoadedShaderManager__sget_instance -> i64
fn LoadedShaderManager__sget_instance ()
    returning i64
    (LoadedShaderManager__clinit)
    return (deref LoadedShaderManager__sv_instance)
# jsig LoadedShaderManager__sset_instance i64 -> i64
fn LoadedShaderManager__sset_instance (v)
    returning i64
    let v = (jI v)
    (LoadedShaderManager__clinit)
    LoadedShaderManager__sv_instance = v
    return v
# jsig LoadedShaderManager__clinit -> i64
fn LoadedShaderManager__clinit ()
    returning i64
    if ((deref LoadedShaderManager__sinit) != 0:i64)
        return 0:i64
    LoadedShaderManager__sinit = 1:i64
    (Object__clinit)
    LoadedShaderManager__sv_instance = (ShaderManager__new_2 -1:i64 -1:i64)
    return 0:i64
# jsig LoadedShaderManager__initFields i64 -> i64
fn LoadedShaderManager__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LoadedShaderManager__init_0 i64 -> i64
fn LoadedShaderManager__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LoadedShaderManager__initFields this)
# jsig LoadedShaderManager__new_0 -> i64
fn LoadedShaderManager__new_0 ()
    returning i64
    (LoadedShaderManager__clinit)
    local this : i64 = (jnew (deref jcid_LoadedShaderManager) (deref jsize_LoadedShaderManager))
    (LoadedShaderManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LoadedShaderManager__s_getInstance_0 -> i64
fn LoadedShaderManager__s_getInstance_0 ()
    returning i64
    (LoadedShaderManager__clinit)
    return (LoadedShaderManager__sget_instance)

