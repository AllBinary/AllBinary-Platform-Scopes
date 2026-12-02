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
# jpackage org.allbinary.graphics.displayable.event
# jclass DisplayChangeEvent extends AllBinaryEventObject
global DisplayChangeEvent__sinit = 0:i64
# jsig DisplayChangeEvent__clinit -> i64
fn DisplayChangeEvent__clinit ()
    returning i64
    if ((deref DisplayChangeEvent__sinit) != 0:i64)
        return 0:i64
    DisplayChangeEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig DisplayChangeEvent__initFields i64 -> i64
fn DisplayChangeEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DisplayChangeEvent__init_1 i64 i64 -> i64
fn DisplayChangeEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayChangeEvent__initFields this)
    return 0:i64
# jsig DisplayChangeEvent__new_1 i64 -> i64
fn DisplayChangeEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (DisplayChangeEvent__clinit)
    local this : i64 = (jnew (deref jcid_DisplayChangeEvent) (deref jsize_DisplayChangeEvent))
    (DisplayChangeEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

