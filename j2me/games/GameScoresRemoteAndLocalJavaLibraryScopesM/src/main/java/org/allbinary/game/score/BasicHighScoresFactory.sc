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
# jclass BasicHighScoresFactory extends HighScoresBase
# jfield BasicHighScoresFactory logUtil abeClientInformation softwareInformation highScoresArray TOP SCORES PERSONAL_HIGH_SCORES WORLD_TOP_SCORES FETCH
global BasicHighScoresFactory__sinit = 0:i64
# jsig BasicHighScoresFactory__clinit -> i64
fn BasicHighScoresFactory__clinit ()
    returning i64
    if ((deref BasicHighScoresFactory__sinit) != 0:i64)
        return 0:i64
    BasicHighScoresFactory__sinit = 1:i64
    (HighScoresBase__clinit)
    return 0:i64
# jsig BasicHighScoresFactory__initFields i64 -> i64
fn BasicHighScoresFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicHighScoresFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__uset_highScoresArray this (jr_newArray 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__uset_TOP this (jr_str "Top"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__uset_SCORES this (jr_str "Scores"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__uset_PERSONAL_HIGH_SCORES this (jr_str "Personal Top Scores"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__uset_WORLD_TOP_SCORES this (jr_str "World Top Scores"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__uset_FETCH this (jr_str "fetchHighScores"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHighScoresFactory__init_2 i64 i64 i64 -> i64
fn BasicHighScoresFactory__init_2 (this p_abeClientInformation p_softwareInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_softwareInformation = (jI p_softwareInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_softwareInformation : i64 = p_softwareInformation
    (HighScoresBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory__initFields this)
    (BasicHighScoresFactory__uset_abeClientInformation this (deref l_abeClientInformation))
    (BasicHighScoresFactory__uset_softwareInformation this (deref l_softwareInformation))
    return 0:i64
# jsig BasicHighScoresFactory__new_2 i64 i64 -> i64
fn BasicHighScoresFactory__new_2 (p_abeClientInformation p_softwareInformation)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_softwareInformation = (jI p_softwareInformation)
    (BasicHighScoresFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicHighScoresFactory) (deref jsize_BasicHighScoresFactory))
    (BasicHighScoresFactory__init_2 (deref this) p_abeClientInformation p_softwareInformation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicHighScoresFactory__m_fetchHighScores_2__pOO__xGameInfo_HighScoresResultsListener i64 i64 i64 -> i64
fn BasicHighScoresFactory__m_fetchHighScores_2__pOO__xGameInfo_HighScoresResultsListener (this p_gameInfo p_highScoresResultsListener)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    let p_highScoresResultsListener = (jI p_highScoresResultsListener)
    local l_gameInfo : i64 = p_gameInfo
    local l_highScoresResultsListener : i64 = p_highScoresResultsListener
    (jm_putF_3__hSOS (BasicHighScoresFactory__uget_logUtil this) (jr_str "Getting Remote/Local HighScores") this (BasicHighScoresFactory__uget_FETCH this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fetchHighScoresPreload_3__hOOZ__xGameInfo_HighScoresResultsListener_boolean this (deref l_gameInfo) (deref l_highScoresResultsListener) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHighScoresFactory__m_fetchHighScoresPreload_3__pOOZ__xGameInfo_HighScoresResultsListener_boolean i64 i64 i64 i64 -> i64
fn BasicHighScoresFactory__m_fetchHighScoresPreload_3__pOOZ__xGameInfo_HighScoresResultsListener_boolean (this p_gameInfo p_highScoresResultsListener p_preload)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    let p_highScoresResultsListener = (jI p_highScoresResultsListener)
    let p_preload = (jI p_preload)
    local l_gameInfo : i64 = p_gameInfo
    local l_highScoresResultsListener : i64 = p_highScoresResultsListener
    local l_preload : i64 = p_preload
    (jm_runTask_1__hO__xARunnable (SecondaryThreadPool__s_getInstance_0) (BasicHighScoresFactory_1__new_4 this (deref l_gameInfo) (deref l_preload) (deref l_highScoresResultsListener)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHighScoresFactory__m_createHighScoresHelper_0 i64 -> i64
fn BasicHighScoresFactory__m_createHighScoresHelper_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresHelper2__new_0)
# jsig BasicHighScoresFactory__s_loaded_1__pI i64 -> i64
fn BasicHighScoresFactory__s_loaded_1__pI (p_index2)
    returning i64
    let p_index2 = (jI p_index2)
    (BasicHighScoresFactory__clinit)
    local l_index2 : i64 = p_index2
    if (jt (jb ((deref l_index2) >= 0:i64)))
        return 1:i64
    return 0:i64
# jclass BasicHighScoresFactory_1 extends ARunnable
# jfield BasicHighScoresFactory_1 jouter c_gameInfo c_preload c_highScoresResultsListener
# jouter BasicHighScoresFactory_1 BasicHighScoresFactory
# jsig BasicHighScoresFactory_1__clinit -> i64
fn BasicHighScoresFactory_1__clinit ()
    returning i64
    return 0:i64
# jsig BasicHighScoresFactory_1__initFields i64 -> i64
fn BasicHighScoresFactory_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicHighScoresFactory_1__new_4 i64 i64 i64 i64 -> i64
fn BasicHighScoresFactory_1__new_4 (p_jouter p_c_gameInfo p_c_preload p_c_highScoresResultsListener)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_gameInfo = (jI p_c_gameInfo)
    let p_c_preload = (jI p_c_preload)
    let p_c_highScoresResultsListener = (jI p_c_highScoresResultsListener)
    local this : i64 = (jnew (deref jcid_BasicHighScoresFactory_1) (deref jsize_BasicHighScoresFactory_1))
    (BasicHighScoresFactory_1__uset_jouter (deref this) p_jouter)
    (BasicHighScoresFactory_1__uset_c_gameInfo (deref this) p_c_gameInfo)
    (BasicHighScoresFactory_1__uset_c_preload (deref this) p_c_preload)
    (BasicHighScoresFactory_1__uset_c_highScoresResultsListener (deref this) p_c_highScoresResultsListener)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresFactory_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicHighScoresFactory_1__m_run_0 i64 -> i64
fn BasicHighScoresFactory_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_putF_3__hSOS (deref l_logUtil) (jgetf_START (BasicHighScoresFactory_1__uget_commonStrings this)) this (BasicHighScoresFactory_1__uget_FETCH this))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (BasicHighScoresFactory_1__uget_highScoresArray this) 0:i64 (RecordStoreHighScores__s_getInstance_6__hOOSSSO__xAbeClientInformationInterface_GameInfo_String_String_String_ScoreComparator (BasicHighScoresFactory_1__uget_abeClientInformation this) (BasicHighScoresFactory_1__uget_c_gameInfo this) (BasicHighScoresFactory_1__uget_TOP this) (BasicHighScoresFactory_1__uget_PERSONAL_HIGH_SCORES this) (BasicHighScoresFactory_1__uget_SCORES this) (ScoreComparator__new_1 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameType : i64 = (jm_getGameType_0 (BasicHighScoresFactory_1__uget_c_gameInfo this))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameTypeFactory : i64 = (GameTypeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_gameInfo2 : i64 = (BasicHighScoresFactory_1__uget_c_gameInfo this)
        if (jt (jb ((jt (jb ((deref l_gameType) == (jgetf_SINGLE_PLAYER (deref l_gameTypeFactory))))) or (jt (jb ((deref l_gameType) == (jgetf_BOT (deref l_gameTypeFactory))))))))
            l_gameInfo2 = (jgetf_SINGLE_PLAYER_SERVER (BasicHighScoresGameInfoFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_gameType) == (jgetf_MULTI_PLAYER (deref l_gameTypeFactory)))))
                l_gameInfo2 = (jgetf_MULTI_PLAYER_SERVER (BasicHighScoresGameInfoFactory__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jr_aset (BasicHighScoresFactory_1__uget_highScoresArray this) 1:i64 (RemoteHighScores__s_getInstancePreload_7__hOOOSSUZ (BasicHighScoresFactory_1__uget_abeClientInformation this) (BasicHighScoresFactory_1__uget_softwareInformation this) (deref l_gameInfo2) (BasicHighScoresFactory_1__uget_WORLD_TOP_SCORES this) (BasicHighScoresFactory_1__uget_SCORES this) (jgetf_FALSE (BooleanFactory__s_getInstance_0)) (BasicHighScoresFactory_1__uget_c_preload this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (deref l_logUtil) (jgetf_END (BasicHighScoresFactory_1__uget_commonStrings this)) this (BasicHighScoresFactory_1__uget_FETCH this))
        if ((deref jexc) != 0:i64)
            break;
        (jsetf_highScoresArray (LastFetchHighScoresFactory__s_getInstance_0) (BasicHighScoresFactory_1__uget_highScoresArray this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setHighScoresArray_1__hA__xHighScoresA (BasicHighScoresFactory_1__uget_c_highScoresResultsListener this) (BasicHighScoresFactory_1__uget_highScoresArray this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (BasicHighScoresFactory_1__uget_commonStrings this)) this (BasicHighScoresFactory_1__uget_FETCH this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

