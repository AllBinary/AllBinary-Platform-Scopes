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
# jpackage org.allbinary.logic.visual.transform.info
# jclass TransformInfoFactory extends Object
global TransformInfoFactory__sinit = 0:i64
# jsig TransformInfoFactory__clinit -> i64
fn TransformInfoFactory__clinit ()
    returning i64
    if ((deref TransformInfoFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoFactory__initFields i64 -> i64
fn TransformInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoFactory__init_0 i64 -> i64
fn TransformInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoFactory__initFields this)
    return 0:i64
# jsig TransformInfoFactory__new_0 -> i64
fn TransformInfoFactory__new_0 ()
    returning i64
    (TransformInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoFactory) (deref jsize_TransformInfoFactory))
    (TransformInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoFactory__m_getInstance_0 i64 -> i64
fn TransformInfoFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

