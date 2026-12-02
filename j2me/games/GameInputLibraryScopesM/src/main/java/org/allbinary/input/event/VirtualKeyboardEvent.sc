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
# jpackage org.allbinary.input.event
# jclass VirtualKeyboardEvent extends AllBinaryEventObject
global VirtualKeyboardEvent__sinit = 0:i64
# jsig VirtualKeyboardEvent__clinit -> i64
fn VirtualKeyboardEvent__clinit ()
    returning i64
    if ((deref VirtualKeyboardEvent__sinit) != 0:i64)
        return 0:i64
    VirtualKeyboardEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig VirtualKeyboardEvent__initFields i64 -> i64
fn VirtualKeyboardEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VirtualKeyboardEvent__init_1 i64 i64 -> i64
fn VirtualKeyboardEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VirtualKeyboardEvent__initFields this)
    return 0:i64
# jsig VirtualKeyboardEvent__new_1 i64 -> i64
fn VirtualKeyboardEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (VirtualKeyboardEvent__clinit)
    local this : i64 = (jnew (deref jcid_VirtualKeyboardEvent) (deref jsize_VirtualKeyboardEvent))
    (VirtualKeyboardEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

