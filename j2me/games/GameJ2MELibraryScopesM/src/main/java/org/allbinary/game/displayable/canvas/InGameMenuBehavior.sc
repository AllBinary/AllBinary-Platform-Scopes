#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass InGameMenuBehavior extends BaseMenuBehavior
global InGameMenuBehavior__sinit = 0:i64
global InGameMenuBehavior__sv_instanceC = 0:i64
# jsig InGameMenuBehavior__sget_instanceC -> i64
fn InGameMenuBehavior__sget_instanceC ()
    returning i64
    (InGameMenuBehavior__clinit)
    return (deref InGameMenuBehavior__sv_instanceC)
# jsig InGameMenuBehavior__sset_instanceC i64 -> i64
fn InGameMenuBehavior__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (InGameMenuBehavior__clinit)
    InGameMenuBehavior__sv_instanceC = v
    return v
# jsig InGameMenuBehavior__clinit -> i64
fn InGameMenuBehavior__clinit ()
    returning i64
    if ((deref InGameMenuBehavior__sinit) != 0:i64)
        return 0:i64
    InGameMenuBehavior__sinit = 1:i64
    (BaseMenuBehavior__clinit)
    InGameMenuBehavior__sv_instanceC = (InGameMenuBehavior__new_0)
    return 0:i64
# jsig InGameMenuBehavior__initFields i64 -> i64
fn InGameMenuBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InGameMenuBehavior__init_0 i64 -> i64
fn InGameMenuBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseMenuBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InGameMenuBehavior__initFields this)
# jsig InGameMenuBehavior__new_0 -> i64
fn InGameMenuBehavior__new_0 ()
    returning i64
    (InGameMenuBehavior__clinit)
    local this : i64 = (jnew (deref jcid_InGameMenuBehavior) (deref jsize_InGameMenuBehavior))
    (InGameMenuBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InGameMenuBehavior__s_getInstance_0 -> i64
fn InGameMenuBehavior__s_getInstance_0 ()
    returning i64
    (InGameMenuBehavior__clinit)
    return (InGameMenuBehavior__sget_instanceC)
# jsig InGameMenuBehavior__m_onDisplayChangeEvent_2__pOO__xAllBinaryGameCanvas_DisplayChangeEvent i64 i64 i64 -> i64
fn InGameMenuBehavior__m_onDisplayChangeEvent_2__pOO__xAllBinaryGameCanvas_DisplayChangeEvent (this p_allBinaryGameCanvas p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    (jm_updateMenuFromEvent_1__hO__xDisplayChangeEvent (deref l_allBinaryGameCanvas) (deref l_displayChangeEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameMenuBehavior__m_initSpecialPaint_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn InGameMenuBehavior__m_initSpecialPaint_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_setNonBotPaintableP_1__hO__xGameCanvasNonBotPaintable (deref l_allBinaryGameCanvas) (GameCanvasNonBotPaintable__new_1 (deref l_allBinaryGameCanvas)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameMenuBehavior__m_initMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn InGameMenuBehavior__m_initMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_initMenu2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameMenuBehavior__m_updateMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn InGameMenuBehavior__m_updateMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_initMenu2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameMenuBehavior__m_popupMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn InGameMenuBehavior__m_popupMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_popupMenu2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameMenuBehavior__m_closeMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn InGameMenuBehavior__m_closeMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_closeMenu2_0 (deref l_allBinaryGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

