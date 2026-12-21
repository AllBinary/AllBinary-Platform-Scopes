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
# jclass MainGameDemoStatePaintable extends Paintable
# jfield MainGameDemoStatePaintable ownershipPaintableInterface menuPaintableInterface
global MainGameDemoStatePaintable__sinit = 0:i64
# jsig MainGameDemoStatePaintable__clinit -> i64
fn MainGameDemoStatePaintable__clinit ()
    returning i64
    if ((deref MainGameDemoStatePaintable__sinit) != 0:i64)
        return 0:i64
    MainGameDemoStatePaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig MainGameDemoStatePaintable__initFields i64 -> i64
fn MainGameDemoStatePaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MainGameDemoStatePaintable__init_2 i64 i64 i64 -> i64
fn MainGameDemoStatePaintable__init_2 (this p_ownershipPaintableInterface p_menuPaintableInterface)
    returning i64
    let this = (jI this)
    let p_ownershipPaintableInterface = (jI p_ownershipPaintableInterface)
    let p_menuPaintableInterface = (jI p_menuPaintableInterface)
    local l_ownershipPaintableInterface : i64 = p_ownershipPaintableInterface
    local l_menuPaintableInterface : i64 = p_menuPaintableInterface
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MainGameDemoStatePaintable__initFields this)
    (MainGameDemoStatePaintable__uset_ownershipPaintableInterface this (deref l_ownershipPaintableInterface))
    (MainGameDemoStatePaintable__uset_menuPaintableInterface this (deref l_menuPaintableInterface))
    return 0:i64
# jsig MainGameDemoStatePaintable__new_2 i64 i64 -> i64
fn MainGameDemoStatePaintable__new_2 (p_ownershipPaintableInterface p_menuPaintableInterface)
    returning i64
    let p_ownershipPaintableInterface = (jI p_ownershipPaintableInterface)
    let p_menuPaintableInterface = (jI p_menuPaintableInterface)
    (MainGameDemoStatePaintable__clinit)
    local this : i64 = (jnew (deref jcid_MainGameDemoStatePaintable) (deref jsize_MainGameDemoStatePaintable))
    (MainGameDemoStatePaintable__init_2 (deref this) p_ownershipPaintableInterface p_menuPaintableInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MainGameDemoStatePaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MainGameDemoStatePaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (MainGameDemoStatePaintable__uget_menuPaintableInterface this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (MainGameDemoStatePaintable__uget_ownershipPaintableInterface this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MainGameDemoStatePaintable__m_getOwnershipPaintableInterface_0 i64 -> i64
fn MainGameDemoStatePaintable__m_getOwnershipPaintableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (MainGameDemoStatePaintable__uget_ownershipPaintableInterface this)
# jsig MainGameDemoStatePaintable__m_getMenuPaintableInterface_0 i64 -> i64
fn MainGameDemoStatePaintable__m_getMenuPaintableInterface_0 (this)
    returning i64
    let this = (jI this)
    return (MainGameDemoStatePaintable__uget_menuPaintableInterface this)

