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
# jpackage org.allbinary.input.motion.gesture.configuration
# jclass MotionGestureConfiguration extends Object
# jfield MotionGestureConfiguration diagonalMotionGestureAllowed diagonalTolerance minimumMotionGesture button color executingActions mouseButtonMask activeCommands
global MotionGestureConfiguration__sinit = 0:i64
# jsig MotionGestureConfiguration__clinit -> i64
fn MotionGestureConfiguration__clinit ()
    returning i64
    if ((deref MotionGestureConfiguration__sinit) != 0:i64)
        return 0:i64
    MotionGestureConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionGestureConfiguration__initFields i64 -> i64
fn MotionGestureConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (MotionGestureConfiguration__uset_diagonalMotionGestureAllowed this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_diagonalTolerance this 7:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_minimumMotionGesture this 9:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_button this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_color this (jgetf_BLUE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_executingActions this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_mouseButtonMask this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__uset_activeCommands this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureConfiguration__init_0 i64 -> i64
fn MotionGestureConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureConfiguration__initFields this)
    return 0:i64
# jsig MotionGestureConfiguration__new_0 -> i64
fn MotionGestureConfiguration__new_0 ()
    returning i64
    (MotionGestureConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureConfiguration) (deref jsize_MotionGestureConfiguration))
    (MotionGestureConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionGestureConfiguration__m_addMotionGestureAction_2__pOO__xBasicArrayList_CompleteMotionGestureInputEvent i64 i64 i64 -> i64
fn MotionGestureConfiguration__m_addMotionGestureAction_2__pOO__xBasicArrayList_CompleteMotionGestureInputEvent (this p_list p_commandAction)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_commandAction = (jI p_commandAction)
    local l_list : i64 = p_list
    local l_commandAction : i64 = p_commandAction
    (jm_add_1__hO__xMotionGestureToMotionGestureActionAssociation (MotionGestureConfiguration__uget_activeCommands this) (MotionGestureToMotionGestureActionAssociation__new_2 (deref l_list) (deref l_commandAction)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureConfiguration__m_clearMotionGestureAction_0 i64 -> i64
fn MotionGestureConfiguration__m_clearMotionGestureAction_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (MotionGestureConfiguration__uget_activeCommands this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureConfiguration__m_getAssociateCommandActionsList_0 i64 -> i64
fn MotionGestureConfiguration__m_getAssociateCommandActionsList_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_activeCommands this)
# jsig MotionGestureConfiguration__m_isDiagonalMotionGestureAllowed_0 i64 -> i64
fn MotionGestureConfiguration__m_isDiagonalMotionGestureAllowed_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_diagonalMotionGestureAllowed this)
# jsig MotionGestureConfiguration__m_isExecutingActionsAllowed_0 i64 -> i64
fn MotionGestureConfiguration__m_isExecutingActionsAllowed_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_executingActions this)
# jsig MotionGestureConfiguration__m_setExecutingActionsAllowed_1__pZ i64 i64 -> i64
fn MotionGestureConfiguration__m_setExecutingActionsAllowed_1__pZ (this p_executingActionAllowed)
    returning i64
    let this = (jI this)
    let p_executingActionAllowed = (jI p_executingActionAllowed)
    local l_executingActionAllowed : i64 = p_executingActionAllowed
    (MotionGestureConfiguration__uset_executingActions this (deref l_executingActionAllowed))
    return 0:i64
# jsig MotionGestureConfiguration__m_setDiagonalMotionGestureAllowed_1__pZ i64 i64 -> i64
fn MotionGestureConfiguration__m_setDiagonalMotionGestureAllowed_1__pZ (this p_diagonalMotionGestureAllowed)
    returning i64
    let this = (jI this)
    let p_diagonalMotionGestureAllowed = (jI p_diagonalMotionGestureAllowed)
    local l_diagonalMotionGestureAllowed : i64 = p_diagonalMotionGestureAllowed
    (MotionGestureConfiguration__uset_diagonalMotionGestureAllowed this (deref l_diagonalMotionGestureAllowed))
    return 0:i64
# jsig MotionGestureConfiguration__m_getDiagonalTolerance_0 i64 -> i64
fn MotionGestureConfiguration__m_getDiagonalTolerance_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_diagonalTolerance this)
# jsig MotionGestureConfiguration__m_setDiagonalTolerance_1__pI i64 i64 -> i64
fn MotionGestureConfiguration__m_setDiagonalTolerance_1__pI (this p_diagonalTolerance)
    returning i64
    let this = (jI this)
    let p_diagonalTolerance = (jI p_diagonalTolerance)
    local l_diagonalTolerance : i64 = p_diagonalTolerance
    (MotionGestureConfiguration__uset_diagonalTolerance this (deref l_diagonalTolerance))
    return 0:i64
# jsig MotionGestureConfiguration__m_getMinimumMotionGesture_0 i64 -> i64
fn MotionGestureConfiguration__m_getMinimumMotionGesture_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_minimumMotionGesture this)
# jsig MotionGestureConfiguration__m_setMinimumMotionGesture_1__pI i64 i64 -> i64
fn MotionGestureConfiguration__m_setMinimumMotionGesture_1__pI (this p_minimumMotionGesture)
    returning i64
    let this = (jI this)
    let p_minimumMotionGesture = (jI p_minimumMotionGesture)
    local l_minimumMotionGesture : i64 = p_minimumMotionGesture
    (MotionGestureConfiguration__uset_minimumMotionGesture this (deref l_minimumMotionGesture))
    return 0:i64
# jsig MotionGestureConfiguration__m_getButton_0 i64 -> i64
fn MotionGestureConfiguration__m_getButton_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_button this)
# jsig MotionGestureConfiguration__m_setButton_1__pS i64 i64 -> i64
fn MotionGestureConfiguration__m_setButton_1__pS (this p_button)
    returning i64
    let this = (jI this)
    let p_button = (jI p_button)
    local l_button : i64 = p_button
    (MotionGestureConfiguration__uset_button this (deref l_button))
    return 0:i64
# jsig MotionGestureConfiguration__m_getColor_0 i64 -> i64
fn MotionGestureConfiguration__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_color this)
# jsig MotionGestureConfiguration__m_setColor_1__pO__xBasicColor i64 i64 -> i64
fn MotionGestureConfiguration__m_setColor_1__pO__xBasicColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    (MotionGestureConfiguration__uset_color this (deref l_color))
    return 0:i64
# jsig MotionGestureConfiguration__m_getMouseButtonMask_0 i64 -> i64
fn MotionGestureConfiguration__m_getMouseButtonMask_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureConfiguration__uget_mouseButtonMask this)
# jsig MotionGestureConfiguration__m_setMouseButtonMask_1__pI i64 i64 -> i64
fn MotionGestureConfiguration__m_setMouseButtonMask_1__pI (this p_mouseButtonMask)
    returning i64
    let this = (jI this)
    let p_mouseButtonMask = (jI p_mouseButtonMask)
    local l_mouseButtonMask : i64 = p_mouseButtonMask
    (MotionGestureConfiguration__uset_mouseButtonMask this (deref l_mouseButtonMask))
    return 0:i64

