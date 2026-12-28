# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass BaseAdaptiveQuality extends Object
# jfield BaseAdaptiveQuality QUALITY CACHED START_METHOD MEASURED SCENE DEMO AVERAGE_MS TARGET_MS LATE_PERCENT STABLE NEXT_LAUNCH MEASURE_METHOD sampler source tag saved qualityLevel reportedStable lastScene pendingLegacy
global BaseAdaptiveQuality__sinit = 0:i64
# jsig BaseAdaptiveQuality__clinit -> i64
fn BaseAdaptiveQuality__clinit ()
    returning i64
    if ((deref BaseAdaptiveQuality__sinit) != 0:i64)
        return 0:i64
    BaseAdaptiveQuality__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseAdaptiveQuality__initFields i64 -> i64
fn BaseAdaptiveQuality__initFields (this)
    returning i64
    let this = (jI this)
    (BaseAdaptiveQuality__uset_QUALITY this (jr_str " quality="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_CACHED this (jr_str " cached="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_START_METHOD this (jr_str "start"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_MEASURED this (jr_str " measured="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_SCENE this (jr_str " scene="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_DEMO this (jr_str "demo"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_AVERAGE_MS this (jr_str " averageMs="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_TARGET_MS this (jr_str " targetMs="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_LATE_PERCENT this (jr_str " latePercent="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_STABLE this (jr_str " stable="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_NEXT_LAUNCH this (jr_str " nextLaunch="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_MEASURE_METHOD this (jr_str "measure"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_sampler this (FrameQuality__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseAdaptiveQuality__init_2 i64 i64 i64 -> i64
fn BaseAdaptiveQuality__init_2 (this p_source p_tag)
    returning i64
    let this = (jI this)
    let p_source = (jI p_source)
    let p_tag = (jI p_tag)
    local l_source : i64 = p_source
    local l_tag : i64 = p_tag
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__initFields this)
    (BaseAdaptiveQuality__uset_source this (deref l_source))
    (BaseAdaptiveQuality__uset_tag this (deref l_tag))
    return 0:i64
# jsig BaseAdaptiveQuality__new_2 i64 i64 -> i64
fn BaseAdaptiveQuality__new_2 (p_source p_tag)
    returning i64
    let p_source = (jI p_source)
    let p_tag = (jI p_tag)
    (BaseAdaptiveQuality__clinit)
    local this : i64 = (jnew (deref jcid_BaseAdaptiveQuality) (deref jsize_BaseAdaptiveQuality))
    (BaseAdaptiveQuality__init_2 (deref this) p_source p_tag)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseAdaptiveQuality__m_restore_1__pI i64 i64 -> i64
fn BaseAdaptiveQuality__m_restore_1__pI (this p_saved)
    returning i64
    let this = (jI this)
    let p_saved = (jI p_saved)
    local l_saved : i64 = p_saved
    (BaseAdaptiveQuality__uset_saved this (deref l_saved))
    (BaseAdaptiveQuality__uset_qualityLevel this (do (if (jt (jb ((jt (jb ((deref l_saved) >= (FrameQuality__sget_LEGACY)))) and (jt (jb ((deref l_saved) <= (FrameQuality__sget_ULTRA))))))) (deref l_saved)) (else (FrameQuality__sget_ULTRA))))
    return 0:i64
# jsig BaseAdaptiveQuality__m_save_1__pI i64 i64 -> i64
fn BaseAdaptiveQuality__m_save_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    return 0:i64
# jsig BaseAdaptiveQuality__m_qualityLevel_0 i64 -> i64
fn BaseAdaptiveQuality__m_qualityLevel_0 (this)
    returning i64
    let this = (jI this)
    return (BaseAdaptiveQuality__uget_qualityLevel this)
# jsig BaseAdaptiveQuality__m_legacy_0 i64 -> i64
fn BaseAdaptiveQuality__m_legacy_0 (this)
    returning i64
    let this = (jI this)
    return (jb ((BaseAdaptiveQuality__uget_qualityLevel this) == (FrameQuality__sget_LEGACY)))
# jsig BaseAdaptiveQuality__m_start_1__pI i64 i64 -> i64
fn BaseAdaptiveQuality__m_start_1__pI (this p_maximum)
    returning i64
    let this = (jI this)
    let p_maximum = (jI p_maximum)
    local l_maximum : i64 = p_maximum
    (BaseAdaptiveQuality__uset_qualityLevel this (jr_lmin (deref l_maximum) (BaseAdaptiveQuality__uget_qualityLevel this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_reset_0 (BaseAdaptiveQuality__uget_sampler this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAdaptiveQuality__uset_lastScene this (FrameQuality__sget_NONE))
    (BaseAdaptiveQuality__uset_reportedStable this 0:i64)
    (jm_putF_3__hSOS (LogUtil__s_getInstance_0) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (BaseAdaptiveQuality__uget_tag this)) (BaseAdaptiveQuality__uget_QUALITY this)) (FrameQuality__s_name_1__hI (BaseAdaptiveQuality__uget_qualityLevel this))) (BaseAdaptiveQuality__uget_CACHED this)) (jb ((BaseAdaptiveQuality__uget_saved this) == (BaseAdaptiveQuality__uget_qualityLevel this))))) this (BaseAdaptiveQuality__uget_START_METHOD this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseAdaptiveQuality__m_samplingDemo_0 i64 -> i64
fn BaseAdaptiveQuality__m_samplingDemo_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_scene_0 (BaseAdaptiveQuality__uget_source this)) == (FrameQuality__sget_DEMO))))
        return 1:i64
    if (jt (jb ((BaseAdaptiveQuality__uget_lastScene this) != (FrameQuality__sget_NONE))))
        (BaseAdaptiveQuality__uset_lastScene this (FrameQuality__sget_NONE))
        (jm_reset_0 (BaseAdaptiveQuality__uget_sampler this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BaseAdaptiveQuality__uset_reportedStable this 0:i64)
        _;
    return 0:i64
# jsig BaseAdaptiveQuality__m_measure_3__pLZZ i64 i64 i64 i64 -> i64
fn BaseAdaptiveQuality__m_measure_3__pLZZ (this p_now p_drewScene p_canRestartDemo)
    returning i64
    let this = (jI this)
    let p_now = (jI p_now)
    let p_drewScene = (jI p_drewScene)
    let p_canRestartDemo = (jI p_canRestartDemo)
    local l_now : i64 = p_now
    local l_drewScene : i64 = p_drewScene
    local l_canRestartDemo : i64 = p_canRestartDemo
    if (jt (jb ((jt (jm_legacy_0 this)) or (jt (BaseAdaptiveQuality__uget_pendingLegacy this)))))
        return 0:i64
    local l_scene : i64 = (do (if (jt (deref l_drewScene)) (jm_scene_0 (BaseAdaptiveQuality__uget_source this))) (else (FrameQuality__sget_NONE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_scene) != (BaseAdaptiveQuality__uget_lastScene this))))
        (BaseAdaptiveQuality__uset_lastScene this (deref l_scene))
        (BaseAdaptiveQuality__uset_reportedStable this 0:i64)
        (jm_reset_0 (BaseAdaptiveQuality__uget_sampler this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_scene) != (FrameQuality__sget_DEMO))))
        return 0:i64
    local l_target : i64 = (jm_targetMs_0 (BaseAdaptiveQuality__uget_source this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jm_sample_4__hLIII (BaseAdaptiveQuality__uget_sampler this) (deref l_now) (deref l_scene) (deref l_target) (BaseAdaptiveQuality__uget_qualityLevel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_result) < 0:i64)))
        return 0:i64
    local l_stable : i64 = (jb ((deref l_result) == (BaseAdaptiveQuality__uget_qualityLevel this)))
    if (jt (jb ((jt (deref l_stable)) and (jt (BaseAdaptiveQuality__uget_reportedStable this)))))
        return 0:i64
    (BaseAdaptiveQuality__uset_reportedStable this (deref l_stable))
    (BaseAdaptiveQuality__uset_pendingLegacy this (jb ((jt (jb ((deref l_result) == (FrameQuality__sget_LEGACY)))) and (jt (jnot (deref l_canRestartDemo))))))
    (jm_putF_3__hSOS (LogUtil__s_getInstance_0) (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (jm_appendboolean_1__hZ (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (BaseAdaptiveQuality__uget_tag this)) (BaseAdaptiveQuality__uget_MEASURED this)) (FrameQuality__s_name_1__hI (BaseAdaptiveQuality__uget_qualityLevel this))) (BaseAdaptiveQuality__uget_SCENE this)) (BaseAdaptiveQuality__uget_DEMO this)) (BaseAdaptiveQuality__uget_AVERAGE_MS this)) (jm_averageMs_0 (BaseAdaptiveQuality__uget_sampler this))) (BaseAdaptiveQuality__uget_TARGET_MS this)) (deref l_target)) (BaseAdaptiveQuality__uget_LATE_PERCENT this)) (jm_latePercent_0 (BaseAdaptiveQuality__uget_sampler this))) (BaseAdaptiveQuality__uget_QUALITY this)) (FrameQuality__s_name_1__hI (deref l_result))) (BaseAdaptiveQuality__uget_STABLE this)) (deref l_stable)) (BaseAdaptiveQuality__uget_NEXT_LAUNCH this)) (BaseAdaptiveQuality__uget_pendingLegacy this))) this (BaseAdaptiveQuality__uget_MEASURE_METHOD this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_result) != (BaseAdaptiveQuality__uget_saved this))))
        (jm_save_1__hI this (deref l_result))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BaseAdaptiveQuality__uset_saved this (deref l_result))
        _;
    if (jt (jb ((jt (deref l_stable)) or (jt (BaseAdaptiveQuality__uget_pendingLegacy this)))))
        return 0:i64
    (BaseAdaptiveQuality__uset_qualityLevel this (deref l_result))
    return 1:i64
# jsig BaseAdaptiveQuality__s_scaledSize_2__pII i64 i64 -> i64
fn BaseAdaptiveQuality__s_scaledSize_2__pII (p_size p_level)
    returning i64
    let p_size = (jI p_size)
    let p_level = (jI p_level)
    (BaseAdaptiveQuality__clinit)
    local l_size : i64 = p_size
    local l_level : i64 = p_level
    if (jt (jb ((jt (jb ((deref l_level) == (FrameQuality__sget_LOW)))) or (jt (jb ((deref l_level) == (FrameQuality__sget_MEDIUM)))))))
        return (jr_lmax 1:i64 (jidiv (ji ((deref l_size) * (do (if (jt (jb ((deref l_level) == (FrameQuality__sget_MEDIUM)))) 3:i64) (else 2:i64)))) 4:i64))
    return (deref l_size)

