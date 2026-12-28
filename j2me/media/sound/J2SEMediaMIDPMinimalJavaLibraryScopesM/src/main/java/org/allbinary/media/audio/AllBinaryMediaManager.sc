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
global AllBinaryMediaManager__sv_CLASS_LOCK_OBJECT = 0:i64
# jsig AllBinaryMediaManager__sget_CLASS_LOCK_OBJECT -> i64
fn AllBinaryMediaManager__sget_CLASS_LOCK_OBJECT ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return (deref AllBinaryMediaManager__sv_CLASS_LOCK_OBJECT)
# jsig AllBinaryMediaManager__sset_CLASS_LOCK_OBJECT i64 -> i64
fn AllBinaryMediaManager__sset_CLASS_LOCK_OBJECT (v)
    returning i64
    let v = (jI v)
    (AllBinaryMediaManager__clinit)
    AllBinaryMediaManager__sv_CLASS_LOCK_OBJECT = v
    return v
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
global AllBinaryMediaManager__sv_CREATE_PLAYER = 0:i64
# jsig AllBinaryMediaManager__sget_CREATE_PLAYER -> i64
fn AllBinaryMediaManager__sget_CREATE_PLAYER ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return (deref AllBinaryMediaManager__sv_CREATE_PLAYER)
# jsig AllBinaryMediaManager__sset_CREATE_PLAYER i64 -> i64
fn AllBinaryMediaManager__sset_CREATE_PLAYER (v)
    returning i64
    let v = (jI v)
    (AllBinaryMediaManager__clinit)
    AllBinaryMediaManager__sv_CREATE_PLAYER = v
    return v
# jsig AllBinaryMediaManager__clinit -> i64
fn AllBinaryMediaManager__clinit ()
    returning i64
    if ((deref AllBinaryMediaManager__sinit) != 0:i64)
        return 0:i64
    AllBinaryMediaManager__sinit = 1:i64
    (Object__clinit)
    AllBinaryMediaManager__sv_CLASS_LOCK_OBJECT = (SynchObject__new_0)
    AllBinaryMediaManager__sv_THIS = (jr_str "AllBinaryMediaManagerPC")
    AllBinaryMediaManager__sv_CREATE_PLAYER = (jr_str "createPlayer")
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
    (jm_addNormalPortion_2__hIS (ProgressCanvasFactory__s_getInstance_0) 50:i64 (jr_str "Media Manager"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (Sounds__new_1 (deref l_soundsFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_shutdown_1__pO i64 -> i64
fn AllBinaryMediaManager__s_shutdown_1__pO (p_soundsFactoryInterface)
    returning i64
    let p_soundsFactoryInterface = (jI p_soundsFactoryInterface)
    (AllBinaryMediaManager__clinit)
    local l_soundsFactoryInterface : i64 = p_soundsFactoryInterface
    (jm_stopAll_0 (Sounds__new_1 (deref l_soundsFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_closeAll_0 (Sounds__new_1 (deref l_soundsFactoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_gc_0 (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_createPlayer_1__pS i64 -> i64
fn AllBinaryMediaManager__s_createPlayer_1__pS (p_resource)
    returning i64
    let p_resource = (jI p_resource)
    (AllBinaryMediaManager__clinit)
    local l_resource : i64 = p_resource
    if (jt (jb ((jt (jb ((jt (jb ((deref l_resource) != 0:i64))) and (jt (jb ((Manager__sget_TONE_DEVICE_LOCATOR) != 0:i64)))))) and (jt (jm_startsWith_1__hS (deref l_resource) (Manager__sget_TONE_DEVICE_LOCATOR))))))
        return (AllBinaryMediaManager__s_createPlayerFromInputStream_2__hOS__xByteArrayInputStream_String (ByteArrayInputStream__new_1 (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))) (jm_getName_0 (jgetf_MIME_AUDIO_TONE (AudioContentTypeDataFactory__s_getInstance_0))))
    else
        if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SOUND (GameFeatureFactory__s_getInstance_0))))
            loop ()
                local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (ResourceUtil__s_getInstance_0) (deref l_resource))
                if ((deref jexc) != 0:i64)
                    break;
                local l_bufferedInputStream : i64 = (BufferedInputStream__new_1 (deref l_inputStream))
                if ((deref jexc) != 0:i64)
                    break;
                local jreturn_N84146 : i64 = (PCClipWavPlayer__new_1 (deref l_bufferedInputStream))
                if ((deref jexc) != 0:i64)
                    break;
                return (deref jreturn_N84146)
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_logUtil : i64 = (LogUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_commonString : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (AllBinaryMediaManager__uget_CREATE_PLAYER 0:i64) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                return (NoPlayer__sget_NO_PLAYER)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            return (NoPlayer__sget_NO_PLAYER)
        _;
    return 0:i64
# jsig AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS i64 i64 -> i64
fn AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS (p_stream p_type)
    returning i64
    let p_stream = (jI p_stream)
    let p_type = (jI p_type)
    (AllBinaryMediaManager__clinit)
    local l_stream : i64 = p_stream
    local l_type : i64 = p_type
    (jthrow (MediaException__new_1 (jr_str "No Impl")))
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
    (jthrow (MediaException__new_1 (jr_str "No Impl")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMediaManager__s_isInitialized_0 -> i64
fn AllBinaryMediaManager__s_isInitialized_0 ()
    returning i64
    (AllBinaryMediaManager__clinit)
    return 1:i64

