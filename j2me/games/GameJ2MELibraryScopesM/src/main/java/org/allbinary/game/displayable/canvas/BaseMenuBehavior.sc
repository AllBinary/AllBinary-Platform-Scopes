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
# jclass BaseMenuBehavior extends Object
global BaseMenuBehavior__sinit = 0:i64
global BaseMenuBehavior__sv_instance = 0:i64
# jsig BaseMenuBehavior__sget_instance -> i64
fn BaseMenuBehavior__sget_instance ()
    returning i64
    (BaseMenuBehavior__clinit)
    return (deref BaseMenuBehavior__sv_instance)
# jsig BaseMenuBehavior__sset_instance i64 -> i64
fn BaseMenuBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (BaseMenuBehavior__clinit)
    BaseMenuBehavior__sv_instance = v
    return v
# jsig BaseMenuBehavior__clinit -> i64
fn BaseMenuBehavior__clinit ()
    returning i64
    if ((deref BaseMenuBehavior__sinit) != 0:i64)
        return 0:i64
    BaseMenuBehavior__sinit = 1:i64
    (Object__clinit)
    BaseMenuBehavior__sv_instance = (BaseMenuBehavior__new_0)
    return 0:i64
# jsig BaseMenuBehavior__initFields i64 -> i64
fn BaseMenuBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseMenuBehavior__init_0 i64 -> i64
fn BaseMenuBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseMenuBehavior__initFields this)
# jsig BaseMenuBehavior__new_0 -> i64
fn BaseMenuBehavior__new_0 ()
    returning i64
    (BaseMenuBehavior__clinit)
    local this : i64 = (jnew (deref jcid_BaseMenuBehavior) (deref jsize_BaseMenuBehavior))
    (BaseMenuBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseMenuBehavior__s_getInstance_0 -> i64
fn BaseMenuBehavior__s_getInstance_0 ()
    returning i64
    (BaseMenuBehavior__clinit)
    return (BaseMenuBehavior__sget_instance)
# jsig BaseMenuBehavior__m_onDisplayChangeEvent_2__pOO__xAllBinaryGameCanvas_DisplayChangeEvent i64 i64 i64 -> i64
fn BaseMenuBehavior__m_onDisplayChangeEvent_2__pOO__xAllBinaryGameCanvas_DisplayChangeEvent (this p_allBinaryGameCanvas p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    return 0:i64
# jsig BaseMenuBehavior__m_initSpecialPaint_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseMenuBehavior__m_initSpecialPaint_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (jm_setNonBotPaintableP_1__hU (deref l_allBinaryGameCanvas) (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseMenuBehavior__m_initMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseMenuBehavior__m_initMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig BaseMenuBehavior__m_updateMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseMenuBehavior__m_updateMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig BaseMenuBehavior__m_popupMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseMenuBehavior__m_popupMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64
# jsig BaseMenuBehavior__m_closeMenu_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn BaseMenuBehavior__m_closeMenu_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    return 0:i64

