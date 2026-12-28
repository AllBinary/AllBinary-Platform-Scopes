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
# jclass BasicTouchInputFactory extends Object
# jfield BasicTouchInputFactory lockObject logUtil SPECIAL_BUTTON_SEVEN_TESTING_ONLY SPECIAL_BUTTON_EIGHT_TESTING_ONLY SPECIAL_BUTTON_SIX SPECIAL_BUTTON_FIVE SPECIAL_BUTTON_FOUR SPECIAL_BUTTON_THREE SPECIAL_BUTTON_TWO SPECIAL_BUTTON_ONE UP LEFT RIGHT DOWN NONE initialized list
global BasicTouchInputFactory__sinit = 0:i64
global BasicTouchInputFactory__sv_instance = 0:i64
# jsig BasicTouchInputFactory__sget_instance -> i64
fn BasicTouchInputFactory__sget_instance ()
    returning i64
    (BasicTouchInputFactory__clinit)
    return (deref BasicTouchInputFactory__sv_instance)
# jsig BasicTouchInputFactory__sset_instance i64 -> i64
fn BasicTouchInputFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicTouchInputFactory__clinit)
    BasicTouchInputFactory__sv_instance = v
    return v
# jsig BasicTouchInputFactory__clinit -> i64
fn BasicTouchInputFactory__clinit ()
    returning i64
    if ((deref BasicTouchInputFactory__sinit) != 0:i64)
        return 0:i64
    BasicTouchInputFactory__sinit = 1:i64
    (Object__clinit)
    BasicTouchInputFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig BasicTouchInputFactory__initFields i64 -> i64
fn BasicTouchInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTouchInputFactory__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_initialized this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTouchInputFactory__s_getInstance_0 -> i64
fn BasicTouchInputFactory__s_getInstance_0 ()
    returning i64
    (BasicTouchInputFactory__clinit)
    if (jt (jb ((BasicTouchInputFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (BasicTouchInputFactory__sset_instance (BasicTouchInputFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicTouchInputFactory__sget_instance)
# jsig BasicTouchInputFactory__init_0 i64 -> i64
fn BasicTouchInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__initFields this)
    local l_MAX : i64 = (jgetf_MAX (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_SEVEN_TESTING_ONLY this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 41:i64)) (jr_str "Button 7 - Testing Only May Cross Over Key Values")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_EIGHT_TESTING_ONLY this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 42:i64)) (jr_str "Button 8 - Testing Only May Cross Over Key Values")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_SIX this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 30:i64)) (jr_str "Button 6")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_FIVE this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 31:i64)) (jr_str "Button 5")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_FOUR this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 32:i64)) (jr_str "Button 4")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_THREE this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 33:i64)) (jr_str "Button 3")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_TWO this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 34:i64)) (jr_str "Button 2")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_SPECIAL_BUTTON_ONE this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 35:i64)) (jr_str "Button 1")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_UP this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 36:i64)) (jr_str "Up Button")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_LEFT this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 37:i64)) (jr_str "Left Button")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_RIGHT this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 38:i64)) (jr_str "Right Button")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_DOWN this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 39:i64)) (jr_str "Down Button")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchInputFactory__uset_NONE this (TouchButtonInput__new_2 (ji ((deref l_MAX) - 40:i64)) (jr_str "No Button")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTouchInputFactory__new_0 -> i64
fn BasicTouchInputFactory__new_0 ()
    returning i64
    (BasicTouchInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicTouchInputFactory) (deref jsize_BasicTouchInputFactory))
    (BasicTouchInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTouchInputFactory__m_init_1__pO__xInputToGameKeyMapping i64 i64 -> i64
fn BasicTouchInputFactory__m_init_1__pO__xInputToGameKeyMapping (this p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    if (jt (jnot (BasicTouchInputFactory__uget_initialized this)))
        (BasicTouchInputFactory__uset_initialized this 1:i64)
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_UP this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_LEFT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_RIGHT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_DOWN this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_TWO this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_FOUR this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_THREE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_ONE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_FIVE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_SIX this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_SIX this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_SEVEN_TESTING_ONLY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO (BasicTouchInputFactory__uget_list this) (BasicTouchInputFactory__uget_SPECIAL_BUTTON_EIGHT_TESTING_ONLY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateAllFromList_2__hOO this (BasicTouchInputFactory__uget_list this) (deref l_inputToGameKeyMapping))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicTouchInputFactory__m_updateAll_1__pO__xInputToGameKeyMapping i64 i64 -> i64
fn BasicTouchInputFactory__m_updateAll_1__pO__xInputToGameKeyMapping (this p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    (jm_updateAllFromList_2__hOO this (BasicTouchInputFactory__uget_list this) (deref l_inputToGameKeyMapping))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTouchInputFactory__m_updateAllFromList_2__pOO__xBasicArrayList_InputToGameKeyMapping i64 i64 i64 -> i64
fn BasicTouchInputFactory__m_updateAllFromList_2__pOO__xBasicArrayList_InputToGameKeyMapping (this p_list p_inputToGameKeyMapping)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_inputToGameKeyMapping = (jI p_inputToGameKeyMapping)
    local l_list : i64 = p_list
    local l_inputToGameKeyMapping : i64 = p_inputToGameKeyMapping
    (jm_putF_3__hSOS (BasicTouchInputFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_size_0 (deref l_list)))) this (jr_str "updateAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonInput : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N70334 : bool = true
    loop ()
        if (not (deref jfirst_N70334))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N70334 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_touchButtonInput = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xInputToGameKeyMapping (deref l_touchButtonInput) (deref l_inputToGameKeyMapping))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTouchInputFactory__m_getList_0 i64 -> i64
fn BasicTouchInputFactory__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (BasicTouchInputFactory__uget_list this)

