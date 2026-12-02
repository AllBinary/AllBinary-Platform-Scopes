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
# jpackage org.allbinary.bounds.event
# jclass BoundsChangeEvent extends AllBinaryEventObject
global BoundsChangeEvent__sinit = 0:i64
# jsig BoundsChangeEvent__clinit -> i64
fn BoundsChangeEvent__clinit ()
    returning i64
    if ((deref BoundsChangeEvent__sinit) != 0:i64)
        return 0:i64
    BoundsChangeEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig BoundsChangeEvent__initFields i64 -> i64
fn BoundsChangeEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BoundsChangeEvent__init_1 i64 i64 -> i64
fn BoundsChangeEvent__init_1 (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (AllBinaryEventObject__init_1 this (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BoundsChangeEvent__initFields this)
    return 0:i64
# jsig BoundsChangeEvent__new_1 i64 -> i64
fn BoundsChangeEvent__new_1 (p_rectangle)
    returning i64
    let p_rectangle = (jI p_rectangle)
    (BoundsChangeEvent__clinit)
    local this : i64 = (jnew (deref jcid_BoundsChangeEvent) (deref jsize_BoundsChangeEvent))
    (BoundsChangeEvent__init_1 (deref this) p_rectangle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BoundsChangeEvent__m_getRectangle_0 i64 -> i64
fn BoundsChangeEvent__m_getRectangle_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSource_0 this)

