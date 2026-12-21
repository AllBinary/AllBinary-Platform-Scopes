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
# jpackage org.allbinary.input.motion.gesture
# jclass MotionGestureToMotionGestureActionAssociation extends Object
# jfield MotionGestureToMotionGestureActionAssociation list motionGestureAction
global MotionGestureToMotionGestureActionAssociation__sinit = 0:i64
# jsig MotionGestureToMotionGestureActionAssociation__clinit -> i64
fn MotionGestureToMotionGestureActionAssociation__clinit ()
    returning i64
    if ((deref MotionGestureToMotionGestureActionAssociation__sinit) != 0:i64)
        return 0:i64
    MotionGestureToMotionGestureActionAssociation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionGestureToMotionGestureActionAssociation__initFields i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionGestureToMotionGestureActionAssociation__init_2 i64 i64 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__init_2 (this p_list p_commandAction)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_commandAction = (jI p_commandAction)
    local l_list : i64 = p_list
    local l_commandAction : i64 = p_commandAction
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureToMotionGestureActionAssociation__initFields this)
    (MotionGestureToMotionGestureActionAssociation__uset_list this (deref l_list))
    (MotionGestureToMotionGestureActionAssociation__uset_motionGestureAction this (deref l_commandAction))
    return 0:i64
# jsig MotionGestureToMotionGestureActionAssociation__new_2 i64 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__new_2 (p_list p_commandAction)
    returning i64
    let p_list = (jI p_list)
    let p_commandAction = (jI p_commandAction)
    (MotionGestureToMotionGestureActionAssociation__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureToMotionGestureActionAssociation) (deref jsize_MotionGestureToMotionGestureActionAssociation))
    (MotionGestureToMotionGestureActionAssociation__init_2 (deref this) p_list p_commandAction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionGestureToMotionGestureActionAssociation__m_getMotionGesture_0 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__m_getMotionGesture_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureToMotionGestureActionAssociation__uget_list this)
# jsig MotionGestureToMotionGestureActionAssociation__m_setMotionGestures_1__pO__xBasicArrayList i64 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__m_setMotionGestures_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    (MotionGestureToMotionGestureActionAssociation__uset_list this (deref l_list))
    return 0:i64
# jsig MotionGestureToMotionGestureActionAssociation__m_getCommandAction_0 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__m_getCommandAction_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureToMotionGestureActionAssociation__uget_motionGestureAction this)
# jsig MotionGestureToMotionGestureActionAssociation__m_setMotionGestureAction_1__pO__xCompleteMotionGestureInputEvent i64 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__m_setMotionGestureAction_1__pO__xCompleteMotionGestureInputEvent (this p_commandAction)
    returning i64
    let this = (jI this)
    let p_commandAction = (jI p_commandAction)
    local l_commandAction : i64 = p_commandAction
    (MotionGestureToMotionGestureActionAssociation__uset_motionGestureAction this (deref l_commandAction))
    return 0:i64
# jsig MotionGestureToMotionGestureActionAssociation__m_isMotionGestureArrayEquals_1__pO__xBasicArrayList i64 i64 -> i64
fn MotionGestureToMotionGestureActionAssociation__m_isMotionGestureArrayEquals_1__pO__xBasicArrayList (this p_aList)
    returning i64
    let this = (jI this)
    let p_aList = (jI p_aList)
    local l_aList : i64 = p_aList
    local l_size : i64 = (jm_size_0 (deref l_aList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (MotionGestureToMotionGestureActionAssociation__uget_list this)) != (deref l_size))))
        return 0:i64
    local l_i : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N67100 : bool = true
    loop ()
        if (not (deref jfirst_N67100))
            l_i = (ji ((deref l_i) - 1:i64))
            _;
        jfirst_N67100 = false
        if (not (jt (jb ((deref l_i) >= 0:i64))))
            break;
        if (jt (jb ((jr_aget (jgetf_objectArray (deref l_aList)) (deref l_i)) != (jr_aget (jgetf_objectArray (MotionGestureToMotionGestureActionAssociation__uget_list this)) (deref l_i)))))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64

