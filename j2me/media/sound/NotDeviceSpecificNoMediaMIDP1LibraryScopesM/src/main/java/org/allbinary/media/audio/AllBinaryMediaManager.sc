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
# jsig AllBinaryMediaManager__clinit -> i64
fn AllBinaryMediaManager__clinit ()
    returning i64
    if ((deref AllBinaryMediaManager__sinit) != 0:i64)
        return 0:i64
    AllBinaryMediaManager__sinit = 1:i64
    (Object__clinit)
    AllBinaryMediaManager__sv_CLASS_LOCK_OBJECT = (SynchObject__new_0)
    AllBinaryMediaManager__sv_THIS = (jr_str "AllBinaryMediaManagerNoMediaMIDP1")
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
# jsig AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS i64 i64 -> i64
fn AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS (p_stream p_type)
    returning i64
    let p_stream = (jI p_stream)
    let p_type = (jI p_type)
    (AllBinaryMediaManager__clinit)
    local l_stream : i64 = p_stream
    local l_type : i64 = p_type
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonString : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (jr_str "creatPlayer(InputStream)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoPlayer__sget_NO_PLAYER)
# jsig AllBinaryMediaManager__s_createPlayer_1__pS i64 -> i64
fn AllBinaryMediaManager__s_createPlayer_1__pS (p_locator)
    returning i64
    let p_locator = (jI p_locator)
    (AllBinaryMediaManager__clinit)
    local l_locator : i64 = p_locator
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonString : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jgetf_START (deref l_commonString)) (AllBinaryMediaManager__sget_THIS) (jr_str "creatPlayer(locator)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoPlayer__sget_NO_PLAYER)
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
    return 0:i64
# jsig AllBinaryMediaManager__s_getSupportedContentTypes_1__pS i64 -> i64
fn AllBinaryMediaManager__s_getSupportedContentTypes_1__pS (p_protocol)
    returning i64
    let p_protocol = (jI p_protocol)
    (AllBinaryMediaManager__clinit)
    local l_protocol : i64 = p_protocol
    return (jm_getArrayInstance_0 (StringUtil__s_getInstance_0))
# jsig AllBinaryMediaManager__s_getSupportedProtocols_1__pS i64 -> i64
fn AllBinaryMediaManager__s_getSupportedProtocols_1__pS (p_content_type)
    returning i64
    let p_content_type = (jI p_content_type)
    (AllBinaryMediaManager__clinit)
    local l_content_type : i64 = p_content_type
    return (jm_getArrayInstance_0 (StringUtil__s_getInstance_0))

