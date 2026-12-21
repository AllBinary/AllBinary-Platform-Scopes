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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass AndroidBasicTitleProgressBar extends ProgressCanvas implements DisplayChangeEventListener
# jfield AndroidBasicTitleProgressBar showTitleProgressBarRunnable dismissTitleProgressBarRunnable titleProgressDialogPortionSetProgressRunnable titleProgressDialogSetProgressRunnable midletActivity portion IMAGE image animation
global AndroidBasicTitleProgressBar__sinit = 0:i64
global AndroidBasicTitleProgressBar__sv_RESOURCE = 0:i64
# jsig AndroidBasicTitleProgressBar__sget_RESOURCE -> i64
fn AndroidBasicTitleProgressBar__sget_RESOURCE ()
    returning i64
    (AndroidBasicTitleProgressBar__clinit)
    return (deref AndroidBasicTitleProgressBar__sv_RESOURCE)
# jsig AndroidBasicTitleProgressBar__sset_RESOURCE i64 -> i64
fn AndroidBasicTitleProgressBar__sset_RESOURCE (v)
    returning i64
    let v = (jI v)
    (AndroidBasicTitleProgressBar__clinit)
    AndroidBasicTitleProgressBar__sv_RESOURCE = v
    return v
global AndroidBasicTitleProgressBar__sv_background = 0:i64
# jsig AndroidBasicTitleProgressBar__sget_background -> i64
fn AndroidBasicTitleProgressBar__sget_background ()
    returning i64
    (AndroidBasicTitleProgressBar__clinit)
    return (deref AndroidBasicTitleProgressBar__sv_background)
# jsig AndroidBasicTitleProgressBar__sset_background i64 -> i64
fn AndroidBasicTitleProgressBar__sset_background (v)
    returning i64
    let v = (jI v)
    (AndroidBasicTitleProgressBar__clinit)
    AndroidBasicTitleProgressBar__sv_background = v
    return v
# jsig AndroidBasicTitleProgressBar__clinit -> i64
fn AndroidBasicTitleProgressBar__clinit ()
    returning i64
    if ((deref AndroidBasicTitleProgressBar__sinit) != 0:i64)
        return 0:i64
    AndroidBasicTitleProgressBar__sinit = 1:i64
    (ProgressCanvas__clinit)
    AndroidBasicTitleProgressBar__sv_RESOURCE = (jr_str "ProgressImage")
    return 0:i64
