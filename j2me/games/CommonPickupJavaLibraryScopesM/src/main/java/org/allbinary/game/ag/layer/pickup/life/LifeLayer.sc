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
# jpackage org.allbinary.game.ag.layer.pickup.life
# jclass LifeLayer extends AllBinaryLayer implements LifeVisitorInterface
global LifeLayer__sinit = 0:i64
# jsig LifeLayer__clinit -> i64
fn LifeLayer__clinit ()
    returning i64
    if ((deref LifeLayer__sinit) != 0:i64)
        return 0:i64
    LifeLayer__sinit = 1:i64
    (AllBinaryLayer__clinit)
    return 0:i64
# jsig LifeLayer__initFields i64 -> i64
fn LifeLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LifeLayer__init_0 i64 -> i64
fn LifeLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayer__init_3 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) 0:i64 0:i64) (ViewPosition__s_getInstanceD_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LifeLayer__initFields this)
    return 0:i64
# jsig LifeLayer__new_0 -> i64
fn LifeLayer__new_0 ()
    returning i64
    (LifeLayer__clinit)
    local this : i64 = (jnew (deref jcid_LifeLayer) (deref jsize_LifeLayer))
    (LifeLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LifeLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn LifeLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig LifeLayer__m_visit_1__pO__xLife i64 i64 -> i64
fn LifeLayer__m_visit_1__pO__xLife (this p_lifeInterface)
    returning i64
    let this = (jI this)
    let p_lifeInterface = (jI p_lifeInterface)
    local l_lifeInterface : i64 = p_lifeInterface
    (jm_add_1__hI (deref l_lifeInterface) (jr_i16 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

