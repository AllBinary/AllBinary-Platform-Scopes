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
# jpackage org.allbinary.input.automation
# jclass AbstractInputRobot extends Object
# jfield AbstractInputRobot logUtil helpSet
global AbstractInputRobot__sinit = 0:i64
# jsig AbstractInputRobot__clinit -> i64
fn AbstractInputRobot__clinit ()
    returning i64
    if ((deref AbstractInputRobot__sinit) != 0:i64)
        return 0:i64
    AbstractInputRobot__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbstractInputRobot__initFields i64 -> i64
fn AbstractInputRobot__initFields (this)
    returning i64
    let this = (jI this)
    (AbstractInputRobot__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputRobot__init_1 i64 i64 -> i64
fn AbstractInputRobot__init_1 (this p_helpSet)
    returning i64
    let this = (jI this)
    let p_helpSet = (jI p_helpSet)
    local l_helpSet : i64 = p_helpSet
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractInputRobot__initFields this)
    (jm_setHelpSet_1__hO__xHelpSet this (deref l_helpSet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputRobot__new_1 i64 -> i64
fn AbstractInputRobot__new_1 (p_helpSet)
    returning i64
    let p_helpSet = (jI p_helpSet)
    (AbstractInputRobot__clinit)
    local this : i64 = (jnew (deref jcid_AbstractInputRobot) (deref jsize_AbstractInputRobot))
    (AbstractInputRobot__init_1 (deref this) p_helpSet)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbstractInputRobot__m_getHelpSet_0 i64 -> i64
fn AbstractInputRobot__m_getHelpSet_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputRobot__uget_helpSet this)
# jsig AbstractInputRobot__m_mouseMove_1__pO__xPoint i64 i64 -> i64
fn AbstractInputRobot__m_mouseMove_1__pO__xPoint (this p_point)
    returning i64
    let this = (jI this)
    let p_point = (jI p_point)
    local l_point : i64 = p_point
    (jm_mouseMove_2__hII this (jgetf_x (deref l_point)) (jgetf_y (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AbstractInputRobot__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Moved Mouse To: x: ") (jr_strOfLong (jgetf_x (deref l_point)))) (jr_str " y: ")) (jr_strOfLong (jgetf_y (deref l_point)))) this (jr_str "moveMouse"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputRobot__m_mouseMoveToTarget_3__pOOO__xRectangle_Integer_Integer i64 i64 i64 i64 -> i64
fn AbstractInputRobot__m_mouseMoveToTarget_3__pOOO__xRectangle_Integer_Integer (this p_rectangle p_x p_y)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_point : i64 = (PointHelper__s_getCenterPoint_1__hO__xRectangle (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_mouseMove_2__hUU this (jladd (jgetf_x (deref l_point)) (deref l_x)) (jladd (jgetf_y (deref l_point)) (deref l_y)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AbstractInputRobot__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "Moved Mouse To: x: ") (jr_strOfLong (jgetf_x (deref l_point)))) (jr_str " y: ")) (jr_strOfLong (jgetf_y (deref l_point)))) (jr_str " in the middle of: ")) (jr_strOf (deref l_rectangle))) this (jr_str "moveMouseToTarget"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputRobot__m_mouseMoveToTarget_1__pO__xRectangle i64 i64 -> i64
fn AbstractInputRobot__m_mouseMoveToTarget_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (jm_mouseMoveToTarget_3__hOII__xRectangle_int_int this (deref l_rectangle) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputRobot__m_mouseMove_2__pOO__xInteger_Integer i64 i64 i64 -> i64
fn AbstractInputRobot__m_mouseMove_2__pOO__xInteger_Integer (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputRobot__m_setHelpSet_1__pO__xHelpSet i64 i64 -> i64
fn AbstractInputRobot__m_setHelpSet_1__pO__xHelpSet (this p_helpSet)
    returning i64
    let this = (jI this)
    let p_helpSet = (jI p_helpSet)
    local l_helpSet : i64 = p_helpSet
    (AbstractInputRobot__uset_helpSet this (deref l_helpSet))
    return 0:i64

