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
# jclass MotionLaptopGameInputMapping extends PCGameInputMapping
global MotionLaptopGameInputMapping__sinit = 0:i64
# jsig MotionLaptopGameInputMapping__clinit -> i64
fn MotionLaptopGameInputMapping__clinit ()
    returning i64
    if ((deref MotionLaptopGameInputMapping__sinit) != 0:i64)
        return 0:i64
    MotionLaptopGameInputMapping__sinit = 1:i64
    (PCGameInputMapping__clinit)
    return 0:i64
# jsig MotionLaptopGameInputMapping__initFields i64 -> i64
fn MotionLaptopGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionLaptopGameInputMapping__init_0 i64 -> i64
fn MotionLaptopGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (PCGameInputMapping__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MotionLaptopGameInputMapping__initFields this)
# jsig MotionLaptopGameInputMapping__new_0 -> i64
fn MotionLaptopGameInputMapping__new_0 ()
    returning i64
    (MotionLaptopGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_MotionLaptopGameInputMapping) (deref jsize_MotionLaptopGameInputMapping))
    (MotionLaptopGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionLaptopGameInputMapping__m_getDefault_0 i64 -> i64
fn MotionLaptopGameInputMapping__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getInputMapping_0 (MotionLaptopDefaultGameInputMapping__new_0))

