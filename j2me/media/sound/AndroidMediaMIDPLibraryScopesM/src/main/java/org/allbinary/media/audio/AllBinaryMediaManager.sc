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
# jpackage org.allbinary.media.audio
# jclass AllBinaryMediaManager extends Object
global AllBinaryMediaManager__sinit = 0:i64
global AllBinaryMediaManager__sv_THIS = 0:i64
# jsig AllBinaryMediaManager__sget_THIS -> i64
fn AllBinaryMediaManager__sget_THIS ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return (deref AllBinaryMediaManager__sv_THIS)
# jsig AllBinaryMediaManager__sset_THIS i64 -> i64
fn AllBinaryMediaManager__sset_THIS (v)
    returning i64
    let v = (jI v)
    (AllBinaryMediaManager__clinit)
    AllBinaryMediaManager__sv_THIS = v
    return v
global AllBinaryMediaManager__sv_mostUsedTotal = 0:i64
# jsig AllBinaryMediaManager__sget_mostUsedTotal -> i64
fn AllBinaryMediaManager__sget_mostUsedTotal ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return (deref AllBinaryMediaManager__sv_mostUsedTotal)
# jsig AllBinaryMediaManager__sset_mostUsedTotal i64 -> i64
fn AllBinaryMediaManager__sset_mostUsedTotal (v)
    returning i64
    let v = (jI v)
    (AllBinaryMediaManager__clinit)
    AllBinaryMediaManager__sv_mostUsedTotal = v
    return v
# jsig AllBinaryMediaManager__clinit -> i64
fn AllBinaryMediaManager__clinit ()
    returning i64
    if ((deref AllBinaryMediaManager__sinit) != 0:i64)
        return 0:i64
    AllBinaryMediaManager__sinit = 1:i64
    (Object__clinit)
    AllBinaryMediaManager__sv_THIS = (jr_str "AllBinaryMediaManagerAndroid")
    AllBinaryMediaManager__sv_mostUsedTotal = 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__initFields i64 -> i64
fn AllBinaryMediaManager__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryMediaManager__init_0 i64 -> i64
fn AllBinaryMediaManager__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMediaManager__initFields this)
    return 0:i64
