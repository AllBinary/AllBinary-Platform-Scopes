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
# jpackage org.allbinary.game.score
# jclass ScoreComparator extends Object implements RecordComparator
# jfield ScoreComparator logUtil isHighestBest
global ScoreComparator__sinit = 0:i64
# jsig ScoreComparator__clinit -> i64
fn ScoreComparator__clinit ()
    returning i64
    if ((deref ScoreComparator__sinit) != 0:i64)
        return 0:i64
    ScoreComparator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ScoreComparator__initFields i64 -> i64
fn ScoreComparator__initFields (this)
    returning i64
    let this = (jI this)
    (ScoreComparator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScoreComparator__init_1 i64 i64 -> i64
fn ScoreComparator__init_1 (this p_isHighestBest)
    returning i64
    let this = (jI this)
    let p_isHighestBest = (jI p_isHighestBest)
    local l_isHighestBest : i64 = p_isHighestBest
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScoreComparator__initFields this)
    (ScoreComparator__uset_isHighestBest this (deref l_isHighestBest))
    return 0:i64
# jsig ScoreComparator__new_1 i64 -> i64
fn ScoreComparator__new_1 (p_isHighestBest)
    returning i64
    let p_isHighestBest = (jI p_isHighestBest)
    (ScoreComparator__clinit)
    local this : i64 = (jnew (deref jcid_ScoreComparator) (deref jsize_ScoreComparator))
    (ScoreComparator__init_1 (deref this) p_isHighestBest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScoreComparator__m_getBestScore_0 i64 -> i64
fn ScoreComparator__m_getBestScore_0 (this)
    returning i64
    let this = (jI this)
    return (do (if (jt (ScoreComparator__uget_isHighestBest this)) (Long__sget_MAX_VALUE)) (else 0:i64))
# jsig ScoreComparator__m_compare_2__pAA__xbyteA_byteA i64 i64 i64 -> i64
fn ScoreComparator__m_compare_2__pAA__xbyteA_byteA (this p_recordOne p_recordTwo)
    returning i64
    let this = (jI this)
    let p_recordOne = (jI p_recordOne)
    let p_recordTwo = (jI p_recordTwo)
    local l_recordOne : i64 = p_recordOne
    local l_recordTwo : i64 = p_recordTwo
    local l_byteArrayInputStreamOne : i64 = (ByteArrayInputStream__new_1 (deref l_recordOne))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStreamOne : i64 = (DataInputStream__new_1 (deref l_byteArrayInputStreamOne))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_byteArrayInputStreamTwo : i64 = (ByteArrayInputStream__new_1 (deref l_recordTwo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStreamTwo : i64 = (DataInputStream__new_1 (deref l_byteArrayInputStreamTwo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scoreOne : i64 = 0:i64
    local l_scoreTwo : i64 = 0:i64
    loop ()
        (jm_readUTF_0 (deref l_inputStreamOne))
        if ((deref jexc) != 0:i64)
            break;
        (jm_readUTF_0 (deref l_inputStreamTwo))
        if ((deref jexc) != 0:i64)
            break;
        l_scoreOne = (jm_readLong_0 (deref l_inputStreamOne))
        if ((deref jexc) != 0:i64)
            break;
        l_scoreTwo = (jm_readLong_0 (deref l_inputStreamTwo))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_EOFException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (ScoreComparator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "compare") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (ScoreComparator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "compare") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (ScoreComparator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "compare") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (ScoreComparator__uget_isHighestBest this))
        return (jm_getHighTooLow_2__hLL this (deref l_scoreOne) (deref l_scoreTwo))
    else
        return (jm_getLowTooHigh_2__hLL this (deref l_scoreOne) (deref l_scoreTwo))
# jsig ScoreComparator__m_getHighTooLow_2__pLL i64 i64 i64 -> i64
fn ScoreComparator__m_getHighTooLow_2__pLL (this p_scoreOne p_scoreTwo)
    returning i64
    let this = (jI this)
    let p_scoreOne = (jI p_scoreOne)
    let p_scoreTwo = (jI p_scoreTwo)
    local l_scoreOne : i64 = p_scoreOne
    local l_scoreTwo : i64 = p_scoreTwo
    if (jt (jb ((deref l_scoreOne) > (deref l_scoreTwo))))
        return (RecordComparator__sget_PRECEDES)
    else
        if (jt (jb ((deref l_scoreOne) < (deref l_scoreTwo))))
            return (RecordComparator__sget_FOLLOWS)
        else
            return (RecordComparator__sget_EQUIVALENT)
# jsig ScoreComparator__m_getLowTooHigh_2__pLL i64 i64 i64 -> i64
fn ScoreComparator__m_getLowTooHigh_2__pLL (this p_scoreOne p_scoreTwo)
    returning i64
    let this = (jI this)
    let p_scoreOne = (jI p_scoreOne)
    let p_scoreTwo = (jI p_scoreTwo)
    local l_scoreOne : i64 = p_scoreOne
    local l_scoreTwo : i64 = p_scoreTwo
    if (jt (jb ((deref l_scoreOne) < (deref l_scoreTwo))))
        return (RecordComparator__sget_PRECEDES)
    else
        if (jt (jb ((deref l_scoreOne) > (deref l_scoreTwo))))
            return (RecordComparator__sget_FOLLOWS)
        else
            return (RecordComparator__sget_EQUIVALENT)

