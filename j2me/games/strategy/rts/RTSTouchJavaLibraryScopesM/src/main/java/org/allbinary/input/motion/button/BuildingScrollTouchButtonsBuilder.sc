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
# jclass BuildingScrollTouchButtonsBuilder extends BaseTouchInput
# jfield BuildingScrollTouchButtonsBuilder logUtil
global BuildingScrollTouchButtonsBuilder__sinit = 0:i64
# jsig BuildingScrollTouchButtonsBuilder__clinit -> i64
fn BuildingScrollTouchButtonsBuilder__clinit ()
    returning i64
    if ((deref BuildingScrollTouchButtonsBuilder__sinit) != 0:i64)
        return 0:i64
    BuildingScrollTouchButtonsBuilder__sinit = 1:i64
    (BaseTouchInput__clinit)
    return 0:i64
# jsig BuildingScrollTouchButtonsBuilder__initFields i64 -> i64
fn BuildingScrollTouchButtonsBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingScrollTouchButtonsBuilder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingScrollTouchButtonsBuilder__init_0 i64 -> i64
fn BuildingScrollTouchButtonsBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BuildingScrollTouchButtonsBuilder__initFields this)
# jsig BuildingScrollTouchButtonsBuilder__new_0 -> i64
fn BuildingScrollTouchButtonsBuilder__new_0 ()
    returning i64
    (BuildingScrollTouchButtonsBuilder__clinit)
    local this : i64 = (jnew (deref jcid_BuildingScrollTouchButtonsBuilder) (deref jsize_BuildingScrollTouchButtonsBuilder))
    (BuildingScrollTouchButtonsBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingScrollTouchButtonsBuilder__m_getList_0 i64 -> i64
fn BuildingScrollTouchButtonsBuilder__m_getList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BuildingScrollTouchButtonsBuilder__uget_logUtil this) (jgetf_START (BuildingScrollTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (BuildingScrollTouchButtonsBuilder__uget_commonStrings this)))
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
        (jm_put_4__hSOSU (BuildingScrollTouchButtonsBuilder__uget_logUtil this) (jgetf_EXCEPTION (BuildingScrollTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (BuildingScrollTouchButtonsBuilder__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

