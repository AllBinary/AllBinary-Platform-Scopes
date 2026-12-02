#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2011 AllBinary 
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
# jpackage org.allbinary.layer
# jclass AllBinaryLayerFactory extends Object implements AllBinaryLayerFactoryInterface
# jfield AllBinaryLayerFactory rectangle
global AllBinaryLayerFactory__sinit = 0:i64
# jsig AllBinaryLayerFactory__clinit -> i64
fn AllBinaryLayerFactory__clinit ()
    returning i64
    if ((deref AllBinaryLayerFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AllBinaryLayerFactory__initFields i64 -> i64
fn AllBinaryLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayerFactory__init_1 i64 i64 -> i64
fn AllBinaryLayerFactory__init_1 (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerFactory__initFields this)
    (AllBinaryLayerFactory__uset_rectangle this (deref l_rectangle))
    return 0:i64
# jsig AllBinaryLayerFactory__new_1 i64 -> i64
fn AllBinaryLayerFactory__new_1 (p_rectangle)
    returning i64
    let p_rectangle = (jI p_rectangle)
    (AllBinaryLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryLayerFactory) (deref jsize_AllBinaryLayerFactory))
    (AllBinaryLayerFactory__init_1 (deref this) p_rectangle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryLayerFactory__m_getInstance_0 i64 -> i64
fn AllBinaryLayerFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryLayer__new_3 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (AllBinaryLayerFactory__uget_rectangle this) (ViewPosition__s_getInstanceD_0))

