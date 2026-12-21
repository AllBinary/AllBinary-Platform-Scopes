# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio.music
# jclass BaseMusicService extends Service
# jfield BaseMusicService logUtil commonStrings commonStateStrings ALREADY_PLAYING WAITING_FOR_MUSIC_TO_END player songId leftVolume rightVolume
global BaseMusicService__sinit = 0:i64
# jsig BaseMusicService__clinit -> i64
fn BaseMusicService__clinit ()
    returning i64
    if ((deref BaseMusicService__sinit) != 0:i64)
        return 0:i64
    BaseMusicService__sinit = 1:i64
    (Service__clinit)
    return 0:i64
# jsig BaseMusicService__initFields i64 -> i64
fn BaseMusicService__initFields (this)
    returning i64
    let this = (jI this)
    (BaseMusicService__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_commonStateStrings this (CommonStateStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_ALREADY_PLAYING this (jr_str "This is one song per music service"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_WAITING_FOR_MUSIC_TO_END this (jr_str "Waiting for music to end"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_player this (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_songId this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_leftVolume this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseMusicService__uset_rightVolume this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseMusicService__init_0 i64 -> i64
fn BaseMusicService__init_0 (this)
    returning i64
    let this = (jI this)
    (Service__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseMusicService__initFields this)
# jsig BaseMusicService__new_0 -> i64
fn BaseMusicService__new_0 ()
    returning i64
    (BaseMusicService__clinit)
    local this : i64 = (jnew (deref jcid_BaseMusicService) (deref jsize_BaseMusicService))
    (BaseMusicService__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseMusicService__m_onBind_1__pO__xIntent i64 i64 -> i64
fn BaseMusicService__m_onBind_1__pO__xIntent (this p_intent)
    returning i64
    let this = (jI this)
    let p_intent = (jI p_intent)
    local l_intent : i64 = p_intent
    (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_BIND (BaseMusicService__uget_commonStateStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseMusicService__m_onCreate_0 i64 -> i64
fn BaseMusicService__m_onCreate_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_CREATE (BaseMusicService__uget_commonStateStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseMusicService__m_onDestroy_0 i64 -> i64
fn BaseMusicService__m_onDestroy_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_DESTROY (BaseMusicService__uget_commonStateStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((BaseMusicService__uget_player this) != (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER))))
        (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_PAUSE (BaseMusicService__uget_commonStateStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_stop_0 (BaseMusicService__uget_player this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_reset_0 (BaseMusicService__uget_player this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_release_0 (BaseMusicService__uget_player this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseMusicService__m_pause_0 i64 -> i64
fn BaseMusicService__m_pause_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((BaseMusicService__uget_player this) != (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER))))
        (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_PAUSE (BaseMusicService__uget_commonStateStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_pause_0 (BaseMusicService__uget_player this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseMusicService__m_resume_0 i64 -> i64
fn BaseMusicService__m_resume_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((BaseMusicService__uget_player this) != (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER)))) and (jt (jnot (jm_isPlaying_0 (BaseMusicService__uget_player this)))))))
        (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_RESUME (BaseMusicService__uget_commonStateStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_start_0 (BaseMusicService__uget_player this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseMusicService__m_start_0 i64 -> i64
fn BaseMusicService__m_start_0 (this)
    returning i64
    let this = (jI this)
    (BaseMusicService__uset_player this (MediaPlayer__s_create_2__hOI this (BaseMusicService__uget_songId this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVolume_2__hDD (BaseMusicService__uget_player this) (jd2f (jd ((jf (jd2f (jl2d (BaseMusicService__uget_leftVolume this)))) / (jf (jd 100.0:f64))))) (jd2f (jd ((jf (jd2f (jl2d (BaseMusicService__uget_rightVolume this)))) / (jf (jd 100.0:f64))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLooping_1__hZ (BaseMusicService__uget_player this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (BaseMusicService__uget_player this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseMusicService__m_onStart_2__pOI__xIntent_int i64 i64 i64 -> i64
fn BaseMusicService__m_onStart_2__pOI__xIntent_int (this p_intent p_startid)
    returning i64
    let this = (jI this)
    let p_intent = (jI p_intent)
    let p_startid = (jI p_startid)
    local l_intent : i64 = p_intent
    local l_startid : i64 = p_startid
    (jm_onStartCommandIntent_1__hO__xIntent this (deref l_intent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_START (BaseMusicService__uget_commonStateStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseMusicService__m_onStartCommand_3__pOII__xIntent_int_int i64 i64 i64 i64 -> i64
fn BaseMusicService__m_onStartCommand_3__pOII__xIntent_int_int (this p_intent p_flags p_startId)
    returning i64
    let this = (jI this)
    let p_intent = (jI p_intent)
    let p_flags = (jI p_flags)
    let p_startId = (jI p_startId)
    local l_intent : i64 = p_intent
    local l_flags : i64 = p_flags
    local l_startId : i64 = p_startId
    (jm_onStartCommandIntent_1__hO__xIntent this (deref l_intent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Service__sget_START_STICKY)
# jsig BaseMusicService__m_onStartCommandIntent_1__pO__xIntent i64 i64 -> i64
fn BaseMusicService__m_onStartCommandIntent_1__pO__xIntent (this p_intent)
    returning i64
    let this = (jI this)
    let p_intent = (jI p_intent)
    local l_intent : i64 = p_intent
    (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jgetf_START (BaseMusicService__uget_commonStrings this)) this (jgetf_ON_START_COMMAND (BaseMusicService__uget_commonStateStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_musicStrings : i64 = (MusicStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_intent) != 0:i64)))
        local l_command : i64 = (jm_getIntExtra_2__hSI (deref l_intent) (jgetf_ON_START_COMMAND (BaseMusicService__uget_commonStateStrings this)) -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (jr_concat (jgetf_COMMAND_LABEL (CommonLabels__s_getInstance_0)) (jr_strOfLong (deref l_command))) this (jgetf_ON_START_COMMAND (BaseMusicService__uget_commonStateStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_command) == 1:i64)))
            (jm_pause_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        else
            if (jt (jb ((deref l_command) == 2:i64)))
                (jm_resume_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return 0:i64
            else
                (BaseMusicService__uset_songId this (jm_getIntExtra_2__hSI (deref l_intent) (jgetf_SONG_EXTRA (deref l_musicStrings)) -1:i64))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (BaseMusicService__uset_leftVolume this (jm_getIntExtra_2__hSI (deref l_intent) (jgetf_LEFT_VOLUME (deref l_musicStrings)) -1:i64))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (BaseMusicService__uset_rightVolume this (jm_getIntExtra_2__hSI (deref l_intent) (jgetf_RIGHT_VOLUME (deref l_musicStrings)) -1:i64))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        (jthrow (RuntimeException__new_1 (jr_str "Started service without intent")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((BaseMusicService__uget_songId this) != -1:i64)))
        (System__s_gc_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((BaseMusicService__uget_player this) != (NullAndroidCanvas__sget_NULL_MEDIA_PLAYER)))) and (jt (jm_isPlaying_0 (BaseMusicService__uget_player this))))))
            local l_player : i64 = (BaseMusicService__uget_player this)
            (jm_putF_3__hSOS (BaseMusicService__uget_logUtil this) (BaseMusicService__uget_ALREADY_PLAYING this) this (jgetf_ON_START_COMMAND (BaseMusicService__uget_commonStateStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_runnable : i64 = (MusicRunnable__new_3 this (deref l_player) (deref l_intent))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_thread : i64 = (Thread__new_1 (deref l_runnable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_start_0 (deref l_thread))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        (jm_start_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jclass MusicRunnable extends ARunnable
# jfield MusicRunnable baseMusicService player intent
# jouter MusicRunnable BaseMusicService
global MusicRunnable__sinit = 0:i64
# jsig MusicRunnable__clinit -> i64
fn MusicRunnable__clinit ()
    returning i64
    if ((deref MusicRunnable__sinit) != 0:i64)
        return 0:i64
    MusicRunnable__sinit = 1:i64
    (ARunnable__clinit)
    return 0:i64
# jsig MusicRunnable__initFields i64 -> i64
fn MusicRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MusicRunnable__init_3 i64 i64 i64 i64 -> i64
fn MusicRunnable__init_3 (this p_baseMusicService p_player p_intent)
    returning i64
    let this = (jI this)
    let p_baseMusicService = (jI p_baseMusicService)
    let p_player = (jI p_player)
    let p_intent = (jI p_intent)
    local l_baseMusicService : i64 = p_baseMusicService
    local l_player : i64 = p_player
    local l_intent : i64 = p_intent
    (ARunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicRunnable__initFields this)
    (MusicRunnable__uset_baseMusicService this (deref l_baseMusicService))
    (MusicRunnable__uset_player this (deref l_player))
    (MusicRunnable__uset_intent this (deref l_intent))
    return 0:i64
# jsig MusicRunnable__new_3 i64 i64 i64 -> i64
fn MusicRunnable__new_3 (p_baseMusicService p_player p_intent)
    returning i64
    let p_baseMusicService = (jI p_baseMusicService)
    let p_player = (jI p_player)
    let p_intent = (jI p_intent)
    (MusicRunnable__clinit)
    local this : i64 = (jnew (deref jcid_MusicRunnable) (deref jsize_MusicRunnable))
    (MusicRunnable__init_3 (deref this) p_baseMusicService p_player p_intent)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MusicRunnable__m_run_0 i64 -> i64
fn MusicRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStateStrings : i64 = (CommonStateStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        loop ()
            if (jt (jm_isPlaying_0 (MusicRunnable__uget_player this)))
                (jm_putF_3__hSOS (deref l_logUtil) (jgetf_WAITING_FOR_MUSIC_TO_END (MusicRunnable__uget_baseMusicService this)) this (jgetf_ON_START_COMMAND (deref l_commonStateStrings)))
                if ((deref jexc) != 0:i64)
                    break;
                (Thread__s_sleep_1__hI 1200:i64)
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_onStartCommandIntent_1__hO (MusicRunnable__uget_baseMusicService this) (MusicRunnable__uget_intent this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_ON_START_COMMAND (deref l_commonStateStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

