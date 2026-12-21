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
# jclass EndLevelNoBuildingSelectedTouchButtonsBuilder extends TouchButtonsListBuilder
# jfield EndLevelNoBuildingSelectedTouchButtonsBuilder logUtil
global EndLevelNoBuildingSelectedTouchButtonsBuilder__sinit = 0:i64
# jsig EndLevelNoBuildingSelectedTouchButtonsBuilder__clinit -> i64
fn EndLevelNoBuildingSelectedTouchButtonsBuilder__clinit ()
    returning i64
    if ((deref EndLevelNoBuildingSelectedTouchButtonsBuilder__sinit) != 0:i64)
        return 0:i64
    EndLevelNoBuildingSelectedTouchButtonsBuilder__sinit = 1:i64
    (TouchButtonsListBuilder__clinit)
    return 0:i64
# jsig EndLevelNoBuildingSelectedTouchButtonsBuilder__initFields i64 -> i64
fn EndLevelNoBuildingSelectedTouchButtonsBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (EndLevelNoBuildingSelectedTouchButtonsBuilder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EndLevelNoBuildingSelectedTouchButtonsBuilder__init_0 i64 -> i64
fn EndLevelNoBuildingSelectedTouchButtonsBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonsListBuilder__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EndLevelNoBuildingSelectedTouchButtonsBuilder__initFields this)
# jsig EndLevelNoBuildingSelectedTouchButtonsBuilder__new_0 -> i64
fn EndLevelNoBuildingSelectedTouchButtonsBuilder__new_0 ()
    returning i64
    (EndLevelNoBuildingSelectedTouchButtonsBuilder__clinit)
    local this : i64 = (jnew (deref jcid_EndLevelNoBuildingSelectedTouchButtonsBuilder) (deref jsize_EndLevelNoBuildingSelectedTouchButtonsBuilder))
    (EndLevelNoBuildingSelectedTouchButtonsBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EndLevelNoBuildingSelectedTouchButtonsBuilder__m_getList_0 i64 -> i64
fn EndLevelNoBuildingSelectedTouchButtonsBuilder__m_getList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (EndLevelNoBuildingSelectedTouchButtonsBuilder__uget_logUtil this) (jgetf_START (EndLevelNoBuildingSelectedTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (EndLevelNoBuildingSelectedTouchButtonsBuilder__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hU (deref l_list) (jm_getList_0 (BasicTouchButtonsBuilder__new_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hU (deref l_list) (jm_getList_0 (BuildingScrollTouchButtonsBuilder__new_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addList_1__hO__xBasicArrayList this (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (EndLevelNoBuildingSelectedTouchButtonsBuilder__uget_logUtil this) (jgetf_EXCEPTION (EndLevelNoBuildingSelectedTouchButtonsBuilder__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (EndLevelNoBuildingSelectedTouchButtonsBuilder__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

