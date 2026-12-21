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
# jclass GameScrollMenuPaintable extends BasicGameDemoPaintable implements ColorChangeListener
global GameScrollMenuPaintable__sinit = 0:i64
# jsig GameScrollMenuPaintable__clinit -> i64
fn GameScrollMenuPaintable__clinit ()
    returning i64
    if ((deref GameScrollMenuPaintable__sinit) != 0:i64)
        return 0:i64
    GameScrollMenuPaintable__sinit = 1:i64
    (BasicGameDemoPaintable__clinit)
    return 0:i64
# jsig GameScrollMenuPaintable__initFields i64 -> i64
fn GameScrollMenuPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameScrollMenuPaintable__init_4 i64 i64 i64 i64 i64 -> i64
fn GameScrollMenuPaintable__init_4 (this p_mainDemoStatePaintable p_ownershipPaintable p_helpPaintableInterface p_basicColor)
    returning i64
    let this = (jI this)
    let p_mainDemoStatePaintable = (jI p_mainDemoStatePaintable)
    let p_ownershipPaintable = (jI p_ownershipPaintable)
    let p_helpPaintableInterface = (jI p_helpPaintableInterface)
    let p_basicColor = (jI p_basicColor)
    local l_mainDemoStatePaintable : i64 = p_mainDemoStatePaintable
    local l_ownershipPaintable : i64 = p_ownershipPaintable
    local l_helpPaintableInterface : i64 = p_helpPaintableInterface
    local l_basicColor : i64 = p_basicColor
    (BasicGameDemoPaintable__init_3 this (deref l_mainDemoStatePaintable) (deref l_ownershipPaintable) (deref l_helpPaintableInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameScrollMenuPaintable__initFields this)
    (jm_setColor_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (ColorChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameScrollMenuPaintable__new_4 i64 i64 i64 i64 -> i64
fn GameScrollMenuPaintable__new_4 (p_mainDemoStatePaintable p_ownershipPaintable p_helpPaintableInterface p_basicColor)
    returning i64
    let p_mainDemoStatePaintable = (jI p_mainDemoStatePaintable)
    let p_ownershipPaintable = (jI p_ownershipPaintable)
    let p_helpPaintableInterface = (jI p_helpPaintableInterface)
    let p_basicColor = (jI p_basicColor)
    (GameScrollMenuPaintable__clinit)
    local this : i64 = (jnew (deref jcid_GameScrollMenuPaintable) (deref jsize_GameScrollMenuPaintable))
    (GameScrollMenuPaintable__init_4 (deref this) p_mainDemoStatePaintable p_ownershipPaintable p_helpPaintableInterface p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameScrollMenuPaintable__m_setState_1__pI i64 i64 -> i64
fn GameScrollMenuPaintable__m_setState_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    (jm_setCurrentStatePaintable_1__hU this (jm_getMainDemoStatePaintable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameScrollMenuPaintable__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameScrollMenuPaintable__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    return 0:i64
# jsig GameScrollMenuPaintable__m_setColor_1__pO__xBasicColor i64 i64 -> i64
fn GameScrollMenuPaintable__m_setColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_mainGameDemoStatePaintable : i64 = (jm_getMainDemoStatePaintable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formPaintable : i64 = (jm_getMenuPaintableInterface_0 (deref l_mainGameDemoStatePaintable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scrollSelectionForm : i64 = (jm_getForm_0 (deref l_formPaintable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor (jm_getOwnershipPaintableInterface_0 (deref l_mainGameDemoStatePaintable)) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setButtonBasicColor_1__hO__xBasicColor (deref l_scrollSelectionForm) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item : i64 = 0:i64
    local l_stringComponent : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_scrollSelectionForm)) - 1:i64))
    local jfirst_N74595 : bool = true
    loop ()
        if (not (deref jfirst_N74595))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N74595 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_item = (jm_get_1__hI (deref l_scrollSelectionForm) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_stringComponent = (jm_getLabelStringComponent_0 (deref l_item))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_stringComponent) != 0:i64)))
            (jm_setForegroundBasicColor_1__hO__xBasicColor (deref l_stringComponent) (deref l_basicColor))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

