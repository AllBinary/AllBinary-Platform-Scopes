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
# jpackage org.allbinary.game.ag.layer.pickup.health
# jclass HealLayer extends AllBinaryLayer implements HealthVisitorInterface
global HealLayer__sinit = 0:i64
# jsig HealLayer__clinit -> i64
fn HealLayer__clinit ()
    returning i64
    if ((deref HealLayer__sinit) != 0:i64)
        return 0:i64
    HealLayer__sinit = 1:i64
    (AllBinaryLayer__clinit)
    return 0:i64
# jsig HealLayer__initFields i64 -> i64
fn HealLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealLayer__init_0 i64 -> i64
fn HealLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64) (ViewPosition__s_getInstanceD_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealLayer__initFields this)
    return 0:i64
# jsig HealLayer__new_0 -> i64
fn HealLayer__new_0 ()
    returning i64
    (HealLayer__clinit)
    local this : i64 = (jnew (deref jcid_HealLayer) (deref jsize_HealLayer))
    (HealLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HealLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig HealLayer__m_visit_1__pO__xHealthInterface i64 i64 -> i64
fn HealLayer__m_visit_1__pO__xHealthInterface (this p_healthInterface)
    returning i64
    let this = (jI this)
    let p_healthInterface = (jI p_healthInterface)
    local l_healthInterface : i64 = p_healthInterface
    if (jt (jm_isAlive_0 (deref l_healthInterface)))
        (jm_healMax_0 (deref l_healthInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (HealLayer__uget_logUtil this) (jr_str "Heal attempt on dead: Does not currently occur") this (jr_str "visit"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

