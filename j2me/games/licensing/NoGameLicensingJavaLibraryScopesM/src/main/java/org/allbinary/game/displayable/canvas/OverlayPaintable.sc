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
# jpackage org.allbinary.game.displayable.canvas
# jclass OverlayPaintable extends InitUpdatePaintable
# jfield OverlayPaintable logUtil
global OverlayPaintable__sinit = 0:i64
# jsig OverlayPaintable__clinit -> i64
fn OverlayPaintable__clinit ()
    returning i64
    if ((deref OverlayPaintable__sinit) != 0:i64)
        return 0:i64
    OverlayPaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig OverlayPaintable__initFields i64 -> i64
fn OverlayPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (OverlayPaintable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OverlayPaintable__init_0 i64 -> i64
fn OverlayPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OverlayPaintable__initFields this)
    return 0:i64
# jsig OverlayPaintable__new_0 -> i64
fn OverlayPaintable__new_0 ()
    returning i64
    (OverlayPaintable__clinit)
    local this : i64 = (jnew (deref jcid_OverlayPaintable) (deref jsize_OverlayPaintable))
    (OverlayPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OverlayPaintable__m_update_0 i64 -> i64
fn OverlayPaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (OverlayPaintable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_UPDATE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OverlayPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn OverlayPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

