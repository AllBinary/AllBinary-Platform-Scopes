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
# jclass BasicProbabilityAIDataFactory extends Object
global BasicProbabilityAIDataFactory__sinit = 0:i64
# jsig BasicProbabilityAIDataFactory__clinit -> i64
fn BasicProbabilityAIDataFactory__clinit ()
    returning i64
    if ((deref BasicProbabilityAIDataFactory__sinit) != 0:i64)
        return 0:i64
    BasicProbabilityAIDataFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicProbabilityAIDataFactory__initFields i64 -> i64
fn BasicProbabilityAIDataFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicProbabilityAIDataFactory__init_0 i64 -> i64
fn BasicProbabilityAIDataFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicProbabilityAIDataFactory__initFields this)
# jsig BasicProbabilityAIDataFactory__new_0 -> i64
fn BasicProbabilityAIDataFactory__new_0 ()
    returning i64
    (BasicProbabilityAIDataFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicProbabilityAIDataFactory) (deref jsize_BasicProbabilityAIDataFactory))
    (BasicProbabilityAIDataFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicProbabilityAIDataFactory__m_getInstance_0 i64 -> i64
fn BasicProbabilityAIDataFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    local l_likelyhoodIntegerArray : i64 = (jr_newArray2 (ji ((Canvas__sget_KEY_NUM9) + 1:i64)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_UP)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_UP)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_DOWN)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_DOWN)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 14:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_LEFT)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 14:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_LEFT)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 18:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_RIGHT)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 18:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_RIGHT)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 22:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_KEY_NUM7)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 22:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_KEY_NUM7)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 26:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_KEY_NUM9)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 26:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_KEY_NUM9)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 30:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_KEY_NUM1)) 0:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 30:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_likelyhoodIntegerArray) (Canvas__sget_KEY_NUM1)) 1:i64 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 40:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_repeatLikelyhoodIntegerArray : i64 = (jr_newArray (ji ((Canvas__sget_KEY_NUM9) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_UP) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_DOWN) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_LEFT) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_RIGHT) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_KEY_NUM7) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_KEY_NUM9) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_repeatLikelyhoodIntegerArray) (Canvas__sget_KEY_NUM1) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputProbability : i64 = (InputProbability__new_4 (deref l_likelyhoodIntegerArray) (deref l_repeatLikelyhoodIntegerArray) 42:i64 (NoTimeDelayHelper__sget_SINGLETON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toHashtable_0 (deref l_inputProbability))

