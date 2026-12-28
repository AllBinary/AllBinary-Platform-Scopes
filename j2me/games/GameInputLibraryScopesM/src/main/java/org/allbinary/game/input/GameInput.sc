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
# jclass GameInput extends Object
# jfield GameInput lockObject logUtil commonStrings gameKeyEventList removalGameKeyEventList isRemoveDuplicateKeyPresses
global GameInput__sinit = 0:i64
# jsig GameInput__clinit -> i64
fn GameInput__clinit ()
    returning i64
    if ((deref GameInput__sinit) != 0:i64)
        return 0:i64
    GameInput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInput__initFields i64 -> i64
fn GameInput__initFields (this)
    returning i64
    let this = (jI this)
    (GameInput__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInput__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInput__init_2 i64 i64 i64 -> i64
fn GameInput__init_2 (this p_gameKeyEventList p_removalGameKeyEventList)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_removalGameKeyEventList = (jI p_removalGameKeyEventList)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_removalGameKeyEventList : i64 = p_removalGameKeyEventList
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInput__initFields this)
    (GameInput__uset_gameKeyEventList this (deref l_gameKeyEventList))
    (GameInput__uset_removalGameKeyEventList this (deref l_removalGameKeyEventList))
    (GameInput__uset_isRemoveDuplicateKeyPresses this (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_REMOVE_DUPLICATE_KEY_PRESSES (InputFeatureFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInput__new_2 i64 i64 -> i64
fn GameInput__new_2 (p_gameKeyEventList p_removalGameKeyEventList)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_removalGameKeyEventList = (jI p_removalGameKeyEventList)
    (GameInput__clinit)
    local this : i64 = (jnew (deref jcid_GameInput) (deref jsize_GameInput))
    (GameInput__init_2 (deref this) p_gameKeyEventList p_removalGameKeyEventList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInput__m_add_1__pO__xGameKeyEvent i64 i64 -> i64
fn GameInput__m_add_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    if (jt (jb ((jt (GameInput__uget_isRemoveDuplicateKeyPresses this)) and (jt (jm_contains_1__hO__xGameKeyEvent (GameInput__uget_gameKeyEventList this) (deref l_gameKeyEvent))))))
        return 0:i64
    if (jt (jb ((deref l_gameKeyEvent) != 0:i64)))
        (jm_add_1__hO__xGameKeyEvent (GameInput__uget_gameKeyEventList this) (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (GameInput__uget_logUtil this) (jr_str "Danger Passed Null GameKeyEvent") this (jgetf_ADD (GameInput__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameInput__m_addForRemoval_1__pO__xGameKeyEvent i64 i64 -> i64
fn GameInput__m_addForRemoval_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_add_1__hO__xGameKeyEvent (GameInput__uget_removalGameKeyEventList this) (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInput__m_isForRemoval_1__pO__xGameKeyEvent i64 i64 -> i64
fn GameInput__m_isForRemoval_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return (jm_contains_1__hO__xGameKeyEvent (GameInput__uget_removalGameKeyEventList this) (deref l_gameKeyEvent))
# jsig GameInput__m_clear_0 i64 -> i64
fn GameInput__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (GameInput__uget_gameKeyEventList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInput__m_removeNonAIInputGameKeyEvents_0 i64 -> i64
fn GameInput__m_removeNonAIInputGameKeyEvents_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (GameInput__uget_gameKeyEventList this)
    local l_gameKeyEvent : i64 = 0:i64
    local l_index : i64 = (jm_size_0 (deref l_list))
    local jfirst_N68054 : bool = true
    loop ()
        jfirst_N68054 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_gameKeyEvent = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getSourceId_0 (deref l_gameKeyEvent)) != 1:i64)))
            (jm_removeAt_1__hI (deref l_list) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInput__m_update_0 i64 -> i64
fn GameInput__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_removeList : i64 = (GameInput__uget_removalGameKeyEventList this)
    local l_list : i64 = (GameInput__uget_gameKeyEventList this)
    local l_size : i64 = (jm_size_0 (deref l_removeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68415 : bool = true
    loop ()
        if (not (deref jfirst_N68415))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68415 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jr_aget (jgetf_objectArray (deref l_removeList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = (jm_size_0 (deref l_list))
        local jfirst_N68478 : bool = true
        loop ()
            jfirst_N68478 = false
            if (not (jt (jb ((do (l_index2 = (ji ((deref l_index2) - 1:i64))) (deref l_index2)) >= 0:i64))))
                break;
            if (jt (jb ((jr_aget (jgetf_objectArray (deref l_list)) (deref l_index2)) == (deref l_anyType))))
                (jm_removeAt_1__hI (deref l_list) (deref l_index2))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_removeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInput__m_getRemovalGameKeyEventList_0 i64 -> i64
fn GameInput__m_getRemovalGameKeyEventList_0 (this)
    returning i64
    let this = (jI this)
    return (GameInput__uget_removalGameKeyEventList this)
# jsig GameInput__m_getGameKeyEventList_0 i64 -> i64
fn GameInput__m_getGameKeyEventList_0 (this)
    returning i64
    let this = (jI this)
    return (GameInput__uget_gameKeyEventList this)

