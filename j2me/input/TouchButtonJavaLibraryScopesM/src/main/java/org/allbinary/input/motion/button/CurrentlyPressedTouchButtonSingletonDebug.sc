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
# jpackage org.allbinary.input.motion.button
# jclass CurrentlyPressedTouchButtonSingletonDebug extends CurrentlyPressedTouchButtonSingleton
# jfield CurrentlyPressedTouchButtonSingletonDebug string listString appendText PRESSED_AND_FIRED PRESSED_AND_NOT_FIRED ASSOCIATED_RELEASED_AND_FIRED RELEASED_AND_FIRED RELEASED_AND_FIRED_2 RELEASED_AND_NOT_FIRED
global CurrentlyPressedTouchButtonSingletonDebug__sinit = 0:i64
global CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC = 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__sget_instanceC -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__sget_instanceC ()
    returning i64
    (CurrentlyPressedTouchButtonSingletonDebug__clinit)
    return (deref CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC)
# jsig CurrentlyPressedTouchButtonSingletonDebug__sset_instanceC i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (CurrentlyPressedTouchButtonSingletonDebug__clinit)
    CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC = v
    return v
# jsig CurrentlyPressedTouchButtonSingletonDebug__clinit -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__clinit ()
    returning i64
    if ((deref CurrentlyPressedTouchButtonSingletonDebug__sinit) != 0:i64)
        return 0:i64
    CurrentlyPressedTouchButtonSingletonDebug__sinit = 1:i64
    (CurrentlyPressedTouchButtonSingleton__clinit)
    CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC = (CurrentlyPressedTouchButtonSingletonDebug__new_0)
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__initFields i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__initFields (this)
    returning i64
    let this = (jI this)
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_listString this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_appendText this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_PRESSED_AND_FIRED this (jr_str "pressed & fired"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_PRESSED_AND_NOT_FIRED this (jr_str "pressed in button but not fired"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_ASSOCIATED_RELEASED_AND_FIRED this (jr_str "assoc. rel & fired"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_RELEASED_AND_FIRED this (jr_str "rel & fired 1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_RELEASED_AND_FIRED_2 this (jr_str "rel & fired 2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_RELEASED_AND_NOT_FIRED this (jr_str "rel & not fired"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__init_0 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__init_0 (this)
    returning i64
    let this = (jI this)
    (CurrentlyPressedTouchButtonSingleton__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CurrentlyPressedTouchButtonSingletonDebug__initFields this)
# jsig CurrentlyPressedTouchButtonSingletonDebug__new_0 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__new_0 ()
    returning i64
    (CurrentlyPressedTouchButtonSingletonDebug__clinit)
    local this : i64 = (jnew (deref jcid_CurrentlyPressedTouchButtonSingletonDebug) (deref jsize_CurrentlyPressedTouchButtonSingletonDebug))
    (CurrentlyPressedTouchButtonSingletonDebug__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CurrentlyPressedTouchButtonSingletonDebug__s_getInstance_0 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__s_getInstance_0 ()
    returning i64
    (CurrentlyPressedTouchButtonSingletonDebug__clinit)
    return (CurrentlyPressedTouchButtonSingletonDebug__sget_instanceC)
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_appendTouchButtonInput_2__pSO__xString_TouchButtonInput i64 i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_appendTouchButtonInput_2__pSO__xString_TouchButtonInput (this p_append p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_append = (jI p_append)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_append : i64 = p_append
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_touchButtonInput)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_append))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_appendText this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_listString this)) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_append_1__pS i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_append_1__pS (this p_append)
    returning i64
    let this = (jI this)
    let p_append = (jI p_append)
    local l_append : i64 = p_append
    (CurrentlyPressedTouchButtonSingletonDebug__uset_appendText this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this)) (deref l_append))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_listString this)) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_clearLog_2__pII i64 i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_clearLog_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (CurrentlyPressedTouchButtonSingletonDebug__uset_appendText this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (GPoint__s_toStringStatic_3__hIII (deref l_x) (deref l_y) 0:i64)) (jgetf_SPACE (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_listString this)) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndNotFired_0 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndNotFired_0 (this)
    returning i64
    let this = (jI this)
    (jm_append_1__hS this (CurrentlyPressedTouchButtonSingletonDebug__uget_RELEASED_AND_NOT_FIRED this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFired_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFired_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput this (CurrentlyPressedTouchButtonSingletonDebug__uget_RELEASED_AND_FIRED this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFired2_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFired2_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput this (CurrentlyPressedTouchButtonSingletonDebug__uget_RELEASED_AND_FIRED_2 this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFiredAssociated_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFiredAssociated_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput this (CurrentlyPressedTouchButtonSingletonDebug__uget_ASSOCIATED_RELEASED_AND_FIRED this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_pressedAndFired_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_pressedAndFired_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput this (CurrentlyPressedTouchButtonSingletonDebug__uget_PRESSED_AND_FIRED this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_pressedAndNotFired_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_pressedAndNotFired_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput this (CurrentlyPressedTouchButtonSingletonDebug__uget_PRESSED_AND_NOT_FIRED this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_removeAt_1__pI i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_removeAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_touchButtonInput : i64 = (CurrentlyPressedTouchButtonSingleton__m_removeAt_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_listString this (jm_toString_0 (CurrentlyPressedTouchButtonSingletonDebug__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_listString this)) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_touchButtonInput)
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_remove_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_remove_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    local l_isRemoved : i64 = (CurrentlyPressedTouchButtonSingleton__m_remove_1__hO__xTouchButtonInput this (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_listString this (jm_toString_0 (CurrentlyPressedTouchButtonSingletonDebug__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_listString this)) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_isRemoved)
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_add_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_add_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (CurrentlyPressedTouchButtonSingleton__m_add_1__hO__xTouchButtonInput this (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_listString this (jm_toString_0 (CurrentlyPressedTouchButtonSingletonDebug__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingletonDebug__uset_string this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentlyPressedTouchButtonSingletonDebug__uget_listString this)) (CurrentlyPressedTouchButtonSingletonDebug__uget_appendText this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingletonDebug__m_toString_0 i64 -> i64
fn CurrentlyPressedTouchButtonSingletonDebug__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (CurrentlyPressedTouchButtonSingletonDebug__uget_string this)