# jsig AllBinaryMediaManager__new_0 -> i64
fn AllBinaryMediaManager__new_0 ()
    returning i64
    (AllBinaryMediaManager__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryMediaManager) (deref jsize_AllBinaryMediaManager))
    (AllBinaryMediaManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryMediaManager__s_isMuted_0 -> i64
fn AllBinaryMediaManager__s_isMuted_0 ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return 0:i64
# jsig AllBinaryMediaManager__s_setMuted_1__pZ i64 -> i64
fn AllBinaryMediaManager__s_setMuted_1__pZ (p_aMuted)
    returning i64
    let p_aMuted = (jI p_aMuted)
    (AllBinaryMediaManager__clinit)
    local l_aMuted : i64 = p_aMuted
    return 0:i64
# jsig AllBinaryMediaManager__s_update_0 -> i64
fn AllBinaryMediaManager__s_update_0 ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return 1:i64
# jsig AllBinaryMediaManager__s_init_1__pO i64 -> i64
fn AllBinaryMediaManager__s_init_1__pO (p_soundsFactoryInterface)
    returning i64
    let p_soundsFactoryInterface = (jI p_soundsFactoryInterface)
    (AllBinaryMediaManager__clinit)
    local l_soundsFactoryInterface : i64 = p_soundsFactoryInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonString : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (jgetf_INIT (deref l_commonString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMediaManager__s_shutdown_1__hO__xSoundsFactoryInterface (deref l_soundsFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addNormalPortion_2__hIS (ProgressCanvasFactory__s_getInstance_0) 50:i64 (jr_str "Media Manager"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_gc_0 (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (Sounds__new_1 (deref l_soundsFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_END (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (jgetf_INIT (deref l_commonString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_shutdown_1__pO i64 -> i64
fn AllBinaryMediaManager__s_shutdown_1__pO (p_soundsFactoryInterface)
    returning i64
    let p_soundsFactoryInterface = (jI p_soundsFactoryInterface)
    (AllBinaryMediaManager__clinit)
    local l_soundsFactoryInterface : i64 = p_soundsFactoryInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonString : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (jr_str "shutdown"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isInitialized_0 (deref l_soundsFactoryInterface)))
        (jm_stopAll_0 (Sounds__new_1 (deref l_soundsFactoryInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_soundInterfaceArray : i64 = (jm_getSoundInterfaceArray_0 (deref l_soundsFactoryInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_player : i64 = 0:i64
        local l_player2 : i64 = 0:i64
        local l_androidMediaPlayerWrapper : i64 = 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N76307 : bool = true
        loop ()
            if (not (deref jfirst_N76307))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N76307 = false
            if (not (jt (jb ((deref l_i) < (jr_alen (deref l_soundInterfaceArray))))))
                break;
            if (jt (jb ((jr_aget (deref l_soundInterfaceArray) (deref l_i)) != 0:i64)))
                l_player = (jm_getPlayerP_0 (jr_aget (deref l_soundInterfaceArray) (deref l_i)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_player) != 0:i64)))
                    l_player2 = (jm_getPlayerP_0 (deref l_player))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb (jisa (jclass (deref l_player2)) (deref jcid_AndroidMediaPlayerWrapper))))
                        l_androidMediaPlayerWrapper = (deref l_player2)
                        (jm_waitForMediaPlayer_1__hU (MediaPlayerUtil__s_getInstance_0) (jm_getMediaPlayer_0 (deref l_androidMediaPlayerWrapper)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        (jthrow (Exception__new_1 (jr_concat (jr_str "Unknown Property Player: ") (jr_classNameOf (deref l_player)))))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeAll_0 (Sounds__new_1 (deref l_soundsFactoryInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_gc_0 (TsUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setInitialized_1__hZ (deref l_soundsFactoryInterface) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AllBinaryMediaManager__sset_mostUsedTotal 0:i64)
        _;
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (jr_str "shutdown"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_createPlayer_1__pS i64 -> i64
fn AllBinaryMediaManager__s_createPlayer_1__pS (p_resource)
    returning i64
    let p_resource = (jI p_resource)
    (AllBinaryMediaManager__clinit)
    local l_resource : i64 = p_resource
    (AllBinaryMediaManager__sset_mostUsedTotal (ji ((AllBinaryMediaManager__sget_mostUsedTotal) + 1:i64)))
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SOUND (GameFeatureFactory__s_getInstance_0))))
        loop ()
            return (AndroidMediaPlayerWrapper__new_1 (deref l_resource))
    else
        return (NoPlayer__sget_NO_PLAYER)
# jsig AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS i64 i64 -> i64
fn AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS (p_stream p_type)
    returning i64
    let p_stream = (jI p_stream)
    let p_type = (jI p_type)
    (AllBinaryMediaManager__clinit)
    local l_stream : i64 = p_stream
    local l_type : i64 = p_type
    (jthrow (MediaException__new_1 (jr_str "No Input Stream Player")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_playTone_3__pIII i64 i64 i64 -> i64
fn AllBinaryMediaManager__s_playTone_3__pIII (p_frequency p_time p_volume)
    returning i64
    let p_frequency = (jI p_frequency)
    let p_time = (jI p_time)
    let p_volume = (jI p_volume)
    (AllBinaryMediaManager__clinit)
    local l_frequency : i64 = p_frequency
    local l_time : i64 = p_time
    local l_volume : i64 = p_volume
    (jthrow (MediaException__new_1 (jr_str "No Tone Player")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_isInitialized_0 -> i64
fn AllBinaryMediaManager__s_isInitialized_0 ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return 1:i64

