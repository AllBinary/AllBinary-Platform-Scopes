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
# jclass BasicTouchButtonCellPositionFactory extends Object
global BasicTouchButtonCellPositionFactory__sinit = 0:i64
# jsig BasicTouchButtonCellPositionFactory__clinit -> i64
fn BasicTouchButtonCellPositionFactory__clinit ()
    returning i64
    if ((deref BasicTouchButtonCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    BasicTouchButtonCellPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicTouchButtonCellPositionFactory__initFields i64 -> i64
fn BasicTouchButtonCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicTouchButtonCellPositionFactory__init_0 i64 -> i64
fn BasicTouchButtonCellPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__initFields this)
    return 0:i64
# jsig BasicTouchButtonCellPositionFactory__new_0 -> i64
fn BasicTouchButtonCellPositionFactory__new_0 ()
    returning i64
    (BasicTouchButtonCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicTouchButtonCellPositionFactory) (deref jsize_BasicTouchButtonCellPositionFactory))
    (BasicTouchButtonCellPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTouchButtonCellPositionFactory__s_init_0 -> i64
fn BasicTouchButtonCellPositionFactory__s_init_0 ()
    returning i64
    (BasicTouchButtonCellPositionFactory__clinit)
    return 0:i64

