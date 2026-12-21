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
# jclass RemoteHighScores extends HighScores
# jfield RemoteHighScores logUtil enumerationUtil abeClientInformation softwareInformation ascending ASCENDING
global RemoteHighScores__sinit = 0:i64
global RemoteHighScores__sv_hashTable = 0:i64
# jsig RemoteHighScores__sget_hashTable -> i64
fn RemoteHighScores__sget_hashTable ()
    returning i64
    (RemoteHighScores__clinit)
    return (deref RemoteHighScores__sv_hashTable)
# jsig RemoteHighScores__sset_hashTable i64 -> i64
fn RemoteHighScores__sset_hashTable (v)
    returning i64
    let v = (jI v)
    (RemoteHighScores__clinit)
    RemoteHighScores__sv_hashTable = v
    return v
# jsig RemoteHighScores__clinit -> i64
fn RemoteHighScores__clinit ()
    returning i64
    if ((deref RemoteHighScores__sinit) != 0:i64)
        return 0:i64
    RemoteHighScores__sinit = 1:i64
    (HighScores__clinit)
    RemoteHighScores__sv_hashTable = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig RemoteHighScores__initFields i64 -> i64
fn RemoteHighScores__initFields (this)
    returning i64
    let this = (jI this)
    (RemoteHighScores__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScores__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScores__uset_ASCENDING this (jr_str "ASCENDING"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoteHighScores__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RemoteHighScores__init_7 (this p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_ascending p_preload)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_softwareInformation = (jI p_softwareInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_ascending = (jI p_ascending)
    let p_preload = (jI p_preload)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_softwareInformation : i64 = p_softwareInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_heading : i64 = p_heading
    local l_columnTwoHeading : i64 = p_columnTwoHeading
    local l_ascending : i64 = p_ascending
    local l_preload : i64 = p_preload
    (HighScores__init_3 this (jm_toString_0 (deref l_gameInfo)) (deref l_heading) (deref l_columnTwoHeading))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RemoteHighScores__initFields this)
    (RemoteHighScores__uset_abeClientInformation this (deref l_abeClientInformation))
    (RemoteHighScores__uset_softwareInformation this (deref l_softwareInformation))
    (jm_setAscending_1__hO__xBoolean this (deref l_ascending))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_preload))
        (jm_process_3__hOOO (RemoteHighScoresProcessorFactory__s_getInstance_0) this (RemoteHighScores__uget_abeClientInformation this) (deref l_gameInfo))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RemoteHighScores__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RemoteHighScores__new_7 (p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_ascending p_preload)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_softwareInformation = (jI p_softwareInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_ascending = (jI p_ascending)
    let p_preload = (jI p_preload)
    (RemoteHighScores__clinit)
    local this : i64 = (jnew (deref jcid_RemoteHighScores) (deref jsize_RemoteHighScores))
    (RemoteHighScores__init_7 (deref this) p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_ascending p_preload)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RemoteHighScores__s_getInstance_6__pOOOSSO i64 i64 i64 i64 i64 i64 -> i64
fn RemoteHighScores__s_getInstance_6__pOOOSSO (p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_isAscending)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_softwareInformation = (jI p_softwareInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_isAscending = (jI p_isAscending)
    (RemoteHighScores__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_softwareInformation : i64 = p_softwareInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_heading : i64 = p_heading
    local l_columnTwoHeading : i64 = p_columnTwoHeading
    local l_isAscending : i64 = p_isAscending
    return (RemoteHighScores__s_getInstancePreload_7__hOOOSSOZ__xAbeClientInformationInterface_SoftwareInformation_GameInfo_String_String_Boolean_boolean (deref l_abeClientInformation) (deref l_softwareInformation) (deref l_gameInfo) (deref l_heading) (deref l_columnTwoHeading) (deref l_isAscending) 1:i64)
# jsig RemoteHighScores__s_getInstancePreload_7__pOOOSSOZ i64 i64 i64 i64 i64 i64 i64 -> i64
fn RemoteHighScores__s_getInstancePreload_7__pOOOSSOZ (p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_isAscending p_preload)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_softwareInformation = (jI p_softwareInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_isAscending = (jI p_isAscending)
    let p_preload = (jI p_preload)
    (RemoteHighScores__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_softwareInformation : i64 = p_softwareInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_heading : i64 = p_heading
    local l_columnTwoHeading : i64 = p_columnTwoHeading
    local l_isAscending : i64 = p_isAscending
    local l_preload : i64 = p_preload
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_highScores : i64 = (jm_get_1__hO__xGameInfo (RemoteHighScores__sget_hashTable) (deref l_gameInfo))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_highScores) == 0:i64)))
            l_highScores = (RemoteHighScores__new_7 (deref l_abeClientInformation) (deref l_softwareInformation) (deref l_gameInfo) (deref l_heading) (deref l_columnTwoHeading) (deref l_isAscending) (deref l_preload))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hOO__xGameInfo_HighScores (RemoteHighScores__sget_hashTable) (deref l_gameInfo) (deref l_highScores))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_highScores)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSUSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (RemoteErrorHighScoresSingletonFactory__s_getInstance_0) (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (RemoteErrorHighScoresSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoteHighScores__m_addHighScore_1__pO__xHighScore i64 i64 -> i64
fn RemoteHighScores__m_addHighScore_1__pO__xHighScore (this p_newHighScore)
    returning i64
    let this = (jI this)
    let p_newHighScore = (jI p_newHighScore)
    local l_newHighScore : i64 = p_newHighScore
    (jm_process_3__hOOO (RemoteHighScoresSubmissionProcessorFactory__s_getInstance_0) this (RemoteHighScores__uget_abeClientInformation this) (deref l_newHighScore))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RemoteHighScores__m_update_1__pO__xABHashtable i64 i64 -> i64
fn RemoteHighScores__m_update_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    (jm_clear_0 (jm_getList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (jgetf_HIGH_SCORES (RemoteHighScoresData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_vector) != 0:i64)))
        local l_size : i64 = (jm_size_0 (deref l_vector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N72860 : bool = true
        loop ()
            if (not (deref jfirst_N72860))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72860 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_highScoreVector : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_displayName : i64 = (jm_get_1__hI (deref l_highScoreVector) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_score : i64 = (jm_get_1__hI (deref l_highScoreVector) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_longScore : i64 = (Long__s_parseLong_1__hS (deref l_score))
            if ((deref jexc) != 0:i64)
                break;
            local l_highScore : i64 = (HighScore__new_4 -1:i64 (deref l_displayName) 0:i64 (deref l_longScore))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xHighScore (jm_getList_0 this) (deref l_highScore))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_NEXT_ELEMENT : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_NEXT (CommonLabels__s_getInstance_0))) (jr_str "Element: ")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_enumeration : i64 = (jm_elements_0 (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_nextElement : i64 = 0:i64
        loop ()
            if (jt (jm_hasMoreElements_1__hO__xEnumeration (RemoteHighScores__uget_enumerationUtil this) (deref l_enumeration)))
                l_nextElement = (jm_nextElement_1__hO__xEnumeration (RemoteHighScores__uget_enumerationUtil this) (deref l_enumeration))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (RemoteHighScores__uget_logUtil this) (jr_concat (deref l_NEXT_ELEMENT) (jr_strOf (deref l_nextElement))) this (jgetf_PROCESS (deref l_commonStrings)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RemoteHighScores__m_setAscending_1__pO__xBoolean i64 i64 -> i64
fn RemoteHighScores__m_setAscending_1__pO__xBoolean (this p_ascending)
    returning i64
    let this = (jI this)
    let p_ascending = (jI p_ascending)
    local l_ascending : i64 = p_ascending
    (RemoteHighScores__uset_ascending this (deref l_ascending))
    return 0:i64
# jsig RemoteHighScores__m_getAscending_0 i64 -> i64
fn RemoteHighScores__m_getAscending_0 (this)
    returning i64
    let this = (jI this)
    return (RemoteHighScores__uget_ascending this)
# jsig RemoteHighScores__m_getSoftwareInformation_0 i64 -> i64
fn RemoteHighScores__m_getSoftwareInformation_0 (this)
    returning i64
    let this = (jI this)
    return (RemoteHighScores__uget_softwareInformation this)

