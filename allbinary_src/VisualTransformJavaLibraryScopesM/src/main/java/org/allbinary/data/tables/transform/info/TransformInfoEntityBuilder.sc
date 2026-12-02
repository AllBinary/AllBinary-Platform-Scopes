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
# jclass TransformInfoEntityBuilder extends Object
global TransformInfoEntityBuilder__sinit = 0:i64
# jsig TransformInfoEntityBuilder__clinit -> i64
fn TransformInfoEntityBuilder__clinit ()
    returning i64
    if ((deref TransformInfoEntityBuilder__sinit) != 0:i64)
        return 0:i64
    TransformInfoEntityBuilder__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoEntityBuilder__initFields i64 -> i64
fn TransformInfoEntityBuilder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoEntityBuilder__init_0 i64 -> i64
fn TransformInfoEntityBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TransformInfoEntityBuilder__initFields this)
# jsig TransformInfoEntityBuilder__new_0 -> i64
fn TransformInfoEntityBuilder__new_0 ()
    returning i64
    (TransformInfoEntityBuilder__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoEntityBuilder) (deref jsize_TransformInfoEntityBuilder))
    (TransformInfoEntityBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoEntityBuilder__s_getInstance_0 -> i64
fn TransformInfoEntityBuilder__s_getInstance_0 ()
    returning i64
    (TransformInfoEntityBuilder__clinit)
    return (TransformInfoEntityFactory__s_getInstance_3__hUUU (TransformInfoObjectConfigGeneratorFactory__s_getInstance_0) (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (TransformInfoHttpStoreFactory__s_getInstance_0))

