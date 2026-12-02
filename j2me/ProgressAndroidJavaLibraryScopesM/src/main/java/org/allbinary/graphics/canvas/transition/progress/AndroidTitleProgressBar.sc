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
# jclass AndroidTitleProgressBar extends ProgressCanvas
# jfield AndroidTitleProgressBar showTitleProgressBarRunnable dismissTitleProgressBarRunnable progressDialogPortionSetProgressRunnable progressDialogSetProgressRunnable progressActivity portion
global AndroidTitleProgressBar__sinit = 0:i64
# jsig AndroidTitleProgressBar__clinit -> i64
fn AndroidTitleProgressBar__clinit ()
    returning i64
    if ((deref AndroidTitleProgressBar__sinit) != 0:i64)
        return 0:i64
    AndroidTitleProgressBar__sinit = 1:i64
    (ProgressCanvas__clinit)
    return 0:i64
# jsig AndroidTitleProgressBar__initFields i64 -> i64
fn AndroidTitleProgressBar__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidTitleProgressBar__uset_showTitleProgressBarRunnable this (ShowTitleProgressBarRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_dismissTitleProgressBarRunnable this (DismissTitleProgressBarRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_progressDialogPortionSetProgressRunnable this (TitleProgressBarPortionSetProgressRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_progressDialogSetProgressRunnable this (TitleProgressBarSetProgressRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_progressActivity this (NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_portion this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidTitleProgressBar__init_3 i64 i64 i64 i64 -> i64
fn AndroidTitleProgressBar__init_3 (this p_title p_backgroundBasicColor p_foregroundBasicColor)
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
    (AndroidTitleProgressBar__initFields this)
    return 0:i64
# jsig AndroidTitleProgressBar__new_3 i64 i64 i64 -> i64
fn AndroidTitleProgressBar__new_3 (p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (AndroidTitleProgressBar__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar) (deref jsize_AndroidTitleProgressBar))
    (AndroidTitleProgressBar__init_3 (deref this) p_title p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar__m_init_1__pO i64 i64 -> i64
fn AndroidTitleProgressBar__m_init_1__pO (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    (AndroidTitleProgressBar__uset_progressActivity this (deref l_activity))
    return 0:i64
# jsig AndroidTitleProgressBar__m_isInitialized_0 i64 -> i64
fn AndroidTitleProgressBar__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((AndroidTitleProgressBar__uget_progressActivity this) != (NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY))))
        return 1:i64
    else
        return 0:i64
# jsig AndroidTitleProgressBar__m_start_0 i64 -> i64
fn AndroidTitleProgressBar__m_start_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (AndroidTitleProgressBar__uget_logUtil this) (jgetf_START (AndroidTitleProgressBar__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (AndroidTitleProgressBar__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (ProgressCanvas__m_start_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidTitleProgressBar__uget_progressActivity this) (AndroidTitleProgressBar__uget_showTitleProgressBarRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidTitleProgressBar__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (AndroidTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidTitleProgressBar__m_end_0 i64 -> i64
fn AndroidTitleProgressBar__m_end_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (AndroidTitleProgressBar__uget_logUtil this) (jgetf_START (AndroidTitleProgressBar__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (AndroidTitleProgressBar__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidTitleProgressBar__uget_progressActivity this) (AndroidTitleProgressBar__uget_dismissTitleProgressBarRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        (ProgressCanvas__m_end_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidTitleProgressBar__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (AndroidTitleProgressBar__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidTitleProgressBar__m_addPortion_3__pISI i64 i64 i64 i64 -> i64
fn AndroidTitleProgressBar__m_addPortion_3__pISI (this p_value p_text p_index)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    let p_index = (jI p_index)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    local l_index : i64 = p_index
    loop ()
        (ProgressCanvas__m_addPortion_3__hISI this (deref l_value) (deref l_text) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (AndroidTitleProgressBar__uset_portion this (deref l_value))
        (jm_runOnUiThread_1__hO (AndroidTitleProgressBar__uget_progressActivity this) (AndroidTitleProgressBar__uget_progressDialogPortionSetProgressRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (AndroidTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidTitleProgressBar__uget_commonStrings this)) this (AndroidTitleProgressBar__uget_ADD_PORTION this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidTitleProgressBar__m_addNormalPortion_2__pIS i64 i64 i64 -> i64
fn AndroidTitleProgressBar__m_addNormalPortion_2__pIS (this p_value p_text)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    loop ()
        (ProgressCanvas__m_addNormalPortion_2__hIS this (deref l_value) (deref l_text))
        if ((deref jexc) != 0:i64)
            break;
        (AndroidTitleProgressBar__uset_portion this (deref l_value))
        (jm_runOnUiThread_1__hO (AndroidTitleProgressBar__uget_progressActivity this) (AndroidTitleProgressBar__uget_progressDialogPortionSetProgressRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (AndroidTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidTitleProgressBar__uget_commonStrings this)) this (AndroidTitleProgressBar__uget_ADD_PORTION this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidTitleProgressBar__m_setValue_1__pI i64 i64 -> i64
fn AndroidTitleProgressBar__m_setValue_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (ProgressCanvas__m_setValue_1__hI this (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_runOnUiThread_1__hO (AndroidTitleProgressBar__uget_progressActivity this) (AndroidTitleProgressBar__uget_progressDialogSetProgressRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidTitleProgressBar__uget_logUtil this) (jgetf_EXCEPTION (AndroidTitleProgressBar__uget_commonStrings this)) this (jr_str "setValue") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidTitleProgressBar__m_waitUntilDisplayed_0 i64 -> i64
fn AndroidTitleProgressBar__m_waitUntilDisplayed_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar__m_paint_1__pO i64 i64 -> i64
fn AndroidTitleProgressBar__m_paint_1__pO (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jclass TitleProgressBarSetProgressRunnable extends ProgressCanvas implements Runnable
# jfield TitleProgressBarSetProgressRunnable jouter androidTitleProgressBar
# jouter TitleProgressBarSetProgressRunnable AndroidTitleProgressBar
global TitleProgressBarSetProgressRunnable__sinit = 0:i64
# jsig TitleProgressBarSetProgressRunnable__clinit -> i64
fn TitleProgressBarSetProgressRunnable__clinit ()
    returning i64
    if ((deref TitleProgressBarSetProgressRunnable__sinit) != 0:i64)
        return 0:i64
    TitleProgressBarSetProgressRunnable__sinit = 1:i64
    (ProgressCanvas__clinit)
    return 0:i64
# jsig TitleProgressBarSetProgressRunnable__initFields i64 -> i64
fn TitleProgressBarSetProgressRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar__init_1 i64 i64 -> i64
fn AndroidTitleProgressBar__init_1 (this p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (ProgressCanvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__initFields this)
    (AndroidTitleProgressBar__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar__new_1 i64 -> i64
fn AndroidTitleProgressBar__new_1 (p_androidTitleProgressBar)
    returning i64
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar) (deref jsize_AndroidTitleProgressBar))
    (AndroidTitleProgressBar__init_1 (deref this) p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar__m_run_0 i64 -> i64
fn AndroidTitleProgressBar__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_value : i64 = (jr_d2i (jm_getValue_0 (AndroidTitleProgressBar__uget_androidTitleProgressBar this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onTitleProgressBarSetProgress_1__hI (jgetf_progressActivity (AndroidTitleProgressBar__uget_androidTitleProgressBar this)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass TitleProgressBarPortionSetProgressRunnable extends ProgressCanvas implements Runnable
# jfield TitleProgressBarPortionSetProgressRunnable jouter androidTitleProgressBar
# jouter TitleProgressBarPortionSetProgressRunnable AndroidTitleProgressBar
global TitleProgressBarPortionSetProgressRunnable__sinit = 0:i64
# jsig TitleProgressBarPortionSetProgressRunnable__clinit -> i64
fn TitleProgressBarPortionSetProgressRunnable__clinit ()
    returning i64
    if ((deref TitleProgressBarPortionSetProgressRunnable__sinit) != 0:i64)
        return 0:i64
    TitleProgressBarPortionSetProgressRunnable__sinit = 1:i64
    (ProgressCanvas__clinit)
    return 0:i64
# jsig TitleProgressBarPortionSetProgressRunnable__initFields i64 -> i64
fn TitleProgressBarPortionSetProgressRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar__init_1 i64 i64 -> i64
fn AndroidTitleProgressBar__init_1 (this p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (ProgressCanvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__initFields this)
    (AndroidTitleProgressBar__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar__new_1 i64 -> i64
fn AndroidTitleProgressBar__new_1 (p_androidTitleProgressBar)
    returning i64
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar) (deref jsize_AndroidTitleProgressBar))
    (AndroidTitleProgressBar__init_1 (deref this) p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar__m_run_0 i64 -> i64
fn AndroidTitleProgressBar__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_value : i64 = (ji (jd2f (jd ((jf (jm_getValue_0 (AndroidTitleProgressBar__uget_androidTitleProgressBar this))) + (jf (jd2f (jd ((jf (jm_getMaxValue_0 (AndroidTitleProgressBar__uget_androidTitleProgressBar this))) / (jf (jgetf_portion (AndroidTitleProgressBar__uget_androidTitleProgressBar this)))))))))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onTitleProgressBarSetProgress_1__hI (jgetf_progressActivity (AndroidTitleProgressBar__uget_androidTitleProgressBar this)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ShowTitleProgressBarRunnable extends ProgressCanvas implements Runnable
# jfield ShowTitleProgressBarRunnable jouter androidTitleProgressBar
# jouter ShowTitleProgressBarRunnable AndroidTitleProgressBar
global ShowTitleProgressBarRunnable__sinit = 0:i64
# jsig ShowTitleProgressBarRunnable__clinit -> i64
fn ShowTitleProgressBarRunnable__clinit ()
    returning i64
    if ((deref ShowTitleProgressBarRunnable__sinit) != 0:i64)
        return 0:i64
    ShowTitleProgressBarRunnable__sinit = 1:i64
    (ProgressCanvas__clinit)
    return 0:i64
# jsig ShowTitleProgressBarRunnable__initFields i64 -> i64
fn ShowTitleProgressBarRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar__init_1 i64 i64 -> i64
fn AndroidTitleProgressBar__init_1 (this p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (ProgressCanvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__initFields this)
    (AndroidTitleProgressBar__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar__new_1 i64 -> i64
fn AndroidTitleProgressBar__new_1 (p_androidTitleProgressBar)
    returning i64
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar) (deref jsize_AndroidTitleProgressBar))
    (AndroidTitleProgressBar__init_1 (deref this) p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar__m_run_0 i64 -> i64
fn AndroidTitleProgressBar__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_maxValue : i64 = (jr_d2i (jm_getMaxValue_0 (AndroidTitleProgressBar__uget_androidTitleProgressBar this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onShowTitleProgressBar_2__hIZ (jgetf_progressActivity (AndroidTitleProgressBar__uget_androidTitleProgressBar this)) (deref l_maxValue) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass DismissTitleProgressBarRunnable extends ProgressCanvas implements Runnable
# jfield DismissTitleProgressBarRunnable jouter androidTitleProgressBar
# jouter DismissTitleProgressBarRunnable AndroidTitleProgressBar
global DismissTitleProgressBarRunnable__sinit = 0:i64
# jsig DismissTitleProgressBarRunnable__clinit -> i64
fn DismissTitleProgressBarRunnable__clinit ()
    returning i64
    if ((deref DismissTitleProgressBarRunnable__sinit) != 0:i64)
        return 0:i64
    DismissTitleProgressBarRunnable__sinit = 1:i64
    (ProgressCanvas__clinit)
    return 0:i64
# jsig DismissTitleProgressBarRunnable__initFields i64 -> i64
fn DismissTitleProgressBarRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar__init_1 i64 i64 -> i64
fn AndroidTitleProgressBar__init_1 (this p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (ProgressCanvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__initFields this)
    (AndroidTitleProgressBar__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar__new_1 i64 -> i64
fn AndroidTitleProgressBar__new_1 (p_androidTitleProgressBar)
    returning i64
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar) (deref jsize_AndroidTitleProgressBar))
    (AndroidTitleProgressBar__init_1 (deref this) p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar__m_run_0 i64 -> i64
fn AndroidTitleProgressBar__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_onDismissTitleProgressBar_0 (jgetf_progressActivity (AndroidTitleProgressBar__uget_androidTitleProgressBar this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

