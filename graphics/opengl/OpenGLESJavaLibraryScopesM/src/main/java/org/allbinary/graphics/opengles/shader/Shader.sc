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
# jclass Shader extends Object
# jfield Shader shaderName shaderStringList shaderAsString shaderHandle
global Shader__sinit = 0:i64
# jsig Shader__clinit -> i64
fn Shader__clinit ()
    returning i64
    if ((deref Shader__sinit) != 0:i64)
        return 0:i64
    Shader__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Shader__initFields i64 -> i64
fn Shader__initFields (this)
    returning i64
    let this = (jI this)
    (Shader__uset_shaderName this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Shader__uset_shaderStringList this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Shader__uset_shaderAsString this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Shader__init_0 i64 -> i64
fn Shader__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Shader__initFields this)
# jsig Shader__new_0 -> i64
fn Shader__new_0 ()
    returning i64
    (Shader__clinit)
    local this : i64 = (jnew (deref jcid_Shader) (deref jsize_Shader))
    (Shader__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

