# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio.music
# jclass MusicManager extends Object
# jfield MusicManager commonStrings commonSeps basicArrayListUtil gameTickTimeDelayHelper playerStateUtil timeDelayHelper playerListener PLAY SONG NEXT_SONG STOPPING ENDING WAITING_FOR_MEDIA_TO_END ALREADY_PLAYING ALREADY_ENDED songList currentSongSound nextSongSound reset noDuration stopped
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
    (MusicManager__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_playerStateUtil this (PlayerStateUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_timeDelayHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_playerListener this (MusicManagerPlayerListener__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_PLAY this (jr_str "Play "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_SONG this (jr_str " for: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_NEXT_SONG this (jr_concat (jgetf_NEXT (CommonLabels__s_getInstance_0)) (jr_str " Song: ")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_STOPPING this (jr_str "Stopping Current Song: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_ENDING this (jr_str "Ending Current Song: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_WAITING_FOR_MEDIA_TO_END this (jr_str "Waiting for media to end"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_ALREADY_PLAYING this (jr_str "Already Playing: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_ALREADY_ENDED this (jr_str "Last Song already ended: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_currentSongSound this (NoSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_nextSongSound this (NoSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_stopped this 1:i64)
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
# jsig MusicManager__m_startNewSong_0 i64 -> i64
fn MusicManager__m_startNewSong_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((MusicManager__uget_nextSongSound this) == (NoSound__s_getInstance_0))))
        local l_randomSongSound : i64 = (jm_getRandom_1__hO (MusicManager__uget_basicArrayListUtil this) (MusicManager__uget_songList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_nextSong_3__hOII__xSound_int_int this (deref l_randomSongSound) 0:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_process_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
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
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_NEXT_SONG this)) (jm_getResource_0 (deref l_nextSongSound)))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_nextSongSound this (deref l_nextSongSound))
    (jm_reset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManager__uset_stopped this 0:i64)
    return 0:i64
# jsig MusicManager__m_reset_0 i64 -> i64
fn MusicManager__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (MusicManager__uset_reset this 1:i64)
    return 0:i64
# jsig MusicManager__m_process_0 i64 -> i64
fn MusicManager__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (MusicManager__uget_stopped this))
            return 0:i64
        if (jt (jb ((jm_size_0 (MusicManager__uget_songList this)) == 0:i64)))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jm_isTime_1__hL (MusicManager__uget_timeDelayHelper this) (jgetf_startTime (MusicManager__uget_gameTickTimeDelayHelper this)))) and (jt (jnot (MusicManager__uget_noDuration this)))))) or (jt (MusicManager__uget_reset this)))))
            (MusicManager__uset_reset this 0:i64)
            (MusicManager__uset_noDuration this 0:i64)
            local l_endingCurrentSongSound : i64 = (MusicManager__uget_currentSongSound this)
            local l_nextSongSound : i64 = (MusicManager__uget_nextSongSound this)
            (MusicManager__uset_nextSongSound this (NoSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_nextSongSound) == (NoSound__s_getInstance_0))))
                (MusicManager__uset_currentSongSound this (jm_getRandom_1__hO (BasicArrayListUtil__s_getInstance_0) (MusicManager__uget_songList this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (MusicManager__uset_currentSongSound this (deref l_nextSongSound))
                _;
            local l_startingCurrentSongSound : i64 = (MusicManager__uget_currentSongSound this)
            local l_duration : i64 = (jm_getDuration_0 (MusicManager__uget_currentSongSound this))
            if ((deref jexc) != 0:i64)
                break;
            (jsetf_delay (MusicManager__uget_timeDelayHelper this) (ji (deref l_duration)))
            if (jt (jb ((deref l_duration) <= 0:i64)))
                local l_NO_DURATION_FOR : i64 = (jr_str "No Duration for: ")
                (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_NO_DURATION_FOR)) (jm_getResource_0 (MusicManager__uget_currentSongSound this)))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addPlayerListener_1__hO__xPlayerListener (jm_getPlayerP_0 (MusicManager__uget_currentSongSound this)) (MusicManager__uget_playerListener this))
                if ((deref jexc) != 0:i64)
                    break;
                (MusicManager__uset_noDuration this 1:i64)
                _;
            if (jt (jb ((deref l_endingCurrentSongSound) != (NoSound__s_getInstance_0))))
                if (jt (jb ((jt (jb ((deref l_endingCurrentSongSound) == (deref l_startingCurrentSongSound)))) and (jt (jb ((jm_getState_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound))) == (Player__sget_STARTED)))))))
                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_ALREADY_PLAYING this)) (jm_getResource_0 (deref l_endingCurrentSongSound)))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_STOPPING this)) (jm_getResource_0 (deref l_endingCurrentSongSound))) (MusicManager__uget_SONG this)) (deref l_duration))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_stop_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_waitForStateChange_2__hOO__xSound_Sound this (deref l_endingCurrentSongSound) (deref l_startingCurrentSongSound))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_getState_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound))) == (Player__sget_STARTED))))
                        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_STOPPING this)) (jm_getResource_0 (deref l_endingCurrentSongSound))) (MusicManager__uget_SONG this)) (deref l_duration))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_stop_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound)))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_waitForStateChange_2__hOO__xSound_Sound this (deref l_endingCurrentSongSound) (deref l_startingCurrentSongSound))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_ALREADY_ENDED this)) (MusicManager__uget_PLAY this)) (jm_getResource_0 (deref l_startingCurrentSongSound)))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (AvianUtil__s_isAvian_0))
                            (jm_stop_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_stop_0 (jm_getPlayerP_0 (deref l_startingCurrentSongSound)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        (jm_start_0 (jm_getPlayerP_0 (deref l_startingCurrentSongSound)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            else
                (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_PLAY this)) (jm_getResource_0 (MusicManager__uget_currentSongSound this))) (MusicManager__uget_SONG this)) (deref l_duration))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_start_0 (jm_getPlayerP_0 (MusicManager__uget_currentSongSound this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_resource : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((MusicManager__uget_currentSongSound this) != (NoSound__s_getInstance_0))))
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
# jsig MusicManager__m_waitForStateChange_2__pOO__xSound_Sound i64 i64 i64 -> i64
fn MusicManager__m_waitForStateChange_2__pOO__xSound_Sound (this p_endingCurrentSongSound p_startingCurrentSongSound)
    returning i64
    let this = (jI this)
    let p_endingCurrentSongSound = (jI p_endingCurrentSongSound)
    let p_startingCurrentSongSound = (jI p_startingCurrentSongSound)
    local l_endingCurrentSongSound : i64 = p_endingCurrentSongSound
    local l_startingCurrentSongSound : i64 = p_startingCurrentSongSound
    loop ()
        if (jt (jb ((jm_getState_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound))) == (Player__sget_STARTED))))
            (PreLogUtil__s_put_3__hSOS (MusicManager__uget_WAITING_FOR_MEDIA_TO_END this) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (Thread__s_sleep_1__hI 100:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_convert_1__hI (MusicManager__uget_playerStateUtil this) (jm_getState_0 (jm_getPlayerP_0 (deref l_endingCurrentSongSound))))) (jgetf_SPACE (MusicManager__uget_commonSeps this))) (MusicManager__uget_PLAY this)) (jm_getResource_0 (deref l_startingCurrentSongSound)))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (jm_getPlayerP_0 (deref l_startingCurrentSongSound)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicManager__m_stop_0 i64 -> i64
fn MusicManager__m_stop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_currentSongSound : i64 = (MusicManager__uget_currentSongSound this)
        if (jt (jb ((deref l_currentSongSound) != (NoSound__s_getInstance_0))))
            (MusicManager__uset_stopped this 1:i64)
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (MusicManager__uget_ENDING this)) (jm_getResource_0 (deref l_currentSongSound)))) this (jgetf_PROCESS (MusicManager__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_stop_0 (jm_getPlayerP_0 (deref l_currentSongSound)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setStartTime_1__hI (MusicManager__uget_timeDelayHelper this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_END (MusicManager__uget_commonStrings this))) (jm_toString_1__hO__xSound (StringUtil__s_getInstance_0) (deref l_currentSongSound)))) this (jgetf_END (MusicManager__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_resource : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((MusicManager__uget_currentSongSound this) != (NoSound__s_getInstance_0))))
            l_resource = (jm_getResource_0 (MusicManager__uget_currentSongSound this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (PreLogUtil__s_putOE_4__hSOSU (jr_concat (jgetf_EXCEPTION_LABEL (MusicManager__uget_commonStrings this)) (deref l_resource)) this (jgetf_END (MusicManager__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MusicManagerPlayerListener extends Object implements PlayerListener
# jfield MusicManagerPlayerListener jouter musicManager
# jouter MusicManagerPlayerListener MusicManager
global MusicManagerPlayerListener__sinit = 0:i64
# jsig MusicManagerPlayerListener__clinit -> i64
fn MusicManagerPlayerListener__clinit ()
    returning i64
    if ((deref MusicManagerPlayerListener__sinit) != 0:i64)
        return 0:i64
    MusicManagerPlayerListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MusicManagerPlayerListener__initFields i64 -> i64
fn MusicManagerPlayerListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MusicManagerPlayerListener__init_2 i64 i64 i64 -> i64
fn MusicManagerPlayerListener__init_2 (this p_jouter p_musicManager)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_musicManager = (jI p_musicManager)
    (MusicManagerPlayerListener__uset_jouter this p_jouter)
    local l_musicManager : i64 = p_musicManager
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicManagerPlayerListener__initFields this)
    (MusicManagerPlayerListener__uset_musicManager this (deref l_musicManager))
    return 0:i64
# jsig MusicManagerPlayerListener__new_2 i64 i64 -> i64
fn MusicManagerPlayerListener__new_2 (p_jouter p_musicManager)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_musicManager = (jI p_musicManager)
    (MusicManagerPlayerListener__clinit)
    local this : i64 = (jnew (deref jcid_MusicManagerPlayerListener) (deref jsize_MusicManagerPlayerListener))
    (MusicManagerPlayerListener__init_2 (deref this) p_jouter p_musicManager)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MusicManagerPlayerListener__m_playerUpdate_3__pOSO__xPlayer_String_Any i64 i64 i64 i64 -> i64
fn MusicManagerPlayerListener__m_playerUpdate_3__pOSO__xPlayer_String_Any (this p_player p_event p_eventData)
    returning i64
    let this = (jI this)
    let p_player = (jI p_player)
    let p_event = (jI p_event)
    let p_eventData = (jI p_eventData)
    local l_player : i64 = p_player
    local l_event : i64 = p_event
    local l_eventData : i64 = p_eventData
    (PreLogUtil__s_put_3__hSOS (deref l_event) this (jgetf_PROCESS (jgetf_commonStrings (MusicManagerPlayerListener__uget_musicManager this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((deref l_event) == (PlayerListener__sget_END_OF_MEDIA)))) or (jt (jb ((deref l_event) == (PlayerListener__sget_STOPPED))))))) or (jt (jb ((deref l_event) == (PlayerListener__sget_CLOSED)))))))
        (jm_reset_0 (MusicManagerPlayerListener__uget_musicManager this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

