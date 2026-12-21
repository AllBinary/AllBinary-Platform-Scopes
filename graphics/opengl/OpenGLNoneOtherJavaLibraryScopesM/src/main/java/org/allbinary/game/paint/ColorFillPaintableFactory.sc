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
# jpackage org.allbinary.game.paint
# jclass ColorFillPaintableFactory extends Object
global ColorFillPaintableFactory__sinit = 0:i64
global ColorFillPaintableFactory__sv_instance = 0:i64
# jsig ColorFillPaintableFactory__sget_instance -> i64
fn ColorFillPaintableFactory__sget_instance ()
    returning i64
    (ColorFillPaintableFactory__clinit)
    return (deref ColorFillPaintableFactory__sv_instance)
# jsig ColorFillPaintableFactory__sset_instance i64 -> i64
fn ColorFillPaintableFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorFillPaintableFactory__clinit)
    ColorFillPaintableFactory__sv_instance = v
    return v
# jsig ColorFillPaintableFactory__clinit -> i64
fn ColorFillPaintableFactory__clinit ()
    returning i64
    if ((deref ColorFillPaintableFactory__sinit) != 0:i64)
        return 0:i64
    ColorFillPaintableFactory__sinit = 1:i64
    (Object__clinit)
    ColorFillPaintableFactory__sv_instance = (ColorFillPaintableFactory__new_0)
    return 0:i64
# jsig ColorFillPaintableFactory__initFields i64 -> i64
fn ColorFillPaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorFillPaintableFactory__init_0 i64 -> i64
fn ColorFillPaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ColorFillPaintableFactory__initFields this)
# jsig ColorFillPaintableFactory__new_0 -> i64
fn ColorFillPaintableFactory__new_0 ()
    returning i64
    (ColorFillPaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_ColorFillPaintableFactory) (deref jsize_ColorFillPaintableFactory))
    (ColorFillPaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorFillPaintableFactory__s_getInstance_0 -> i64
fn ColorFillPaintableFactory__s_getInstance_0 ()
    returning i64
    (ColorFillPaintableFactory__clinit)
    return (ColorFillPaintableFactory__sget_instance)
# jsig ColorFillPaintableFactory__m_getInstance_2__pOZ__xBasicColor_boolean i64 i64 i64 -> i64
fn ColorFillPaintableFactory__m_getInstance_2__pOZ__xBasicColor_boolean (this p_basicColor p_forThreedCanvas)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    let p_forThreedCanvas = (jI p_forThreedCanvas)
    local l_basicColor : i64 = p_basicColor
    local l_forThreedCanvas : i64 = p_forThreedCanvas
    local l_operatingSystem : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isOverScan_0 (deref l_operatingSystem)))
        return (OverScanColorFillPaintable__new_1 (deref l_basicColor))
    else
        return (ColorFillPaintable__new_1 (deref l_basicColor))

