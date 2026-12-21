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
# jclass RemoteHighScoresProcessor extends Object implements RemoteHighScoresProcessorInterface
# jfield RemoteHighScoresProcessor logUtil commonStrings noCrypt
global RemoteHighScoresProcessor__sinit = 0:i64
# jsig RemoteHighScoresProcessor__clinit -> i64
fn RemoteHighScoresProcessor__clinit ()
    returning i64
    if ((deref RemoteHighScoresProcessor__sinit) != 0:i64)
        return 0:i64
    RemoteHighScoresProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RemoteHighScoresProcessor__initFields i64 -> i64
fn RemoteHighScoresProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (RemoteHighScoresProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresProcessor__uset_noCrypt this (NoCrypt__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoteHighScoresProcessor__init_0 i64 -> i64
fn RemoteHighScoresProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScoresProcessor__initFields this)
    return 0:i64
# jsig RemoteHighScoresProcessor__new_0 -> i64
fn RemoteHighScoresProcessor__new_0 ()
    returning i64
    (RemoteHighScoresProcessor__clinit)
    local this : i64 = (jnew (deref jcid_RemoteHighScoresProcessor) (deref jsize_RemoteHighScoresProcessor))
    (RemoteHighScoresProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteHighScoresProcessor__m_process_3__pOOO__xRemoteHighScores_AbeClientInformationInterface_GameInfo i64 i64 i64 i64 -> i64
fn RemoteHighScoresProcessor__m_process_3__pOOO__xRemoteHighScores_AbeClientInformationInterface_GameInfo (this p_remoteHighScores p_abeClientInformation p_gameInfo)
    returning i64
    let this = (jI this)
    let p_remoteHighScores = (jI p_remoteHighScores)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    local l_remoteHighScores : i64 = p_remoteHighScores
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    (jm_putF_3__hSOS (RemoteHighScoresProcessor__uget_logUtil this) (jr_str "Begin Remote HighScores Retrieval") this (jgetf_PROCESS (RemoteHighScoresProcessor__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameInfoData : i64 = (GameInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_toHashtable_0 (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putAll_2__hUO (HashtableUtil__s_getInstance_0) (jm_toHashtable_0 (deref l_gameInfo)) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_SOFTWARE_INFORMATION (deref l_gameInfoData)) (jm_toString_0 (jm_getSoftwareInformation_0 (deref l_remoteHighScores))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_ASCENDING (deref l_remoteHighScores)) (jm_toString_0 (jm_getAscending_0 (deref l_remoteHighScores))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUS (deref l_hashtable) (jgetf_ORIENTATION (deref l_displayInfoSingleton)) (jm_toStringb_1__hZ (BooleanFactory__s_getInstance_0) (jm_isPortrait_0 (deref l_displayInfoSingleton))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_GAME_CONFIGURATION (RemoteHighScoresData__s_getInstance_0)) (jm_toString_0 (GameConfigurationCentral__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (XmlRpcAbeClient__sget_isOnline))
        local l_resultHashtable : i64 = (jm_get_2__hOO (XmlRpcRemoteHighScoresClient__new_3 (deref l_abeClientInformation) (jr_str "highscoresservicessl.php") (jr_str "HighScoresService.process")) (deref l_hashtable) (RemoteHighScoresProcessor__uget_noCrypt this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_1__hO__xABHashtable (deref l_remoteHighScores) (deref l_resultHashtable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

