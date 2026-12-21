# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio.music
# jclass MusicManager extends Object
# jfield MusicManager PLAY FOR commonStrings musicStrings commonStateStrings basicArrayListUtil resourceUtil androidServicesUtil gameTickTimeDelayHelper timeDelayHelper timeDelayHelper2 songList currentSongSound nextSongSound leftVolume rightVolume musicServiceClass currentIntent
global MusicManager__sinit = 0:i64
# jsig MusicManager__clinit -> i64
fn MusicManager__clinit ()
    returning i64
    if ((deref MusicManager__sinit) != 0:i64)
        return 0:i64
    MusicManager__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MusicManager__initFields i64 -> i64
fn MusicManager__initFields (this)
    returning i64
    let this = (jI this)
    (MusicManager__uset_PLAY this (jr_str "Play "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_FOR this (jr_str " for: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_musicStrings this (MusicStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_commonStateStrings this (CommonStateStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_resourceUtil this (ResourceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_androidServicesUtil this (AndroidServicesUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_timeDelayHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_timeDelayHelper2 this (TimeDelayHelper__new_1 1200:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_currentSongSound this (NoSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_nextSongSound this (NoSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_leftVolume this 100:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_rightVolume this 100:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__init_2 i64 i64 i64 -> i64
fn MusicManager__init_2 (this p_musicServiceClass p_songList)
    returning i64
    let this = (jI this)
    let p_musicServiceClass = (jI p_musicServiceClass)
    let p_songList = (jI p_songList)
    local l_musicServiceClass : i64 = p_musicServiceClass
    local l_songList : i64 = p_songList
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__initFields this)
    (PreLogUtil__s_put_3__hSOS (jr_concat (jgetf_CONTEXT (MusicManager__uget_commonStateStrings this)) (jr_strOf (jm_getContext_0 (MusicManager__uget_resourceUtil this)))) this (jgetf_CONSTRUCTOR (MusicManager__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_musicServiceClass this (deref l_musicServiceClass))
    (MusicManager__uset_currentIntent this (Intent__new_2 (jm_getContext_0 (MusicManager__uget_resourceUtil this)) (deref l_musicServiceClass)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_songList this (deref l_songList))
    return 0:i64
# jsig MusicManager__new_2 i64 i64 -> i64
fn MusicManager__new_2 (p_musicServiceClass p_songList)
    returning i64
    let p_musicServiceClass = (jI p_musicServiceClass)
    let p_songList = (jI p_songList)
    (MusicManager__clinit)
    local this : i64 = (jnew (deref jcid_MusicManager) (deref jsize_MusicManager))
    (MusicManager__init_2 (deref this) p_musicServiceClass p_songList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MusicManager__m_nextSong_3__pOII__xSound_int_int i64 i64 i64 i64 -> i64
fn MusicManager__m_nextSong_3__pOII__xSound_int_int (this p_nextSongSound p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_nextSongSound = (jI p_nextSongSound)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_nextSongSound : i64 = p_nextSongSound
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    if (jt (jb ((deref l_nextSongSound) == 0:i64)))
        l_nextSongSound = (NoSound__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (MusicManager__uset_nextSongSound this (deref l_nextSongSound))
    (MusicManager__uset_leftVolume this (deref l_leftVolume))
    (MusicManager__uset_rightVolume this (deref l_rightVolume))
    (jm_reset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__m_reset_0 i64 -> i64
fn MusicManager__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jsetf_delay (MusicManager__uget_timeDelayHelper this) 0:i64)
    return 0:i64
# jsig MusicManager__m_process_0 i64 -> i64
fn MusicManager__m_process_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_size_0 (MusicManager__uget_songList this)) == 0:i64)))
        return 0:i64
    if (jt (jm_isTime_1__hL (MusicManager__uget_timeDelayHelper this) (jgetf_startTime (MusicManager__uget_gameTickTimeDelayHelper this))))
        (jm_startNewSong_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if (jt (jm_isTime_1__hL (MusicManager__uget_timeDelayHelper2 this) (jgetf_startTime (MusicManager__uget_gameTickTimeDelayHelper this))))
        if (jt (jm_isServiceRunning_1__hS (MusicManager__uget_androidServicesUtil this) (jm_getName_0 (MusicManager__uget_musicServiceClass this))))
            _;
        else
            (jm_startNewSong_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig MusicManager__m_show_0 i64 -> i64
fn MusicManager__m_show_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_size_0 (MusicManager__uget_songList this))
    local jfirst_N72810 : bool = true
    loop ()
        jfirst_N72810 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_sound : i64 = (jm_get_1__hI (MusicManager__uget_songList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_duration : i64 = (jm_getDuration_0 (deref l_sound))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_PLAY this)) (jm_getResource_0 (deref l_sound))) (MusicManager__uget_FOR this)) (deref l_duration))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__m_startNewSong_0 i64 -> i64
fn MusicManager__m_startNewSong_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_stopService_1__hO (jm_getContext_0 (MusicManager__uget_resourceUtil this)) (MusicManager__uget_currentIntent this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((MusicManager__uget_nextSongSound this) == (NoSound__s_getInstance_0))))
            (MusicManager__uset_currentSongSound this (jm_getRandom_1__hO (MusicManager__uget_basicArrayListUtil this) (MusicManager__uget_songList this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (MusicManager__uset_currentSongSound this (MusicManager__uget_nextSongSound this))
            (MusicManager__uset_nextSongSound this (NoSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_duration : i64 = (jm_getDuration_0 (MusicManager__uget_currentSongSound this))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_PLAY this)) (jm_getResource_0 (MusicManager__uget_currentSongSound this))) (MusicManager__uget_FOR this)) (deref l_duration))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jsetf_delay (MusicManager__uget_timeDelayHelper this) (ji (deref l_duration)))
        (jm_putExtra_2__hSI (MusicManager__uget_currentIntent this) (jgetf_SONG_EXTRA (MusicManager__uget_musicStrings this)) (jm_intValue_0 (jm_getResourceId_1__hS (MusicManager__uget_resourceUtil this) (jm_getResource_0 (MusicManager__uget_currentSongSound this)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putExtra_2__hSI (MusicManager__uget_currentIntent this) (jgetf_LEFT_VOLUME (MusicManager__uget_musicStrings this)) (MusicManager__uget_leftVolume this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putExtra_2__hSI (MusicManager__uget_currentIntent this) (jgetf_RIGHT_VOLUME (MusicManager__uget_musicStrings this)) (MusicManager__uget_rightVolume this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_startService_1__hO (jm_getContext_0 (MusicManager__uget_resourceUtil this)) (MusicManager__uget_currentIntent this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_resource : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((MusicManager__uget_currentSongSound this) != 0:i64)))
            l_resource = (jm_getResource_0 (MusicManager__uget_currentSongSound this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (PreLogUtil__s_putOE_4__hSOSU (jr_concat (jgetf_EXCEPTION_LABEL (MusicManager__uget_commonStrings this)) (deref l_resource)) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__m_stop_0 i64 -> i64
fn MusicManager__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (jm_stopService_1__hO (jm_getContext_0 (MusicManager__uget_resourceUtil this)) (MusicManager__uget_currentIntent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__s_pause_2__pOO i64 i64 -> i64
fn MusicManager__s_pause_2__pOO (p_activity p_musicServiceClass)
    returning i64
    let p_activity = (jI p_activity)
    let p_musicServiceClass = (jI p_musicServiceClass)
    (MusicManager__clinit)
    local l_activity : i64 = p_activity
    local l_musicServiceClass : i64 = p_musicServiceClass
    local l_commonStateStrings : i64 = (CommonStateStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_musicPauseIntent : i64 = (Intent__new_2 (deref l_activity) (deref l_musicServiceClass))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putExtra_2__hSI (deref l_musicPauseIntent) (jgetf_ON_START_COMMAND (deref l_commonStateStrings)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_startService_1__hO__xIntent (deref l_activity) (deref l_musicPauseIntent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__s_resume_2__pOO i64 i64 -> i64
fn MusicManager__s_resume_2__pOO (p_activity p_musicServiceClass)
    returning i64
    let p_activity = (jI p_activity)
    let p_musicServiceClass = (jI p_musicServiceClass)
    (MusicManager__clinit)
    local l_activity : i64 = p_activity
    local l_musicServiceClass : i64 = p_musicServiceClass
    if (jt (jm_isServiceRunning_1__hS (AndroidServicesUtil__s_getInstance_0) (jm_getName_0 (deref l_musicServiceClass))))
        local l_commonStateStrings : i64 = (CommonStateStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_musicResumeIntent : i64 = (Intent__new_2 (deref l_activity) (deref l_musicServiceClass))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putExtra_2__hSI (deref l_musicResumeIntent) (jgetf_ON_START_COMMAND (deref l_commonStateStrings)) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_startService_1__hO__xIntent (deref l_activity) (deref l_musicResumeIntent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

