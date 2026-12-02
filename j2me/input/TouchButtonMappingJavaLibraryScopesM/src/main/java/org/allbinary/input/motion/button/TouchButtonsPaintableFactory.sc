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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonsPaintableFactory extends Object
global TouchButtonsPaintableFactory__sinit = 0:i64
# jsig TouchButtonsPaintableFactory__clinit -> i64
fn TouchButtonsPaintableFactory__clinit ()
    returning i64
    if ((deref TouchButtonsPaintableFactory__sinit) != 0:i64)
        return 0:i64
    TouchButtonsPaintableFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TouchButtonsPaintableFactory__initFields i64 -> i64
fn TouchButtonsPaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonsPaintableFactory__init_0 i64 -> i64
fn TouchButtonsPaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchButtonsPaintableFactory__initFields this)
# jsig TouchButtonsPaintableFactory__new_0 -> i64
fn TouchButtonsPaintableFactory__new_0 ()
    returning i64
    (TouchButtonsPaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonsPaintableFactory) (deref jsize_TouchButtonsPaintableFactory))
    (TouchButtonsPaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonsPaintableFactory__s_getInstance_1__pO i64 -> i64
fn TouchButtonsPaintableFactory__s_getInstance_1__pO (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (TouchButtonsPaintableFactory__clinit)
    local l_basicColor : i64 = p_basicColor
    return (TouchButtonsPaintable__new_1 (deref l_basicColor))

