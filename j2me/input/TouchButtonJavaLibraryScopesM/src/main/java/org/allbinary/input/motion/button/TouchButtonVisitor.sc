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
# jclass TouchButtonVisitor extends Object
global TouchButtonVisitor__sinit = 0:i64
# jsig TouchButtonVisitor__clinit -> i64
fn TouchButtonVisitor__clinit ()
    returning i64
    if ((deref TouchButtonVisitor__sinit) != 0:i64)
        return 0:i64
    TouchButtonVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TouchButtonVisitor__initFields i64 -> i64
fn TouchButtonVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonVisitor__init_0 i64 -> i64
fn TouchButtonVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchButtonVisitor__initFields this)
# jsig TouchButtonVisitor__new_0 -> i64
fn TouchButtonVisitor__new_0 ()
    returning i64
    (TouchButtonVisitor__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonVisitor) (deref jsize_TouchButtonVisitor))
    (TouchButtonVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonVisitor__m_process_2__pOS__xTouchButtonInput_String i64 i64 i64 -> i64
fn TouchButtonVisitor__m_process_2__pOS__xTouchButtonInput_String (this p_touchButtonInput p_string)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    let p_string = (jI p_string)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_string : i64 = p_string
    return 0:i64

