# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio
# jclass AndroidMediaPlayerWrapperListener extends Object
# jfield AndroidMediaPlayerWrapperListener logUtil commonStrings androidMediaPlayerWrapper mOnBufferingUpdateListener mOnPreparedListener mOnErrorListener mOnCompletionListener
global AndroidMediaPlayerWrapperListener__sinit = 0:i64
# jsig AndroidMediaPlayerWrapperListener__clinit -> i64
fn AndroidMediaPlayerWrapperListener__clinit ()
    returning i64
    if ((deref AndroidMediaPlayerWrapperListener__sinit) != 0:i64)
        return 0:i64
    AndroidMediaPlayerWrapperListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidMediaPlayerWrapperListener__initFields i64 -> i64
fn AndroidMediaPlayerWrapperListener__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidMediaPlayerWrapperListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapper this (AndroidMediaPlayerWrapper__sget_NULL_ANDROID_MEDIA_PLAYER_WRAPPER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__uset_mOnBufferingUpdateListener this (AndroidMediaPlayerOnBufferingUpdateListener__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__uset_mOnPreparedListener this (AndroidMediaPlayerOnPreparedListener__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__uset_mOnErrorListener this (AndroidMediaPlayerOnErrorListener__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__uset_mOnCompletionListener this (AndroidMediaPlayerOnCompletionListener__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapperListener__init_1 i64 i64 -> i64
fn AndroidMediaPlayerWrapperListener__init_1 (this p_androidMediaPlayerWrapper)
    returning i64
    let this = (jI this)
    let p_androidMediaPlayerWrapper = (jI p_androidMediaPlayerWrapper)
    local l_androidMediaPlayerWrapper : i64 = p_androidMediaPlayerWrapper
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerWrapperListener__initFields this)
    loop ()
        (jm_putF_3__hSOS (AndroidMediaPlayerWrapperListener__uget_logUtil this) (jgetf_START (AndroidMediaPlayerWrapperListener__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AndroidMediaPlayerWrapperListener__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (AndroidMediaPlayerWrapperListener__uset_androidMediaPlayerWrapper this (deref l_androidMediaPlayerWrapper))
        local l_mediaPlayer : i64 = (jm_getMediaPlayer_0 (deref l_androidMediaPlayerWrapper))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setOnCompletionListener_1__hO (deref l_mediaPlayer) (AndroidMediaPlayerWrapperListener__uget_mOnCompletionListener this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setOnBufferingUpdateListener_1__hO (deref l_mediaPlayer) (AndroidMediaPlayerWrapperListener__uget_mOnBufferingUpdateListener this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setOnPreparedListener_1__hO (deref l_mediaPlayer) (AndroidMediaPlayerWrapperListener__uget_mOnPreparedListener this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setOnErrorListener_1__hO (deref l_mediaPlayer) (AndroidMediaPlayerWrapperListener__uget_mOnErrorListener this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidMediaPlayerWrapperListener__uget_logUtil this) (jgetf_EXCEPTION (AndroidMediaPlayerWrapperListener__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AndroidMediaPlayerWrapperListener__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerWrapperListener__new_1 i64 -> i64
fn AndroidMediaPlayerWrapperListener__new_1 (p_androidMediaPlayerWrapper)
    returning i64
    let p_androidMediaPlayerWrapper = (jI p_androidMediaPlayerWrapper)
    (AndroidMediaPlayerWrapperListener__clinit)
    local this : i64 = (jnew (deref jcid_AndroidMediaPlayerWrapperListener) (deref jsize_AndroidMediaPlayerWrapperListener))
    (AndroidMediaPlayerWrapperListener__init_1 (deref this) p_androidMediaPlayerWrapper)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jclass MediaPlayerOnBufferingUpdateListener extends Object implements OnBufferingUpdateListener
# jfield MediaPlayerOnBufferingUpdateListener jouter
# jouter MediaPlayerOnBufferingUpdateListener AndroidMediaPlayerWrapperListener
global MediaPlayerOnBufferingUpdateListener__sinit = 0:i64
# jsig MediaPlayerOnBufferingUpdateListener__clinit -> i64
fn MediaPlayerOnBufferingUpdateListener__clinit ()
    returning i64
    if ((deref MediaPlayerOnBufferingUpdateListener__sinit) != 0:i64)
        return 0:i64
    MediaPlayerOnBufferingUpdateListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MediaPlayerOnBufferingUpdateListener__initFields i64 -> i64
fn MediaPlayerOnBufferingUpdateListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MediaPlayerOnBufferingUpdateListener__init_1 i64 i64 -> i64
fn MediaPlayerOnBufferingUpdateListener__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnBufferingUpdateListener__uset_jouter this p_jouter)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaPlayerOnBufferingUpdateListener__initFields this)
# jsig MediaPlayerOnBufferingUpdateListener__new_1 i64 -> i64
fn MediaPlayerOnBufferingUpdateListener__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnBufferingUpdateListener__clinit)
    local this : i64 = (jnew (deref jcid_MediaPlayerOnBufferingUpdateListener) (deref jsize_MediaPlayerOnBufferingUpdateListener))
    (MediaPlayerOnBufferingUpdateListener__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaPlayerOnBufferingUpdateListener__m_onBufferingUpdate_2__pOI__xMediaPlayer_int i64 i64 i64 -> i64
fn MediaPlayerOnBufferingUpdateListener__m_onBufferingUpdate_2__pOI__xMediaPlayer_int (this p_mediaPlayer p_i)
    returning i64
    let this = (jI this)
    let p_mediaPlayer = (jI p_mediaPlayer)
    let p_i = (jI p_i)
    local l_mediaPlayer : i64 = p_mediaPlayer
    local l_i : i64 = p_i
    return 0:i64
# jclass MediaPlayerOnPreparedListener extends Object implements OnPreparedListener
# jfield MediaPlayerOnPreparedListener jouter
# jouter MediaPlayerOnPreparedListener AndroidMediaPlayerWrapperListener
global MediaPlayerOnPreparedListener__sinit = 0:i64
# jsig MediaPlayerOnPreparedListener__clinit -> i64
fn MediaPlayerOnPreparedListener__clinit ()
    returning i64
    if ((deref MediaPlayerOnPreparedListener__sinit) != 0:i64)
        return 0:i64
    MediaPlayerOnPreparedListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MediaPlayerOnPreparedListener__initFields i64 -> i64
fn MediaPlayerOnPreparedListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MediaPlayerOnPreparedListener__init_1 i64 i64 -> i64
fn MediaPlayerOnPreparedListener__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnPreparedListener__uset_jouter this p_jouter)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaPlayerOnPreparedListener__initFields this)
# jsig MediaPlayerOnPreparedListener__new_1 i64 -> i64
fn MediaPlayerOnPreparedListener__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnPreparedListener__clinit)
    local this : i64 = (jnew (deref jcid_MediaPlayerOnPreparedListener) (deref jsize_MediaPlayerOnPreparedListener))
    (MediaPlayerOnPreparedListener__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaPlayerOnPreparedListener__m_onPrepared_1__pO__xMediaPlayer i64 i64 -> i64
fn MediaPlayerOnPreparedListener__m_onPrepared_1__pO__xMediaPlayer (this p_mp)
    returning i64
    let this = (jI this)
    let p_mp = (jI p_mp)
    local l_mp : i64 = p_mp
    return 0:i64
# jclass MediaPlayerOnErrorListener extends Object implements OnErrorListener
# jfield MediaPlayerOnErrorListener jouter
# jouter MediaPlayerOnErrorListener AndroidMediaPlayerWrapperListener
global MediaPlayerOnErrorListener__sinit = 0:i64
# jsig MediaPlayerOnErrorListener__clinit -> i64
fn MediaPlayerOnErrorListener__clinit ()
    returning i64
    if ((deref MediaPlayerOnErrorListener__sinit) != 0:i64)
        return 0:i64
    MediaPlayerOnErrorListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MediaPlayerOnErrorListener__initFields i64 -> i64
fn MediaPlayerOnErrorListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MediaPlayerOnErrorListener__init_1 i64 i64 -> i64
fn MediaPlayerOnErrorListener__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnErrorListener__uset_jouter this p_jouter)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaPlayerOnErrorListener__initFields this)
# jsig MediaPlayerOnErrorListener__new_1 i64 -> i64
fn MediaPlayerOnErrorListener__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnErrorListener__clinit)
    local this : i64 = (jnew (deref jcid_MediaPlayerOnErrorListener) (deref jsize_MediaPlayerOnErrorListener))
    (MediaPlayerOnErrorListener__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaPlayerOnErrorListener__m_onError_3__pOII__xMediaPlayer_int_int i64 i64 i64 i64 -> i64
fn MediaPlayerOnErrorListener__m_onError_3__pOII__xMediaPlayer_int_int (this p_mp p_what p_extra)
    returning i64
    let this = (jI this)
    let p_mp = (jI p_mp)
    let p_what = (jI p_what)
    let p_extra = (jI p_extra)
    local l_mp : i64 = p_mp
    local l_what : i64 = p_what
    local l_extra : i64 = p_extra
    return 0:i64
# jclass MediaPlayerOnCompletionListener extends Object implements OnCompletionListener
# jfield MediaPlayerOnCompletionListener jouter
# jouter MediaPlayerOnCompletionListener AndroidMediaPlayerWrapperListener
global MediaPlayerOnCompletionListener__sinit = 0:i64
# jsig MediaPlayerOnCompletionListener__clinit -> i64
fn MediaPlayerOnCompletionListener__clinit ()
    returning i64
    if ((deref MediaPlayerOnCompletionListener__sinit) != 0:i64)
        return 0:i64
    MediaPlayerOnCompletionListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MediaPlayerOnCompletionListener__initFields i64 -> i64
fn MediaPlayerOnCompletionListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MediaPlayerOnCompletionListener__init_1 i64 i64 -> i64
fn MediaPlayerOnCompletionListener__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnCompletionListener__uset_jouter this p_jouter)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaPlayerOnCompletionListener__initFields this)
# jsig MediaPlayerOnCompletionListener__new_1 i64 -> i64
fn MediaPlayerOnCompletionListener__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (MediaPlayerOnCompletionListener__clinit)
    local this : i64 = (jnew (deref jcid_MediaPlayerOnCompletionListener) (deref jsize_MediaPlayerOnCompletionListener))
    (MediaPlayerOnCompletionListener__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaPlayerOnCompletionListener__m_onCompletion_1__pO__xMediaPlayer i64 i64 -> i64
fn MediaPlayerOnCompletionListener__m_onCompletion_1__pO__xMediaPlayer (this p_mp)
    returning i64
    let this = (jI this)
    let p_mp = (jI p_mp)
    local l_mp : i64 = p_mp
    return 0:i64
# jclass AndroidMediaPlayerOnBufferingUpdateListener extends MediaPlayerOnBufferingUpdateListener
# jfield AndroidMediaPlayerOnBufferingUpdateListener jouter ON_BUFFERING_UPDATE androidMediaPlayerWrapperListener
# jouter AndroidMediaPlayerOnBufferingUpdateListener AndroidMediaPlayerWrapperListener
global AndroidMediaPlayerOnBufferingUpdateListener__sinit = 0:i64
# jsig AndroidMediaPlayerOnBufferingUpdateListener__clinit -> i64
fn AndroidMediaPlayerOnBufferingUpdateListener__clinit ()
    returning i64
    if ((deref AndroidMediaPlayerOnBufferingUpdateListener__sinit) != 0:i64)
        return 0:i64
    AndroidMediaPlayerOnBufferingUpdateListener__sinit = 1:i64
    (MediaPlayerOnBufferingUpdateListener__clinit)
    return 0:i64
# jsig AndroidMediaPlayerOnBufferingUpdateListener__initFields i64 -> i64
fn AndroidMediaPlayerOnBufferingUpdateListener__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidMediaPlayerOnBufferingUpdateListener__uset_ON_BUFFERING_UPDATE this (jr_str "onBufferingUpdate()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerOnBufferingUpdateListener__init_2 i64 i64 i64 -> i64
fn AndroidMediaPlayerOnBufferingUpdateListener__init_2 (this p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnBufferingUpdateListener__uset_jouter this p_jouter)
    local l_androidMediaPlayerWrapperListener : i64 = p_androidMediaPlayerWrapperListener
    (MediaPlayerOnBufferingUpdateListener__init_1 this p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerOnBufferingUpdateListener__initFields this)
    (AndroidMediaPlayerOnBufferingUpdateListener__uset_androidMediaPlayerWrapperListener this (deref l_androidMediaPlayerWrapperListener))
    return 0:i64
# jsig AndroidMediaPlayerOnBufferingUpdateListener__new_2 i64 i64 -> i64
fn AndroidMediaPlayerOnBufferingUpdateListener__new_2 (p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnBufferingUpdateListener__clinit)
    local this : i64 = (jnew (deref jcid_AndroidMediaPlayerOnBufferingUpdateListener) (deref jsize_AndroidMediaPlayerOnBufferingUpdateListener))
    (AndroidMediaPlayerOnBufferingUpdateListener__init_2 (deref this) p_jouter p_androidMediaPlayerWrapperListener)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidMediaPlayerOnBufferingUpdateListener__m_onBufferingUpdate_2__pOI__xMediaPlayer_int i64 i64 i64 -> i64
fn AndroidMediaPlayerOnBufferingUpdateListener__m_onBufferingUpdate_2__pOI__xMediaPlayer_int (this p_mediaPlayer p_i)
    returning i64
    let this = (jI this)
    let p_mediaPlayer = (jI p_mediaPlayer)
    let p_i = (jI p_i)
    local l_mediaPlayer : i64 = p_mediaPlayer
    local l_i : i64 = p_i
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Update buffer: ")) (deref l_i)) (jr_str "%"))) this (AndroidMediaPlayerOnBufferingUpdateListener__uget_ON_BUFFERING_UPDATE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hS (jgetf_androidMediaPlayerWrapper (AndroidMediaPlayerOnBufferingUpdateListener__uget_androidMediaPlayerWrapperListener this)) (PlayerListener__sget_DEVICE_UNAVAILABLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass AndroidMediaPlayerOnPreparedListener extends MediaPlayerOnPreparedListener
# jfield AndroidMediaPlayerOnPreparedListener jouter ON_PREPARE androidMediaPlayerWrapperListener
# jouter AndroidMediaPlayerOnPreparedListener AndroidMediaPlayerWrapperListener
global AndroidMediaPlayerOnPreparedListener__sinit = 0:i64
# jsig AndroidMediaPlayerOnPreparedListener__clinit -> i64
fn AndroidMediaPlayerOnPreparedListener__clinit ()
    returning i64
    if ((deref AndroidMediaPlayerOnPreparedListener__sinit) != 0:i64)
        return 0:i64
    AndroidMediaPlayerOnPreparedListener__sinit = 1:i64
    (MediaPlayerOnPreparedListener__clinit)
    return 0:i64
# jsig AndroidMediaPlayerOnPreparedListener__initFields i64 -> i64
fn AndroidMediaPlayerOnPreparedListener__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidMediaPlayerOnPreparedListener__uset_ON_PREPARE this (jr_str "onPrepare()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerOnPreparedListener__init_2 i64 i64 i64 -> i64
fn AndroidMediaPlayerOnPreparedListener__init_2 (this p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnPreparedListener__uset_jouter this p_jouter)
    local l_androidMediaPlayerWrapperListener : i64 = p_androidMediaPlayerWrapperListener
    (MediaPlayerOnPreparedListener__init_1 this p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerOnPreparedListener__initFields this)
    (AndroidMediaPlayerOnPreparedListener__uset_androidMediaPlayerWrapperListener this (deref l_androidMediaPlayerWrapperListener))
    return 0:i64
# jsig AndroidMediaPlayerOnPreparedListener__new_2 i64 i64 -> i64
fn AndroidMediaPlayerOnPreparedListener__new_2 (p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnPreparedListener__clinit)
    local this : i64 = (jnew (deref jcid_AndroidMediaPlayerOnPreparedListener) (deref jsize_AndroidMediaPlayerOnPreparedListener))
    (AndroidMediaPlayerOnPreparedListener__init_2 (deref this) p_jouter p_androidMediaPlayerWrapperListener)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidMediaPlayerOnPreparedListener__m_onPrepared_1__pO__xMediaPlayer i64 i64 -> i64
fn AndroidMediaPlayerOnPreparedListener__m_onPrepared_1__pO__xMediaPlayer (this p_mp)
    returning i64
    let this = (jI this)
    let p_mp = (jI p_mp)
    local l_mp : i64 = p_mp
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) this (AndroidMediaPlayerOnPreparedListener__uget_ON_PREPARE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hS (jgetf_androidMediaPlayerWrapper (AndroidMediaPlayerOnPreparedListener__uget_androidMediaPlayerWrapperListener this)) (PlayerListener__sget_DEVICE_AVAILABLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass AndroidMediaPlayerOnErrorListener extends MediaPlayerOnErrorListener
# jfield AndroidMediaPlayerOnErrorListener jouter ON_ERROR androidMediaPlayerWrapperListener
# jouter AndroidMediaPlayerOnErrorListener AndroidMediaPlayerWrapperListener
global AndroidMediaPlayerOnErrorListener__sinit = 0:i64
# jsig AndroidMediaPlayerOnErrorListener__clinit -> i64
fn AndroidMediaPlayerOnErrorListener__clinit ()
    returning i64
    if ((deref AndroidMediaPlayerOnErrorListener__sinit) != 0:i64)
        return 0:i64
    AndroidMediaPlayerOnErrorListener__sinit = 1:i64
    (MediaPlayerOnErrorListener__clinit)
    return 0:i64
# jsig AndroidMediaPlayerOnErrorListener__initFields i64 -> i64
fn AndroidMediaPlayerOnErrorListener__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidMediaPlayerOnErrorListener__uset_ON_ERROR this (jr_str "onError()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerOnErrorListener__init_2 i64 i64 i64 -> i64
fn AndroidMediaPlayerOnErrorListener__init_2 (this p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnErrorListener__uset_jouter this p_jouter)
    local l_androidMediaPlayerWrapperListener : i64 = p_androidMediaPlayerWrapperListener
    (MediaPlayerOnErrorListener__init_1 this p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerOnErrorListener__initFields this)
    (AndroidMediaPlayerOnErrorListener__uset_androidMediaPlayerWrapperListener this (deref l_androidMediaPlayerWrapperListener))
    return 0:i64
# jsig AndroidMediaPlayerOnErrorListener__new_2 i64 i64 -> i64
fn AndroidMediaPlayerOnErrorListener__new_2 (p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnErrorListener__clinit)
    local this : i64 = (jnew (deref jcid_AndroidMediaPlayerOnErrorListener) (deref jsize_AndroidMediaPlayerOnErrorListener))
    (AndroidMediaPlayerOnErrorListener__init_2 (deref this) p_jouter p_androidMediaPlayerWrapperListener)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidMediaPlayerOnErrorListener__m_onError_3__pOII__xMediaPlayer_int_int i64 i64 i64 i64 -> i64
fn AndroidMediaPlayerOnErrorListener__m_onError_3__pOII__xMediaPlayer_int_int (this p_mp p_what p_extra)
    returning i64
    let this = (jI this)
    let p_mp = (jI p_mp)
    let p_what = (jI p_what)
    let p_extra = (jI p_extra)
    local l_mp : i64 = p_mp
    local l_what : i64 = p_what
    local l_extra : i64 = p_extra
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jr_str "What: ")) (deref l_what)) (jr_str " Extra: ")) (deref l_extra))) this (AndroidMediaPlayerOnErrorListener__uget_ON_ERROR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hS (jgetf_androidMediaPlayerWrapper (AndroidMediaPlayerOnErrorListener__uget_androidMediaPlayerWrapperListener this)) (PlayerListener__sget_ERROR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jclass AndroidMediaPlayerOnCompletionListener extends MediaPlayerOnCompletionListener
# jfield AndroidMediaPlayerOnCompletionListener jouter ON_COMPLETE androidMediaPlayerWrapperListener
# jouter AndroidMediaPlayerOnCompletionListener AndroidMediaPlayerWrapperListener
global AndroidMediaPlayerOnCompletionListener__sinit = 0:i64
# jsig AndroidMediaPlayerOnCompletionListener__clinit -> i64
fn AndroidMediaPlayerOnCompletionListener__clinit ()
    returning i64
    if ((deref AndroidMediaPlayerOnCompletionListener__sinit) != 0:i64)
        return 0:i64
    AndroidMediaPlayerOnCompletionListener__sinit = 1:i64
    (MediaPlayerOnCompletionListener__clinit)
    return 0:i64
# jsig AndroidMediaPlayerOnCompletionListener__initFields i64 -> i64
fn AndroidMediaPlayerOnCompletionListener__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidMediaPlayerOnCompletionListener__uset_ON_COMPLETE this (jr_str "onComplete()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidMediaPlayerOnCompletionListener__init_2 i64 i64 i64 -> i64
fn AndroidMediaPlayerOnCompletionListener__init_2 (this p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnCompletionListener__uset_jouter this p_jouter)
    local l_androidMediaPlayerWrapperListener : i64 = p_androidMediaPlayerWrapperListener
    (MediaPlayerOnCompletionListener__init_1 this p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidMediaPlayerOnCompletionListener__initFields this)
    (AndroidMediaPlayerOnCompletionListener__uset_androidMediaPlayerWrapperListener this (deref l_androidMediaPlayerWrapperListener))
    return 0:i64
# jsig AndroidMediaPlayerOnCompletionListener__new_2 i64 i64 -> i64
fn AndroidMediaPlayerOnCompletionListener__new_2 (p_jouter p_androidMediaPlayerWrapperListener)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidMediaPlayerWrapperListener = (jI p_androidMediaPlayerWrapperListener)
    (AndroidMediaPlayerOnCompletionListener__clinit)
    local this : i64 = (jnew (deref jcid_AndroidMediaPlayerOnCompletionListener) (deref jsize_AndroidMediaPlayerOnCompletionListener))
    (AndroidMediaPlayerOnCompletionListener__init_2 (deref this) p_jouter p_androidMediaPlayerWrapperListener)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidMediaPlayerOnCompletionListener__m_onCompletion_1__pO__xMediaPlayer i64 i64 -> i64
fn AndroidMediaPlayerOnCompletionListener__m_onCompletion_1__pO__xMediaPlayer (this p_mp)
    returning i64
    let this = (jI this)
    let p_mp = (jI p_mp)
    local l_mp : i64 = p_mp
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (deref l_logUtil) (jgetf_START (deref l_commonStrings)) this (AndroidMediaPlayerOnCompletionListener__uget_ON_COMPLETE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hS (jgetf_androidMediaPlayerWrapper (AndroidMediaPlayerOnCompletionListener__uget_androidMediaPlayerWrapperListener this)) (PlayerListener__sget_END_OF_MEDIA))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

