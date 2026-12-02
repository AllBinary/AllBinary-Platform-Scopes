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
# jpackage org.allbinary.game.ag.ai
# jclass InputProbability extends Object
# jfield InputProbability likelyhoodIntegerArray repeatLikelyhoodIntegerArray max timeDelayHelper
global InputProbability__sinit = 0:i64
global InputProbability__sv_INPUT_PROBABILITY = 0:i64
# jsig InputProbability__sget_INPUT_PROBABILITY -> i64
fn InputProbability__sget_INPUT_PROBABILITY ()
    returning i64
    (InputProbability__clinit)
    return (deref InputProbability__sv_INPUT_PROBABILITY)
# jsig InputProbability__sset_INPUT_PROBABILITY i64 -> i64
fn InputProbability__sset_INPUT_PROBABILITY (v)
    returning i64
    let v = (jI v)
    (InputProbability__clinit)
    InputProbability__sv_INPUT_PROBABILITY = v
    return v
# jsig InputProbability__clinit -> i64
fn InputProbability__clinit ()
    returning i64
    if ((deref InputProbability__sinit) != 0:i64)
        return 0:i64
    InputProbability__sinit = 1:i64
    (Object__clinit)
    InputProbability__sv_INPUT_PROBABILITY = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 0:i64)
    return 0:i64
# jsig InputProbability__initFields i64 -> i64
fn InputProbability__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputProbability__init_4 i64 i64 i64 i64 i64 -> i64
fn InputProbability__init_4 (this p_likelyhoodIntegerArray p_repeatLikelyhoodIntegerArray p_max p_timeDelayHelper)
    returning i64
    let this = (jI this)
    let p_likelyhoodIntegerArray = (jI p_likelyhoodIntegerArray)
    let p_repeatLikelyhoodIntegerArray = (jI p_repeatLikelyhoodIntegerArray)
    let p_max = (jI p_max)
    let p_timeDelayHelper = (jI p_timeDelayHelper)
    local l_likelyhoodIntegerArray : i64 = p_likelyhoodIntegerArray
    local l_repeatLikelyhoodIntegerArray : i64 = p_repeatLikelyhoodIntegerArray
    local l_max : i64 = p_max
    local l_timeDelayHelper : i64 = p_timeDelayHelper
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputProbability__initFields this)
    (InputProbability__uset_likelyhoodIntegerArray this (deref l_likelyhoodIntegerArray))
    (InputProbability__uset_repeatLikelyhoodIntegerArray this (deref l_repeatLikelyhoodIntegerArray))
    (InputProbability__uset_max this (deref l_max))
    (InputProbability__uset_timeDelayHelper this (deref l_timeDelayHelper))
    return 0:i64
# jsig InputProbability__new_4 i64 i64 i64 i64 -> i64
fn InputProbability__new_4 (p_likelyhoodIntegerArray p_repeatLikelyhoodIntegerArray p_max p_timeDelayHelper)
    returning i64
    let p_likelyhoodIntegerArray = (jI p_likelyhoodIntegerArray)
    let p_repeatLikelyhoodIntegerArray = (jI p_repeatLikelyhoodIntegerArray)
    let p_max = (jI p_max)
    let p_timeDelayHelper = (jI p_timeDelayHelper)
    (InputProbability__clinit)
    local this : i64 = (jnew (deref jcid_InputProbability) (deref jsize_InputProbability))
    (InputProbability__init_4 (deref this) p_likelyhoodIntegerArray p_repeatLikelyhoodIntegerArray p_max p_timeDelayHelper)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputProbability__m_getLikelyhoodIntegerArray_0 i64 -> i64
fn InputProbability__m_getLikelyhoodIntegerArray_0 (this)
    returning i64
    let this = (jI this)
    return (InputProbability__uget_likelyhoodIntegerArray this)
# jsig InputProbability__m_getRepeatLikelyhoodIntegerArray_0 i64 -> i64
fn InputProbability__m_getRepeatLikelyhoodIntegerArray_0 (this)
    returning i64
    let this = (jI this)
    return (InputProbability__uget_repeatLikelyhoodIntegerArray this)
# jsig InputProbability__m_getMax_0 i64 -> i64
fn InputProbability__m_getMax_0 (this)
    returning i64
    let this = (jI this)
    return (InputProbability__uget_max this)
# jsig InputProbability__m_getTimeDelayHelper_0 i64 -> i64
fn InputProbability__m_getTimeDelayHelper_0 (this)
    returning i64
    let this = (jI this)
    return (InputProbability__uget_timeDelayHelper this)
# jsig InputProbability__m_toHashtable_0 i64 -> i64
fn InputProbability__m_toHashtable_0 (this)
    returning i64
    let this = (jI this)
    local l_hashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hOO (deref l_hashtable) (InputProbability__sget_INPUT_PROBABILITY) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)