# jsig AndroidBasicTitleProgressBar__initFields i64 -> i64
fn AndroidBasicTitleProgressBar__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidBasicTitleProgressBar__uset_showTitleProgressBarRunnable this (NullRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_dismissTitleProgressBarRunnable this (NullRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_titleProgressDialogPortionSetProgressRunnable this (NullRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_titleProgressDialogSetProgressRunnable this (NullRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_midletActivity this (AndroidUtil__sget_NULL_ACTIVITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_portion this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_IMAGE this (jr_newArray 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_image this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__init_3 i64 i64 i64 i64 -> i64
fn AndroidBasicTitleProgressBar__init_3 (this p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ProgressCanvas__init_3 this (deref l_title) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (DisplayChangeEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AndroidBasicTitleProgressBar__uget_IMAGE this))
    local l_index : i64 = 0:i64
    local jfirst_N86668 : bool = true
    loop ()
        if (not (deref jfirst_N86668))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N86668 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index) (NullImage__sget_NULL_IMAGE))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__new_3 i64 i64 i64 -> i64
fn AndroidBasicTitleProgressBar__new_3 (p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (AndroidBasicTitleProgressBar__clinit)
    local this : i64 = (jnew (deref jcid_AndroidBasicTitleProgressBar) (deref jsize_AndroidBasicTitleProgressBar))
    (AndroidBasicTitleProgressBar__init_3 (deref this) p_title p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidBasicTitleProgressBar__m_init_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((AndroidBasicTitleProgressBar__sget_background) != 0:i64)))
            (jm_addResource_2__hSO__xString_Integer (ResourceUtil__s_getInstance_0) (AndroidBasicTitleProgressBar__sget_RESOURCE) (Integer__new_1 (AndroidBasicTitleProgressBar__sget_background)))
            if ((deref jexc) != 0:i64)
                break;
            (GameFeatureImageCacheFactory__s_init_0)
            if ((deref jexc) != 0:i64)
                break;
            (AndroidBasicTitleProgressBar__uset_image this (jm_getWithKey_1__hS (ImageCacheFactory__s_getInstance_0) (AndroidBasicTitleProgressBar__sget_RESOURCE)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_INIT (AndroidBasicTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_initActivity_1__pO__xActivity i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_initActivity_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    loop ()
        if (jt (jb ((AndroidBasicTitleProgressBar__uget_midletActivity this) != (deref l_activity))))
            (AndroidBasicTitleProgressBar__uset_midletActivity this (deref l_activity))
            (AndroidBasicTitleProgressBar__uset_showTitleProgressBarRunnable this (ShowTitleProgressBarRunnable__new_2 (AndroidBasicTitleProgressBar__uget_midletActivity this) this))
            if ((deref jexc) != 0:i64)
                break;
            (AndroidBasicTitleProgressBar__uset_dismissTitleProgressBarRunnable this (DismissTitleProgressBarRunnable__new_2 (AndroidBasicTitleProgressBar__uget_midletActivity this) this))
            if ((deref jexc) != 0:i64)
                break;
            (AndroidBasicTitleProgressBar__uset_titleProgressDialogSetProgressRunnable this (TitleProgressBarSetProgressRunnable__new_2 (AndroidBasicTitleProgressBar__uget_midletActivity this) this))
            if ((deref jexc) != 0:i64)
                break;
            (AndroidBasicTitleProgressBar__uset_titleProgressDialogPortionSetProgressRunnable this (TitleProgressBarPortionSetProgressRunnable__new_2 (AndroidBasicTitleProgressBar__uget_midletActivity this) this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_loadProgressImages_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_updateCurrent_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_INIT (AndroidBasicTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_updateCurrent_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_updateCurrent_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jnot (jm_isBackground_0 this)))
            (AndroidBasicTitleProgressBar__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((AndroidBasicTitleProgressBar__sget_background) != 0:i64)))
                local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                local l_currentImage : i64 = 0:i64
                if (jt (jm_isPortrait_0 (deref l_displayInfo)))
                    l_currentImage = (jm_getImage_1__hI this 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    l_currentImage = (jm_getImage_1__hI this 2:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jb ((deref l_currentImage) == 0:i64)))
                    (AndroidBasicTitleProgressBar__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (AndroidBasicTitleProgressBar__uset_animation this (ImageAnimation__new_2 (deref l_currentImage) (AnimationBehavior__s_getInstance_0)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_UPDATE (AndroidBasicTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    loop ()
        (jm_loadProgressImages_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateCurrent_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jr_concat (jgetf_EXCEPTION_LABEL (AndroidBasicTitleProgressBar__uget_commonStrings this)) (jm_getStackTrace_1__hU (ExceptionUtil__s_getInstance_0) (deref l_e))) this (jgetf_ON_DISPLAY_CHANGE_EVENT (AndroidBasicTitleProgressBar__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AndroidBasicTitleProgressBar__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_loadProgressImages_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_loadProgressImages_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_lastWidth : i64 = (jm_getLastWidth_0 (deref l_displayInfo))
        if ((deref jexc) != 0:i64)
            break;
        local l_lastHeight : i64 = (jm_getLastHeight_0 (deref l_displayInfo))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isPortraitWH_2__hII (deref l_displayInfo) (deref l_lastWidth) (deref l_lastHeight)))
            (jm_setImages_3__hIII this 0:i64 (deref l_lastWidth) (deref l_lastHeight))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_setImages_3__hIII this 2:i64 (deref l_lastWidth) (deref l_lastHeight))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IllegalArgumentException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jr_concat (jr_str "IllegalArgumentException ") (jm_getStackTrace_1__hU (ExceptionUtil__s_getInstance_0) (deref l_e))) this (jr_str "loadProgressImages"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AndroidBasicTitleProgressBar__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jr_concat (jgetf_EXCEPTION_LABEL (AndroidBasicTitleProgressBar__uget_commonStrings this)) (jm_getStackTrace_1__hU (ExceptionUtil__s_getInstance_0) (deref l_e))) this (jr_str "loadProgressImages"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (AndroidBasicTitleProgressBar__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_isInitialized_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((AndroidBasicTitleProgressBar__uget_midletActivity this) != (AndroidUtil__sget_NULL_ACTIVITY))))
        return 1:i64
    else
        return 0:i64
# jsig AndroidBasicTitleProgressBar__m_start_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_start_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_START (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (AndroidBasicTitleProgressBar__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (ProgressCanvas__m_start_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidBasicTitleProgressBar__uget_midletActivity this) (AndroidBasicTitleProgressBar__uget_showTitleProgressBarRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (AndroidBasicTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_end_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_end_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_START (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (AndroidBasicTitleProgressBar__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidBasicTitleProgressBar__uget_midletActivity this) (AndroidBasicTitleProgressBar__uget_dismissTitleProgressBarRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        (ProgressCanvas__m_end_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (AndroidBasicTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_addEarlyPortion_3__pISI i64 i64 i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_addEarlyPortion_3__pISI (this p_value p_text p_index)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    let p_index = (jI p_index)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    local l_index : i64 = p_index
    loop ()
        (AndroidBasicTitleProgressBar__uset_portion this (deref l_value))
        (ProgressCanvas__m_addEarlyPortion_3__hISI this (deref l_value) (deref l_text) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((AndroidBasicTitleProgressBar__uget_midletActivity this) != (AndroidUtil__sget_NULL_ACTIVITY))))
            (jm_runOnUiThread_1__hO (AndroidBasicTitleProgressBar__uget_midletActivity this) (AndroidBasicTitleProgressBar__uget_titleProgressDialogPortionSetProgressRunnable this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (AndroidBasicTitleProgressBar__uget_ADD_PORTION this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_addPortion_3__pISI i64 i64 i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_addPortion_3__pISI (this p_value p_text p_index)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    let p_index = (jI p_index)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    local l_index : i64 = p_index
    loop ()
        (AndroidBasicTitleProgressBar__uset_portion this (deref l_value))
        (ProgressCanvas__m_addPortion_3__hISI this (deref l_value) (deref l_text) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidBasicTitleProgressBar__uget_midletActivity this) (AndroidBasicTitleProgressBar__uget_titleProgressDialogPortionSetProgressRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (AndroidBasicTitleProgressBar__uget_ADD_PORTION this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_addNormalPortion_2__pIS i64 i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_addNormalPortion_2__pIS (this p_value p_text)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    loop ()
        (AndroidBasicTitleProgressBar__uset_portion this (deref l_value))
        (ProgressCanvas__m_addNormalPortion_2__hIS this (deref l_value) (deref l_text))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidBasicTitleProgressBar__uget_midletActivity this) (AndroidBasicTitleProgressBar__uget_titleProgressDialogPortionSetProgressRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (AndroidBasicTitleProgressBar__uget_ADD_PORTION this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_setValue_1__pI i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_setValue_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (ProgressCanvas__m_setValue_1__hI this (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidBasicTitleProgressBar__uget_midletActivity this) (AndroidBasicTitleProgressBar__uget_titleProgressDialogSetProgressRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jr_str "setValue") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_waitUntilDisplayed_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_waitUntilDisplayed_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_setImages_3__pIII i64 i64 i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_setImages_3__pIII (this p_index p_lastWidth p_lastHeight)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_lastWidth = (jI p_lastWidth)
    let p_lastHeight = (jI p_lastHeight)
    local l_index : i64 = p_index
    local l_lastWidth : i64 = p_lastWidth
    local l_lastHeight : i64 = p_lastHeight
    local l_image : i64 = (AndroidBasicTitleProgressBar__uget_image this)
    if (jt (jb ((deref l_image) != (NullImage__sget_NULL_IMAGE))))
        if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_FULL_SCREEN (MainFeatureFactory__s_getInstance_0))))
            if (jt (jb ((jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index)) == (NullImage__sget_NULL_IMAGE))))
                (jr_aset (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index) (jm_createImage2_7__hUODDDDZ (ImageScaleUtil__s_getInstance_0) (ImageCacheFactory__s_getInstance_0) (deref l_image) (jd2f (jl2d (deref l_lastWidth))) (jd2f (jl2d (jm_getWidth_0 (deref l_image)))) (jd2f (jd ((jf (jd2f (jl2d (deref l_lastHeight)))) - (jf (jd 20.0:f64))))) (jd2f (jl2d (jm_getHeight_0 (deref l_image)))) 0:i64))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            local l_nextIndex : i64 = (ji ((deref l_index) + 1:i64))
            if (jt (jb ((jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_nextIndex)) == (NullImage__sget_NULL_IMAGE))))
                (jr_aset (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_nextIndex) (jm_createImage2_7__hUODDDDZ (ImageScaleUtil__s_getInstance_0) (ImageCacheFactory__s_getInstance_0) (deref l_image) (jd2f (jl2d (deref l_lastWidth))) (jd2f (jl2d (jm_getWidth_0 (deref l_image)))) (jd2f (jd ((jf (jd2f (jl2d (deref l_lastHeight)))) - (jf (jd 28.0:f64))))) (jd2f (jl2d (jm_getHeight_0 (deref l_image)))) 0:i64))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_initOpenGL_1__pO__xGraphics i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_initOpenGL_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_START (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_INIT (AndroidBasicTitleProgressBar__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_image this (jm_getWithKey_1__hS (GameFeatureImageCacheFactory__s_getInstance_0) (AndroidBasicTitleProgressBar__sget_RESOURCE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_preResourceImageUtil : i64 = (PreResourceImageUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AndroidBasicTitleProgressBar__uget_IMAGE this))
    local l_index : i64 = 0:i64
    local jfirst_N91994 : bool = true
    loop ()
        if (not (deref jfirst_N91994))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N91994 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index)) != (NullImage__sget_NULL_IMAGE))))
            (jr_aset (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index) (jm_encapsulate_1__hO (deref l_preResourceImageUtil) (jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateCurrent_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_update_1__pO__xGraphics i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_update_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_putF_3__hSOS (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_START (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_UPDATE (AndroidBasicTitleProgressBar__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initOpenGL_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidBasicTitleProgressBar__uset_image this (jm_getWithKey_1__hS (GameFeatureImageCacheFactory__s_getInstance_0) (AndroidBasicTitleProgressBar__sget_RESOURCE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_preResourceImageUtil : i64 = (PreResourceImageUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AndroidBasicTitleProgressBar__uget_IMAGE this))
    local l_index : i64 = 0:i64
    local jfirst_N92509 : bool = true
    loop ()
        if (not (deref jfirst_N92509))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N92509 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index)) != (NullImage__sget_NULL_IMAGE))))
            (jm_update_2__hOO (deref l_preResourceImageUtil) (deref l_graphics) (jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_getImage_1__pI i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_getImage_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_image : i64 = (NullImage__sget_NULL_IMAGE)
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_FULL_SCREEN (MainFeatureFactory__s_getInstance_0))))
        l_image = (jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_image = (jr_aget (AndroidBasicTitleProgressBar__uget_IMAGE this) (ji ((deref l_index) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_image)
# jsig AndroidBasicTitleProgressBar__m_paint2_1__pO__xGraphics i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_paint2_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        (jm_paintXY_3__hOII__xGraphics_int_int (AndroidBasicTitleProgressBar__uget_animation this) (deref l_graphics) 0:i64 20:i64)
        if ((deref jexc) != 0:i64)
            break;
        (ProgressCanvas__m_paint2_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidBasicTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidBasicTitleProgressBar__uget_commonStrings this)) this (jgetf_PAINT (AndroidBasicTitleProgressBar__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__s_setBackgroundResource_1__pI i64 -> i64
fn AndroidBasicTitleProgressBar__s_setBackgroundResource_1__pI (p_background)
    returning i64
    let p_background = (jI p_background)
    (AndroidBasicTitleProgressBar__clinit)
    local l_background : i64 = p_background
    (AndroidBasicTitleProgressBar__sset_background (deref l_background))
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_setBackground_1__pZ i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_setBackground_1__pZ (this p_background)
    returning i64
    let this = (jI this)
    let p_background = (jI p_background)
    local l_background : i64 = p_background
    (ProgressCanvas__m_setBackground_1__hZ this (deref l_background))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateCurrent_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_setPortion_1__pI i64 i64 -> i64
fn AndroidBasicTitleProgressBar__m_setPortion_1__pI (this p_portion)
    returning i64
    let this = (jI this)
    let p_portion = (jI p_portion)
    local l_portion : i64 = p_portion
    (AndroidBasicTitleProgressBar__uset_portion this (deref l_portion))
    return 0:i64
# jsig AndroidBasicTitleProgressBar__m_getPortion_0 i64 -> i64
fn AndroidBasicTitleProgressBar__m_getPortion_0 (this)
    returning i64
    let this = (jI this)
    return (AndroidBasicTitleProgressBar__uget_portion this)

