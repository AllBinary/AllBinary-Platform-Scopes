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
# jpackage org.allbinary.game.combat.destroy.event
# jclass DestroyedEvent extends AllBinaryEventObject
# jfield DestroyedEvent allBinaryGameCanvas allBinaryLayerInterface
global DestroyedEvent__sinit = 0:i64
# jsig DestroyedEvent__clinit -> i64
fn DestroyedEvent__clinit ()
    returning i64
    if ((deref DestroyedEvent__sinit) != 0:i64)
        return 0:i64
    DestroyedEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig DestroyedEvent__initFields i64 -> i64
fn DestroyedEvent__initFields (this)
    returning i64
    let this = (jI this)
    (DestroyedEvent__uset_allBinaryGameCanvas this (NullGameCanvas__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyedEvent__uset_allBinaryLayerInterface this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedEvent__init_1 i64 i64 -> i64
fn DestroyedEvent__init_1 (this p_combatGameCanvas)
    returning i64
    let this = (jI this)
    let p_combatGameCanvas = (jI p_combatGameCanvas)
    local l_combatGameCanvas : i64 = p_combatGameCanvas
    (AllBinaryEventObject__init_1 this (DestroyedEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyedEvent__initFields this)
    (jm_setAllBinaryGameCanvas_1__hO__xAllBinaryGameCanvas this (deref l_combatGameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedEvent__new_1 i64 -> i64
fn DestroyedEvent__new_1 (p_combatGameCanvas)
    returning i64
    let p_combatGameCanvas = (jI p_combatGameCanvas)
    (DestroyedEvent__clinit)
    local this : i64 = (jnew (deref jcid_DestroyedEvent) (deref jsize_DestroyedEvent))
    (DestroyedEvent__init_1 (deref this) p_combatGameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyedEvent__m_getAllBinaryGameCanvas_0 i64 -> i64
fn DestroyedEvent__m_getAllBinaryGameCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (DestroyedEvent__uget_allBinaryGameCanvas this)
# jsig DestroyedEvent__m_getLayerInterface_0 i64 -> i64
fn DestroyedEvent__m_getLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DestroyedEvent__uget_allBinaryLayerInterface this)
# jsig DestroyedEvent__m_setAllBinaryGameCanvas_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn DestroyedEvent__m_setAllBinaryGameCanvas_1__pO__xAllBinaryGameCanvas (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (DestroyedEvent__uset_allBinaryGameCanvas this (deref l_allBinaryGameCanvas))
    return 0:i64
# jsig DestroyedEvent__m_setLayerInterfaceForCircularStaticPool_1__pO__xAllBinaryLayer i64 i64 -> i64
fn DestroyedEvent__m_setLayerInterfaceForCircularStaticPool_1__pO__xAllBinaryLayer (this p_allBinaryLayerInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerInterface = (jI p_allBinaryLayerInterface)
    local l_allBinaryLayerInterface : i64 = p_allBinaryLayerInterface
    (DestroyedEvent__uset_allBinaryLayerInterface this (deref l_allBinaryLayerInterface))
    return 0:i64
# jsig DestroyedEvent__m_toString_0 i64 -> i64
fn DestroyedEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "DestroyedEvent: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "AllBinaryLayerInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (DestroyedEvent__uget_allBinaryLayerInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AAllBinaryGameCanvas: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getAllBinaryGameCanvas_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

