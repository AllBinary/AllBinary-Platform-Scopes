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
# jpackage org.allbinary.game.input
# jclass LaptopGameInputMapping extends PCGameInputMapping
global LaptopGameInputMapping__sinit = 0:i64
# jsig LaptopGameInputMapping__clinit -> i64
fn LaptopGameInputMapping__clinit ()
    returning i64
    if ((deref LaptopGameInputMapping__sinit) != 0:i64)
        return 0:i64
    LaptopGameInputMapping__sinit = 1:i64
    (PCGameInputMapping__clinit)
    return 0:i64
# jsig LaptopGameInputMapping__initFields i64 -> i64
fn LaptopGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LaptopGameInputMapping__init_0 i64 -> i64
fn LaptopGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (PCGameInputMapping__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LaptopGameInputMapping__initFields this)
# jsig LaptopGameInputMapping__new_0 -> i64
fn LaptopGameInputMapping__new_0 ()
    returning i64
    (LaptopGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_LaptopGameInputMapping) (deref jsize_LaptopGameInputMapping))
    (LaptopGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LaptopGameInputMapping__m_getDefault_0 i64 -> i64
fn LaptopGameInputMapping__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getInputMapping_0 (LaptopDefaultGameInputMapping__new_0))

