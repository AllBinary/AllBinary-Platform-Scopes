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
# jpackage org.allbinary.data.tables.transform.info
# jclass TransformInfoEntityFactory extends Object
global TransformInfoEntityFactory__sinit = 0:i64
# jsig TransformInfoEntityFactory__clinit -> i64
fn TransformInfoEntityFactory__clinit ()
    returning i64
    if ((deref TransformInfoEntityFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoEntityFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoEntityFactory__initFields i64 -> i64
fn TransformInfoEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoEntityFactory__init_0 i64 -> i64
fn TransformInfoEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoEntityFactory__initFields this)
    return 0:i64
# jsig TransformInfoEntityFactory__new_0 -> i64
fn TransformInfoEntityFactory__new_0 ()
    returning i64
    (TransformInfoEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoEntityFactory) (deref jsize_TransformInfoEntityFactory))
    (TransformInfoEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoEntityFactory__s_getInstance_3__pOOO i64 i64 i64 -> i64
fn TransformInfoEntityFactory__s_getInstance_3__pOOO (p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface)
    returning i64
    let p_transformInfoObjectConfigGeneratorFactoryInterface = (jI p_transformInfoObjectConfigGeneratorFactoryInterface)
    let p_transformInfoObjectConfigAndManipulatorFactoryInterface = (jI p_transformInfoObjectConfigAndManipulatorFactoryInterface)
    let p_transformInfoFactoryInterface = (jI p_transformInfoFactoryInterface)
    (TransformInfoEntityFactory__clinit)
    local l_transformInfoObjectConfigGeneratorFactoryInterface : i64 = p_transformInfoObjectConfigGeneratorFactoryInterface
    local l_transformInfoObjectConfigAndManipulatorFactoryInterface : i64 = p_transformInfoObjectConfigAndManipulatorFactoryInterface
    local l_transformInfoFactoryInterface : i64 = p_transformInfoFactoryInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (TransformInfoEntity__new_3 (deref l_transformInfoObjectConfigGeneratorFactoryInterface) (deref l_transformInfoObjectConfigAndManipulatorFactoryInterface) (deref l_transformInfoFactoryInterface))

