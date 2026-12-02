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
# jclass NumberInSameGroupSequence extends Object
# jfield NumberInSameGroupSequence NUMBER_ON_SAME_TEAM_SEQUENCE_ZERO NUMBER_ON_SAME_TEAM_SEQUENCE_ONE NUMBER_ON_SAME_TEAM_SEQUENCE_TWO NUMBER_ON_SAME_TEAM_SEQUENCE_THREE NUMBER_ON_SAME_TEAM_SEQUENCE_FOUR NUMBER_ON_SAME_TEAM_SEQUENCE_FIVE NUMBER_ON_SAME_TEAM_SEQUENCE_SIX NUMBER_ON_SAME_TEAM_SEQUENCE_SEVEN NUMBER_ON_SAME_TEAM_SEQUENCE_EIGHT NUMBER_ON_SAME_TEAM_SEQUENCE_NINE NUMBER_ON_SAME_TEAM_SEQUENCE
global NumberInSameGroupSequence__sinit = 0:i64
# jsig NumberInSameGroupSequence__clinit -> i64
fn NumberInSameGroupSequence__clinit ()
    returning i64
    if ((deref NumberInSameGroupSequence__sinit) != 0:i64)
        return 0:i64
    NumberInSameGroupSequence__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NumberInSameGroupSequence__initFields i64 -> i64
fn NumberInSameGroupSequence__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NumberInSameGroupSequence__s_getInstance_0 -> i64
fn NumberInSameGroupSequence__s_getInstance_0 ()
    returning i64
    (NumberInSameGroupSequence__clinit)
    return (NumberInSameGroupSequence__new_0)
# jsig NumberInSameGroupSequence__init_0 i64 -> i64
fn NumberInSameGroupSequence__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__initFields this)
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_ZERO this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 100:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_ONE this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 101:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_TWO this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 102:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_THREE this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 103:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_FOUR this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 104:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_FIVE this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 105:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_SIX this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 106:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_SEVEN this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 107:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_EIGHT this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 108:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE_NINE this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 109:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberInSameGroupSequence__uset_NUMBER_ON_SAME_TEAM_SEQUENCE this (do (let ja1 = (jr_newArray 9:i64)) (jr_aput ja1 0:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_ZERO this)) (jr_aput ja1 1:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_ONE this)) (jr_aput ja1 2:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_THREE this)) (jr_aput ja1 3:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_FOUR this)) (jr_aput ja1 4:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_FIVE this)) (jr_aput ja1 5:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_SIX this)) (jr_aput ja1 6:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_SEVEN this)) (jr_aput ja1 7:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_EIGHT this)) (jr_aput ja1 8:i64 (NumberInSameGroupSequence__uget_NUMBER_ON_SAME_TEAM_SEQUENCE_NINE this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberInSameGroupSequence__new_0 -> i64
fn NumberInSameGroupSequence__new_0 ()
    returning i64
    (NumberInSameGroupSequence__clinit)
    local this : i64 = (jnew (deref jcid_NumberInSameGroupSequence) (deref jsize_NumberInSameGroupSequence))
    (NumberInSameGroupSequence__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

