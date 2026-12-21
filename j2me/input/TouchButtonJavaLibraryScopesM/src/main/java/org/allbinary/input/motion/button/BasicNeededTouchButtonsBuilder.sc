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
# jclass BasicNeededTouchButtonsBuilder extends BaseTouchInput
# jfield BasicNeededTouchButtonsBuilder logUtil
global BasicNeededTouchButtonsBuilder__sinit = 0:i64
# jsig BasicNeededTouchButtonsBuilder__clinit -> i64
fn BasicNeededTouchButtonsBuilder__clinit ()
    returning i64
    if ((deref BasicNeededTouchButtonsBuilder__sinit) != 0:i64)
        return 0:i64
    BasicNeededTouchButtonsBuilder__sinit = 1:i64
    (BaseTouchInput__clinit)
    return 0:i64
# jsig BasicNeededTouchButtonsBuilder__initFields i64 -> i64
fn BasicNeededTouchButtonsBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (BasicNeededTouchButtonsBuilder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicNeededTouchButtonsBuilder__init_0 i64 -> i64
fn BasicNeededTouchButtonsBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicNeededTouchButtonsBuilder__initFields this)
# jsig BasicNeededTouchButtonsBuilder__new_0 -> i64
fn BasicNeededTouchButtonsBuilder__new_0 ()
    returning i64
    (BasicNeededTouchButtonsBuilder__clinit)
    local this : i64 = (jnew (deref jcid_BasicNeededTouchButtonsBuilder) (deref jsize_BasicNeededTouchButtonsBuilder))
    (BasicNeededTouchButtonsBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicNeededTouchButtonsBuilder__m_getList_0 i64 -> i64
fn BasicNeededTouchButtonsBuilder__m_getList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BasicNeededTouchButtonsBuilder__uget_logUtil this) (jgetf_START (BasicNeededTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (BasicNeededTouchButtonsBuilder__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_touchButtonLocationHelper : i64 = (TouchButtonLocationHelper__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_basicTouchButtonCellPositionFactory : i64 = (BasicTouchButtonCellPositionFactory__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_commonButtons : i64 = (CommonButtons__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_animationInterface : i64 = (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_UP : i64 = (TouchButton__new_7 (jgetf_UP (BasicTouchInputFactory__s_getInstance_0)) (deref l_animationInterface) (deref l_animationInterface) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_SECOND_FROM_BOTTOM_LEFT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        local l_DOWN : i64 = (TouchButton__new_7 (jgetf_DOWN (BasicTouchInputFactory__s_getInstance_0)) (deref l_animationInterface) (deref l_animationInterface) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_BOTTOM_LEFT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        local l_LEFT : i64 = (TouchButton__new_7 (jgetf_LEFT (BasicTouchInputFactory__s_getInstance_0)) (deref l_animationInterface) (deref l_animationInterface) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_BOTTOM_SECOND_FROM_RIGHT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        local l_RIGHT : i64 = (TouchButton__new_7 (jgetf_RIGHT (BasicTouchInputFactory__s_getInstance_0)) (deref l_animationInterface) (deref l_animationInterface) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_BOTTOM_RIGHT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_UP))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_DOWN))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_LEFT))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_RIGHT))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BasicNeededTouchButtonsBuilder__uget_logUtil this) (jgetf_EXCEPTION (BasicNeededTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_GET_LIST (BasicNeededTouchButtonsBuilder__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

