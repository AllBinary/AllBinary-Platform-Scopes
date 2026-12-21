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
# jpackage org.allbinary.game.input
# jclass GameInputProcessorComposite extends PlayerGameInput
# jfield GameInputProcessorComposite name gameInputProcessorInterface NAME_LABEL
global GameInputProcessorComposite__sinit = 0:i64
# jsig GameInputProcessorComposite__clinit -> i64
fn GameInputProcessorComposite__clinit ()
    returning i64
    if ((deref GameInputProcessorComposite__sinit) != 0:i64)
        return 0:i64
    GameInputProcessorComposite__sinit = 1:i64
    (PlayerGameInput__clinit)
    return 0:i64
# jsig GameInputProcessorComposite__initFields i64 -> i64
fn GameInputProcessorComposite__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputProcessorComposite__uset_NAME_LABEL this (jr_str " GameInputProcessorInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputProcessorComposite__init_2 i64 i64 i64 -> i64
fn GameInputProcessorComposite__init_2 (this p_name p_gameInputProcessorInterface)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_gameInputProcessorInterface = (jI p_gameInputProcessorInterface)
    local l_name : i64 = p_name
    local l_gameInputProcessorInterface : i64 = p_gameInputProcessorInterface
    (PlayerGameInput__init_3 this (BasicArrayListD__new_0) (BasicArrayListD__new_0) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessorComposite__initFields this)
    (GameInputProcessorComposite__uset_name this (deref l_name))
    (GameInputProcessorComposite__uset_gameInputProcessorInterface this (deref l_gameInputProcessorInterface))
    return 0:i64
# jsig GameInputProcessorComposite__new_2 i64 i64 -> i64
fn GameInputProcessorComposite__new_2 (p_name p_gameInputProcessorInterface)
    returning i64
    let p_name = (jI p_name)
    let p_gameInputProcessorInterface = (jI p_gameInputProcessorInterface)
    (GameInputProcessorComposite__clinit)
    local this : i64 = (jnew (deref jcid_GameInputProcessorComposite) (deref jsize_GameInputProcessorComposite))
    (GameInputProcessorComposite__init_2 (deref this) p_name p_gameInputProcessorInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputProcessorComposite__m_update_0 i64 -> i64
fn GameInputProcessorComposite__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_list : i64 = (jm_getGameKeyEventList_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_onInput_1__hO__xBasicArrayList (GameInputProcessorComposite__uget_gameInputProcessorInterface this) (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameInputProcessorComposite__uget_logUtil this) (jgetf_EXCEPTION (GameInputProcessorComposite__uget_commonStrings this)) this (jgetf_UPDATE (GameInputProcessorComposite__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputProcessorComposite__m_toString_0 i64 -> i64
fn GameInputProcessorComposite__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (PlayerGameInput__m_toString_0 this)) (GameInputProcessorComposite__uget_NAME_LABEL this)) (GameInputProcessorComposite__uget_name this)))

