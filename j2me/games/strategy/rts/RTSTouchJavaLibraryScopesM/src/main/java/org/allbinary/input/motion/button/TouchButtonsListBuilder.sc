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
# jclass TouchButtonsListBuilder extends BaseTouchInput
# jfield TouchButtonsListBuilder baseTouchInputList
global TouchButtonsListBuilder__sinit = 0:i64
# jsig TouchButtonsListBuilder__clinit -> i64
fn TouchButtonsListBuilder__clinit ()
    returning i64
    if ((deref TouchButtonsListBuilder__sinit) != 0:i64)
        return 0:i64
    TouchButtonsListBuilder__sinit = 1:i64
    (BaseTouchInput__clinit)
    return 0:i64
# jsig TouchButtonsListBuilder__initFields i64 -> i64
fn TouchButtonsListBuilder__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonsListBuilder__uset_baseTouchInputList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsListBuilder__init_0 i64 -> i64
fn TouchButtonsListBuilder__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseTouchInput__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchButtonsListBuilder__initFields this)
# jsig TouchButtonsListBuilder__new_0 -> i64
fn TouchButtonsListBuilder__new_0 ()
    returning i64
    (TouchButtonsListBuilder__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonsListBuilder) (deref jsize_TouchButtonsListBuilder))
    (TouchButtonsListBuilder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonsListBuilder__m_addList_1__pO__xBasicArrayList i64 i64 -> i64
fn TouchButtonsListBuilder__m_addList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (TouchButtonsListBuilder__uget_baseTouchInputList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_baseTouchInput : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66811 : bool = true
    loop ()
        if (not (deref jfirst_N66811))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66811 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_baseTouchInput = (jm_get_1__hI (TouchButtonsListBuilder__uget_baseTouchInputList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hU (deref l_list) (jm_getList_0 (deref l_baseTouchInput)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsListBuilder__m_add_1__pO__xBaseTouchInput i64 i64 -> i64
fn TouchButtonsListBuilder__m_add_1__pO__xBaseTouchInput (this p_baseTouchInput)
    returning i64
    let this = (jI this)
    let p_baseTouchInput = (jI p_baseTouchInput)
    local l_baseTouchInput : i64 = p_baseTouchInput
    (jm_add_1__hO__xBaseTouchInput (TouchButtonsListBuilder__uget_baseTouchInputList this) (deref l_baseTouchInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

