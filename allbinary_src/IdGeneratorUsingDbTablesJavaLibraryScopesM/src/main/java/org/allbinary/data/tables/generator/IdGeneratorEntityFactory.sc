#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.data.tables.generator
# jclass IdGeneratorEntityFactory extends Object
global IdGeneratorEntityFactory__sinit = 0:i64
# jsig IdGeneratorEntityFactory__clinit -> i64
fn IdGeneratorEntityFactory__clinit ()
    returning i64
    if ((deref IdGeneratorEntityFactory__sinit) != 0:i64)
        return 0:i64
    IdGeneratorEntityFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig IdGeneratorEntityFactory__initFields i64 -> i64
fn IdGeneratorEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IdGeneratorEntityFactory__init_0 i64 -> i64
fn IdGeneratorEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IdGeneratorEntityFactory__initFields this)
    return 0:i64
# jsig IdGeneratorEntityFactory__new_0 -> i64
fn IdGeneratorEntityFactory__new_0 ()
    returning i64
    (IdGeneratorEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_IdGeneratorEntityFactory) (deref jsize_IdGeneratorEntityFactory))
    (IdGeneratorEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IdGeneratorEntityFactory__s_getInstance_0 -> i64
fn IdGeneratorEntityFactory__s_getInstance_0 ()
    returning i64
    (IdGeneratorEntityFactory__clinit)
    loop ()
        return (IdGeneratorEntity__new_0)

