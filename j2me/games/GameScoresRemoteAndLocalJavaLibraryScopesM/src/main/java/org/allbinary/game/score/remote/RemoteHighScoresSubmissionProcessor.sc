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
# jpackage org.allbinary.game.score.remote
# jclass RemoteHighScoresSubmissionProcessor extends Object implements RemoteHighScoresSubmissionProcessorInterface
# jfield RemoteHighScoresSubmissionProcessor logUtil commonStrings noCrypt
global RemoteHighScoresSubmissionProcessor__sinit = 0:i64
# jsig RemoteHighScoresSubmissionProcessor__clinit -> i64
fn RemoteHighScoresSubmissionProcessor__clinit ()
    returning i64
    if ((deref RemoteHighScoresSubmissionProcessor__sinit) != 0:i64)
        return 0:i64
    RemoteHighScoresSubmissionProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RemoteHighScoresSubmissionProcessor__initFields i64 -> i64
fn RemoteHighScoresSubmissionProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (RemoteHighScoresSubmissionProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresSubmissionProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresSubmissionProcessor__uset_noCrypt this (NoCrypt__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoteHighScoresSubmissionProcessor__init_0 i64 -> i64
fn RemoteHighScoresSubmissionProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresSubmissionProcessor__initFields this)
    return 0:i64
# jsig RemoteHighScoresSubmissionProcessor__new_0 -> i64
fn RemoteHighScoresSubmissionProcessor__new_0 ()
    returning i64
    (RemoteHighScoresSubmissionProcessor__clinit)
    local this : i64 = (jnew (deref jcid_RemoteHighScoresSubmissionProcessor) (deref jsize_RemoteHighScoresSubmissionProcessor))
    (RemoteHighScoresSubmissionProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteHighScoresSubmissionProcessor__m_process_3__pOOO__xRemoteHighScores_AbeClientInformationInterface_HighScore i64 i64 i64 i64 -> i64
fn RemoteHighScoresSubmissionProcessor__m_process_3__pOOO__xRemoteHighScores_AbeClientInformationInterface_HighScore (this p_remoteHighScores p_abeClientInformation p_highScore)
    returning i64
    let this = (jI this)
    let p_remoteHighScores = (jI p_remoteHighScores)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_highScore = (jI p_highScore)
    local l_remoteHighScores : i64 = p_remoteHighScores
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_highScore : i64 = p_highScore
    loop ()
        (jm_putF_3__hSOS (RemoteHighScoresSubmissionProcessor__uget_logUtil this) (jr_str "Begin Remote HighScores Submission") this (jgetf_PROCESS (RemoteHighScoresSubmissionProcessor__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameInfoData : i64 = (GameInfoData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_hashtable : i64 = (jm_toHashtable_0 (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putAll_2__hUO (HashtableUtil__s_getInstance_0) (jm_toHashtable_0 (jm_getGameInfo_0 (deref l_highScore))) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_CUSTOMER_USER_NAME (RemoteHighScoresData__s_getInstance_0)) (jr_str "None"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_DISPLAY_NAME (RemoteHighScoresData__s_getInstance_0)) (jm_getName_0 (deref l_highScore)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_SOFTWARE_INFORMATION (deref l_gameInfoData)) (jm_toString_0 (jm_getSoftwareInformation_0 (deref l_remoteHighScores))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_ASCENDING (deref l_remoteHighScores)) (jm_toString_0 (jm_getAscending_0 (deref l_remoteHighScores))))
        if ((deref jexc) != 0:i64)
            break;
        local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hUS (deref l_hashtable) (jgetf_ORIENTATION (deref l_displayInfoSingleton)) (jm_toStringb_1__hZ (BooleanFactory__s_getInstance_0) (jm_isPortrait_0 (deref l_displayInfoSingleton))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_GAME_CONFIGURATION (RemoteHighScoresData__s_getInstance_0)) (jm_toString_0 (GameConfigurationCentral__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashtable) (jgetf_SCORE (RemoteHighScoresData__s_getInstance_0)) (jr_strOfLong (jm_getScore_0 (deref l_highScore))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (XmlRpcAbeClient__sget_isOnline))
            local l_resultHashtable : i64 = (jm_get_2__hOO (XmlRpcRemoteHighScoresClient__new_3 (deref l_abeClientInformation) (jr_str "highscoresubmissionservicessl.php") (jr_str "HighScoreSubmissionService.process")) (deref l_hashtable) (RemoteHighScoresSubmissionProcessor__uget_noCrypt this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_update_1__hO__xABHashtable (deref l_remoteHighScores) (deref l_resultHashtable))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RemoteHighScoresSubmissionProcessor__uget_logUtil this) (jgetf_EXCEPTION (RemoteHighScoresSubmissionProcessor__uget_commonStrings this)) this (jgetf_PROCESS (RemoteHighScoresSubmissionProcessor__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

