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
    (AndroidTitleProgressBar__uset_showTitleProgressBarRunnable this (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_dismissTitleProgressBarRunnable this (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_progressDialogPortionSetProgressRunnable this (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar__uset_progressDialogSetProgressRunnable this (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__new_2 this this))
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
# jsig AndroidTitleProgressBar__m_init_1__pO__xProgressActivityInterface i64 i64 -> i64
fn AndroidTitleProgressBar__m_init_1__pO__xProgressActivityInterface (this p_activity)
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
# jsig AndroidTitleProgressBar__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AndroidTitleProgressBar__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jclass AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable extends Object implements Runnable
# jfield AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable jouter androidTitleProgressBar
# jouter AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable AndroidTitleProgressBar
global AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__sinit = 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__clinit -> i64
fn AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__clinit ()
    returning i64
    if ((deref AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__sinit) != 0:i64)
        return 0:i64
    AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__initFields i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__init_2 i64 i64 i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__init_2 (this p_jouter p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__uset_jouter this p_jouter)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__initFields this)
    (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__new_2 i64 i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__new_2 (p_jouter p_androidTitleProgressBar)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable) (deref jsize_AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable))
    (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__init_2 (deref this) p_jouter p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__m_run_0 i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_value : i64 = (jr_d2i (jm_getValue_0 (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__uget_androidTitleProgressBar this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onTitleProgressBarSetProgress_1__hI (jgetf_progressActivity (AndroidTitleProgressBar_TitleProgressBarSetProgressRunnable__uget_androidTitleProgressBar this)) (deref l_value))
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
# jclass AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable extends Object implements Runnable
# jfield AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable jouter androidTitleProgressBar
# jouter AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable AndroidTitleProgressBar
global AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__sinit = 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__clinit -> i64
fn AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__clinit ()
    returning i64
    if ((deref AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__sinit) != 0:i64)
        return 0:i64
    AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__initFields i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__init_2 i64 i64 i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__init_2 (this p_jouter p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__uset_jouter this p_jouter)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__initFields this)
    (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__new_2 i64 i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__new_2 (p_jouter p_androidTitleProgressBar)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable) (deref jsize_AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable))
    (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__init_2 (deref this) p_jouter p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__m_run_0 i64 -> i64
fn AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_value : i64 = (ji (jd2f (jd ((jf (jm_getValue_0 (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__uget_androidTitleProgressBar this))) + (jf (jd2f (jd ((jf (jm_getMaxValue_0 (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__uget_androidTitleProgressBar this))) / (jf (jgetf_portion (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__uget_androidTitleProgressBar this)))))))))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onTitleProgressBarSetProgress_1__hI (jgetf_progressActivity (AndroidTitleProgressBar_TitleProgressBarPortionSetProgressRunnable__uget_androidTitleProgressBar this)) (deref l_value))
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
# jclass AndroidTitleProgressBar_ShowTitleProgressBarRunnable extends Object implements Runnable
# jfield AndroidTitleProgressBar_ShowTitleProgressBarRunnable jouter androidTitleProgressBar
# jouter AndroidTitleProgressBar_ShowTitleProgressBarRunnable AndroidTitleProgressBar
global AndroidTitleProgressBar_ShowTitleProgressBarRunnable__sinit = 0:i64
# jsig AndroidTitleProgressBar_ShowTitleProgressBarRunnable__clinit -> i64
fn AndroidTitleProgressBar_ShowTitleProgressBarRunnable__clinit ()
    returning i64
    if ((deref AndroidTitleProgressBar_ShowTitleProgressBarRunnable__sinit) != 0:i64)
        return 0:i64
    AndroidTitleProgressBar_ShowTitleProgressBarRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidTitleProgressBar_ShowTitleProgressBarRunnable__initFields i64 -> i64
fn AndroidTitleProgressBar_ShowTitleProgressBarRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar_ShowTitleProgressBarRunnable__init_2 i64 i64 i64 -> i64
fn AndroidTitleProgressBar_ShowTitleProgressBarRunnable__init_2 (this p_jouter p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__uset_jouter this p_jouter)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__initFields this)
    (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar_ShowTitleProgressBarRunnable__new_2 i64 i64 -> i64
fn AndroidTitleProgressBar_ShowTitleProgressBarRunnable__new_2 (p_jouter p_androidTitleProgressBar)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar_ShowTitleProgressBarRunnable) (deref jsize_AndroidTitleProgressBar_ShowTitleProgressBarRunnable))
    (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__init_2 (deref this) p_jouter p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar_ShowTitleProgressBarRunnable__m_run_0 i64 -> i64
fn AndroidTitleProgressBar_ShowTitleProgressBarRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_maxValue : i64 = (jr_d2i (jm_getMaxValue_0 (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__uget_androidTitleProgressBar this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onShowTitleProgressBar_2__hIZ (jgetf_progressActivity (AndroidTitleProgressBar_ShowTitleProgressBarRunnable__uget_androidTitleProgressBar this)) (deref l_maxValue) 0:i64)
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
# jclass AndroidTitleProgressBar_DismissTitleProgressBarRunnable extends Object implements Runnable
# jfield AndroidTitleProgressBar_DismissTitleProgressBarRunnable jouter androidTitleProgressBar
# jouter AndroidTitleProgressBar_DismissTitleProgressBarRunnable AndroidTitleProgressBar
global AndroidTitleProgressBar_DismissTitleProgressBarRunnable__sinit = 0:i64
# jsig AndroidTitleProgressBar_DismissTitleProgressBarRunnable__clinit -> i64
fn AndroidTitleProgressBar_DismissTitleProgressBarRunnable__clinit ()
    returning i64
    if ((deref AndroidTitleProgressBar_DismissTitleProgressBarRunnable__sinit) != 0:i64)
        return 0:i64
    AndroidTitleProgressBar_DismissTitleProgressBarRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidTitleProgressBar_DismissTitleProgressBarRunnable__initFields i64 -> i64
fn AndroidTitleProgressBar_DismissTitleProgressBarRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidTitleProgressBar_DismissTitleProgressBarRunnable__init_2 i64 i64 i64 -> i64
fn AndroidTitleProgressBar_DismissTitleProgressBarRunnable__init_2 (this p_jouter p_androidTitleProgressBar)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__uset_jouter this p_jouter)
    local l_androidTitleProgressBar : i64 = p_androidTitleProgressBar
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__initFields this)
    (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__uset_androidTitleProgressBar this (deref l_androidTitleProgressBar))
    return 0:i64
# jsig AndroidTitleProgressBar_DismissTitleProgressBarRunnable__new_2 i64 i64 -> i64
fn AndroidTitleProgressBar_DismissTitleProgressBarRunnable__new_2 (p_jouter p_androidTitleProgressBar)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_androidTitleProgressBar = (jI p_androidTitleProgressBar)
    (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__clinit)
    local this : i64 = (jnew (deref jcid_AndroidTitleProgressBar_DismissTitleProgressBarRunnable) (deref jsize_AndroidTitleProgressBar_DismissTitleProgressBarRunnable))
    (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__init_2 (deref this) p_jouter p_androidTitleProgressBar)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidTitleProgressBar_DismissTitleProgressBarRunnable__m_run_0 i64 -> i64
fn AndroidTitleProgressBar_DismissTitleProgressBarRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_onDismissTitleProgressBar_0 (jgetf_progressActivity (AndroidTitleProgressBar_DismissTitleProgressBarRunnable__uget_androidTitleProgressBar this)))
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

