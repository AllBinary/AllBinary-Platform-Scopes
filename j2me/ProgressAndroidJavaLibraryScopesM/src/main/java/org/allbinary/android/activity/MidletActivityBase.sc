#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.android.activity
# jclass MidletActivityBase extends Activity implements GameFeatureListenerInterface GameInitializedListenerInterface SimpleProgressActivityInterface KeyInputViewCompositeInterface GenericMotionEventVerifyInterface
global MidletActivityBase__sinit = 0:i64
# jsig MidletActivityBase__clinit -> i64
fn MidletActivityBase__clinit ()
    returning i64
    if ((deref MidletActivityBase__sinit) != 0:i64)
        return 0:i64
    MidletActivityBase__sinit = 1:i64
    (Activity__clinit)
    return 0:i64
# jsig MidletActivityBase__initFields i64 -> i64
fn MidletActivityBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MidletActivityBase__init_0 i64 -> i64
fn MidletActivityBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Activity__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MidletActivityBase__initFields this)
# jsig MidletActivityBase__new_0 -> i64
fn MidletActivityBase__new_0 ()
    returning i64
    (MidletActivityBase__clinit)
    local this : i64 = (jnew (deref jcid_MidletActivityBase) (deref jsize_MidletActivityBase))
    (MidletActivityBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MidletActivityBase__m_onGameFeatureChange_1__pO__xGameFeatureEvent i64 i64 -> i64
fn MidletActivityBase__m_onGameFeatureChange_1__pO__xGameFeatureEvent (this p_gameFeatureEvent)
    returning i64
    let this = (jI this)
    let p_gameFeatureEvent = (jI p_gameFeatureEvent)
    local l_gameFeatureEvent : i64 = p_gameFeatureEvent
    return 0:i64
# jsig MidletActivityBase__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn MidletActivityBase__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    return 0:i64
# jsig MidletActivityBase__m_onGameInitialized_1__pO__xGameInitializedEvent i64 i64 -> i64
fn MidletActivityBase__m_onGameInitialized_1__pO__xGameInitializedEvent (this p_gameInitializedEvent)
    returning i64
    let this = (jI this)
    let p_gameInitializedEvent = (jI p_gameInitializedEvent)
    local l_gameInitializedEvent : i64 = p_gameInitializedEvent
    return 0:i64
# jsig MidletActivityBase__m_onSetProgress_2__pIS i64 i64 i64 -> i64
fn MidletActivityBase__m_onSetProgress_2__pIS (this p_value p_text)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    return 0:i64
# jsig MidletActivityBase__m_onDismissProgress_1__pA__xintA i64 i64 -> i64
fn MidletActivityBase__m_onDismissProgress_1__pA__xintA (this p_animationSequence)
    returning i64
    let this = (jI this)
    let p_animationSequence = (jI p_animationSequence)
    local l_animationSequence : i64 = p_animationSequence
    return 0:i64
# jsig MidletActivityBase__m_onShowProgress_2__pZA__xboolean_intA i64 i64 i64 -> i64
fn MidletActivityBase__m_onShowProgress_2__pZA__xboolean_intA (this p_indeterminate p_animationSequence)
    returning i64
    let this = (jI this)
    let p_indeterminate = (jI p_indeterminate)
    let p_animationSequence = (jI p_animationSequence)
    local l_indeterminate : i64 = p_indeterminate
    local l_animationSequence : i64 = p_animationSequence
    return 0:i64
# jsig MidletActivityBase__m_getRootView_0 i64 -> i64
fn MidletActivityBase__m_getRootView_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MidletActivityBase__m_getView_0 i64 -> i64
fn MidletActivityBase__m_getView_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MidletActivityBase__m_setKeyInputView_1__pO__xView i64 i64 -> i64
fn MidletActivityBase__m_setKeyInputView_1__pO__xView (this p_keyInputView)
    returning i64
    let this = (jI this)
    let p_keyInputView = (jI p_keyInputView)
    local l_keyInputView : i64 = p_keyInputView
    return 0:i64
# jsig MidletActivityBase__m_onGenericMotionEvent_1__pO__xMotionEvent i64 i64 -> i64
fn MidletActivityBase__m_onGenericMotionEvent_1__pO__xMotionEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

