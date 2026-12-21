#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2007 AllBinary 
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
# jclass PreGameScrollSelectionTouchButtonsBuilder extends BaseTouchInput
# jfield PreGameScrollSelectionTouchButtonsBuilder logUtil
global PreGameScrollSelectionTouchButtonsBuilder__sinit = 0:i64
# jsig PreGameScrollSelectionTouchButtonsBuilder__clinit -> i64
fn PreGameScrollSelectionTouchButtonsBuilder__clinit ()
    returning i64
    if ((deref PreGameScrollSelectionTouchButtonsBuilder__sinit) != 0:i64)
        return 0:i64
    PreGameScrollSelectionTouchButtonsBuilder__sinit = 1:i64
    (BaseTouchInput__clinit)
    return 0:i64
# jsig PreGameScrollSelectionTouchButtonsBuilder__initFields i64 -> i64
fn PreGameScrollSelectionTouchButtonsBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (PreGameScrollSelectionTouchButtonsBuilder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameScrollSelectionTouchButtonsBuilder__init_0 i64 -> i64
fn PreGameScrollSelectionTouchButtonsBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PreGameScrollSelectionTouchButtonsBuilder__initFields this)
# jsig PreGameScrollSelectionTouchButtonsBuilder__new_0 -> i64
fn PreGameScrollSelectionTouchButtonsBuilder__new_0 ()
    returning i64
    (PreGameScrollSelectionTouchButtonsBuilder__clinit)
    local this : i64 = (jnew (deref jcid_PreGameScrollSelectionTouchButtonsBuilder) (deref jsize_PreGameScrollSelectionTouchButtonsBuilder))
    (PreGameScrollSelectionTouchButtonsBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameScrollSelectionTouchButtonsBuilder__m_getList_0 i64 -> i64
fn PreGameScrollSelectionTouchButtonsBuilder__m_getList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (PreGameScrollSelectionTouchButtonsBuilder__uget_logUtil this) (jgetf_START (PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_GET_LIST (PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_touchButtonLocationHelper : i64 = (TouchButtonLocationHelper__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_commonButtons : i64 = (CommonButtons__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_basicTouchButtonCellPositionFactory : i64 = (BasicTouchButtonCellPositionFactory__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_LEFT : i64 = (TouchButton__s_createButton_6__hUUUUII (jgetf_LEFT (BasicTouchInputFactory__s_getInstance_0)) (TouchButtonStrafeLeftResource__s_getInstance_0) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_TOP_LEFT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        local l_RIGHT : i64 = (TouchButton__s_createButton_6__hUUUUII (jgetf_RIGHT (BasicTouchInputFactory__s_getInstance_0)) (TouchButtonStrafeRightResource__s_getInstance_0) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_TOP_RIGHT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        local l_START : i64 = (TouchButton__s_createButton_6__hUUUUII (jgetf_SPECIAL_BUTTON_FIVE (BasicTouchInputFactory__s_getInstance_0)) (TouchButtonStartResource__s_getInstance_0) (jgetf_NORMAL_BUTTON (deref l_commonButtons)) (jgetf_BOTTOM_RIGHT (deref l_basicTouchButtonCellPositionFactory)) (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)) (jm_getRowsRemainderHalf_0 (deref l_touchButtonLocationHelper)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_LEFT))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_RIGHT))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xTouchButton (deref l_list) (deref l_START))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PreGameScrollSelectionTouchButtonsBuilder__uget_logUtil this) (jgetf_EXCEPTION (PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_GET_LIST (PreGameScrollSelectionTouchButtonsBuilder__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

