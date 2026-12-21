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
# jclass BasicColorSetUtil extends Object
global BasicColorSetUtil__sinit = 0:i64
global BasicColorSetUtil__sv_instance = 0:i64
# jsig BasicColorSetUtil__sget_instance -> i64
fn BasicColorSetUtil__sget_instance ()
    returning i64
    (BasicColorSetUtil__clinit)
    return (deref BasicColorSetUtil__sv_instance)
# jsig BasicColorSetUtil__sset_instance i64 -> i64
fn BasicColorSetUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicColorSetUtil__clinit)
    BasicColorSetUtil__sv_instance = v
    return v
# jsig BasicColorSetUtil__clinit -> i64
fn BasicColorSetUtil__clinit ()
    returning i64
    if ((deref BasicColorSetUtil__sinit) != 0:i64)
        return 0:i64
    BasicColorSetUtil__sinit = 1:i64
    (Object__clinit)
    BasicColorSetUtil__sv_instance = (BasicColorSetUtil__new_0)
    return 0:i64
# jsig BasicColorSetUtil__initFields i64 -> i64
fn BasicColorSetUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicColorSetUtil__s_getInstance_0 -> i64
fn BasicColorSetUtil__s_getInstance_0 ()
    returning i64
    (BasicColorSetUtil__clinit)
    return (BasicColorSetUtil__sget_instance)
# jsig BasicColorSetUtil__init_0 i64 -> i64
fn BasicColorSetUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorSetUtil__initFields this)
    return 0:i64
# jsig BasicColorSetUtil__new_0 -> i64
fn BasicColorSetUtil__new_0 ()
    returning i64
    (BasicColorSetUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicColorSetUtil) (deref jsize_BasicColorSetUtil))
    (BasicColorSetUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColorSetUtil__m_setBasicColorP_2__pOO__xGraphics_BasicColor i64 i64 i64 -> i64
fn BasicColorSetUtil__m_setBasicColorP_2__pOO__xGraphics_BasicColor (this p_graphics p_basicColor)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_basicColor = (jI p_basicColor)
    local l_graphics : i64 = p_graphics
    local l_basicColor : i64 = p_basicColor
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorSetUtil__m_setBasicColorP3_3__pOOI__xGraphics_BasicColor_int i64 i64 i64 i64 -> i64
fn BasicColorSetUtil__m_setBasicColorP3_3__pOOI__xGraphics_BasicColor_int (this p_graphics p_basicColor p_value)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_basicColor = (jI p_basicColor)
    let p_value = (jI p_value)
    local l_graphics : i64 = p_graphics
    local l_basicColor : i64 = p_basicColor
    local l_value : i64 = p_value
    (jm_setColor_1__hI (deref l_graphics) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

