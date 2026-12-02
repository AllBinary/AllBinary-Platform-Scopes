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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
# jclass TransformInfoObjectConfigGenerator extends Object implements TransformInfoObjectConfigGeneratorInterface
# jfield TransformInfoObjectConfigGenerator commonStrings
global TransformInfoObjectConfigGenerator__sinit = 0:i64
# jsig TransformInfoObjectConfigGenerator__clinit -> i64
fn TransformInfoObjectConfigGenerator__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfigGenerator__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfigGenerator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoObjectConfigGenerator__initFields i64 -> i64
fn TransformInfoObjectConfigGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigGenerator__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigGenerator__init_0 i64 -> i64
fn TransformInfoObjectConfigGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TransformInfoObjectConfigGenerator__initFields this)
# jsig TransformInfoObjectConfigGenerator__new_0 -> i64
fn TransformInfoObjectConfigGenerator__new_0 ()
    returning i64
    (TransformInfoObjectConfigGenerator__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfigGenerator) (deref jsize_TransformInfoObjectConfigGenerator))
    (TransformInfoObjectConfigGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfigGenerator__m_process_1__pS i64 i64 -> i64
fn TransformInfoObjectConfigGenerator__m_process_1__pS (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

