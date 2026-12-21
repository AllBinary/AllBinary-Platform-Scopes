# Generated Code Do Not Modify
# jpackage org.allbinary.game.score
# jclass BasicHighScoresFactory extends HighScoresBase
# jfield BasicHighScoresFactory logUtil abeClientInformation highScoresArray TOP SCORES PERSONAL_HIGH_SCORES FETCH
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
    (BasicHighScoresFactory__uset_highScoresArray this (jr_newArray 1:i64))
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
    (jm_putF_3__hSOS (BasicHighScoresFactory__uget_logUtil this) (jr_str "Getting Local HighScores") this (BasicHighScoresFactory__uget_FETCH this))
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
    loop ()
        (jr_aset (BasicHighScoresFactory__uget_highScoresArray this) 0:i64 (RecordStoreHighScores__s_getInstance_6__hOOSSSO (BasicHighScoresFactory__uget_abeClientInformation this) (deref l_gameInfo) (BasicHighScoresFactory__uget_TOP this) (BasicHighScoresFactory__uget_PERSONAL_HIGH_SCORES this) (BasicHighScoresFactory__uget_SCORES this) (ScoreComparator__new_1 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setHighScoresArray_1__hA (deref l_highScoresResultsListener) (BasicHighScoresFactory__uget_highScoresArray this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BasicHighScoresFactory__uget_logUtil this) (jgetf_EXCEPTION (BasicHighScoresFactory__uget_commonStrings this)) this (BasicHighScoresFactory__uget_FETCH this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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

