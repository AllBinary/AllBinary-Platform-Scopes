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
# jpackage org.allbinary.game.ag.ai.tactical
# jclass BasicRandomAI extends BasicAI
# jfield BasicRandomAI i_random inputProbability visitor keyArray myRandomFactory
global BasicRandomAI__sinit = 0:i64
# jsig BasicRandomAI__clinit -> i64
fn BasicRandomAI__clinit ()
    returning i64
    if ((deref BasicRandomAI__sinit) != 0:i64)
        return 0:i64
    BasicRandomAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig BasicRandomAI__initFields i64 -> i64
fn BasicRandomAI__initFields (this)
    returning i64
    let this = (jI this)
    (BasicRandomAI__uset_i_random this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicRandomAI__uset_keyArray this (do (let ja1 = (jr_newArray 7:i64)) (jr_aput ja1 0:i64 (Canvas__sget_UP)) (jr_aput ja1 1:i64 (Canvas__sget_DOWN)) (jr_aput ja1 2:i64 (Canvas__sget_LEFT)) (jr_aput ja1 3:i64 (Canvas__sget_RIGHT)) (jr_aput ja1 4:i64 (Canvas__sget_KEY_NUM1)) (jr_aput ja1 5:i64 (Canvas__sget_KEY_NUM7)) (jr_aput ja1 6:i64 (Canvas__sget_KEY_NUM9)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicRandomAI__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicRandomAI__init_4 i64 i64 i64 i64 i64 -> i64
fn BasicRandomAI__init_4 (this p_ownerLayerInterface p_gameInput p_inputProbability p_visitor)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    let p_inputProbability = (jI p_inputProbability)
    let p_visitor = (jI p_visitor)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_inputProbability : i64 = p_inputProbability
    local l_visitor : i64 = p_visitor
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicRandomAI__initFields this)
    (BasicRandomAI__uset_inputProbability this (deref l_inputProbability))
    (BasicRandomAI__uset_visitor this (deref l_visitor))
    return 0:i64
# jsig BasicRandomAI__new_4 i64 i64 i64 i64 -> i64
fn BasicRandomAI__new_4 (p_ownerLayerInterface p_gameInput p_inputProbability p_visitor)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    let p_inputProbability = (jI p_inputProbability)
    let p_visitor = (jI p_visitor)
    (BasicRandomAI__clinit)
    local this : i64 = (jnew (deref jcid_BasicRandomAI) (deref jsize_BasicRandomAI))
    (BasicRandomAI__init_4 (deref this) p_ownerLayerInterface p_gameInput p_inputProbability p_visitor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicRandomAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn BasicRandomAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jm_isTime_1__hL (jm_getTimeDelayHelper_0 (BasicRandomAI__uget_inputProbability this)) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        (BasicRandomAI__uset_i_random this (jm_getAbsoluteNextInt_1__hI (BasicRandomAI__uget_myRandomFactory this) (jm_getMax_0 (BasicRandomAI__uget_inputProbability this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_repeat : i64 = 0:i64
        local l_repeatLikelyhoodIntegerArray : i64 = (jm_getRepeatLikelyhoodIntegerArray_0 (BasicRandomAI__uget_inputProbability this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getLastKey_0 this) != -1:i64))) and (jt (jb ((jm_intValue_0 (jr_aget (deref l_repeatLikelyhoodIntegerArray) (jm_getLastKey_0 this))) >= (BasicRandomAI__uget_i_random this)))))))
            l_repeat = 1:i64
            _;
        if (jt (jnot (deref l_repeat)))
            local l_likelyhoodIntegerArray : i64 = (jm_getLikelyhoodIntegerArray_0 (BasicRandomAI__uget_inputProbability this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (BasicRandomAI__uset_i_random this (jm_getAbsoluteNextInt_1__hI (BasicRandomAI__uget_myRandomFactory this) (jm_getMax_0 (BasicRandomAI__uget_inputProbability this))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_size : i64 = (jr_alen (BasicRandomAI__uget_keyArray this))
            local l_likelyhoodIntegerKeyArray : i64 = 0:i64
            local l_index : i64 = 0:i64
            local jfirst_N78315 : bool = true
            loop ()
                if (not (deref jfirst_N78315))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N78315 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_key : i64 = (jr_aget (BasicRandomAI__uget_keyArray this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                l_likelyhoodIntegerKeyArray = (jr_aget (deref l_likelyhoodIntegerArray) (deref l_key))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((jr_alen (deref l_likelyhoodIntegerArray)) >= (deref l_key)))) and (jt (jb ((jr_aget (deref l_likelyhoodIntegerKeyArray) 0:i64) != 0:i64))))))
                    if (jt (jb ((jt (jb ((BasicRandomAI__uget_i_random this) >= (jm_intValue_0 (jr_aget (deref l_likelyhoodIntegerKeyArray) 0:i64))))) and (jt (jb ((BasicRandomAI__uget_i_random this) < (jm_intValue_0 (jr_aget (deref l_likelyhoodIntegerKeyArray) 1:i64))))))))
                        (jm_setLastKey_1__hI this (deref l_key))
                        if ((deref jexc) != 0:i64)
                            break;
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_visit_1__hO (BasicRandomAI__uget_visitor this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

