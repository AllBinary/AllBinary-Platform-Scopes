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
# jpackage org.allbinary.graphics.color
# jclass ColorChangeEvent extends AllBinaryEventObject
# jfield ColorChangeEvent basicColor
global ColorChangeEvent__sinit = 0:i64
# jsig ColorChangeEvent__clinit -> i64
fn ColorChangeEvent__clinit ()
    returning i64
    if ((deref ColorChangeEvent__sinit) != 0:i64)
        return 0:i64
    ColorChangeEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig ColorChangeEvent__initFields i64 -> i64
fn ColorChangeEvent__initFields (this)
    returning i64
    let this = (jI this)
    (ColorChangeEvent__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorChangeEvent__init_1 i64 i64 -> i64
fn ColorChangeEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorChangeEvent__initFields this)
    return 0:i64
# jsig ColorChangeEvent__new_1 i64 -> i64
fn ColorChangeEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (ColorChangeEvent__clinit)
    local this : i64 = (jnew (deref jcid_ColorChangeEvent) (deref jsize_ColorChangeEvent))
    (ColorChangeEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorChangeEvent__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn ColorChangeEvent__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (ColorChangeEvent__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig ColorChangeEvent__m_getBasicColorP_0 i64 -> i64
fn ColorChangeEvent__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (ColorChangeEvent__uget_basicColor this)

