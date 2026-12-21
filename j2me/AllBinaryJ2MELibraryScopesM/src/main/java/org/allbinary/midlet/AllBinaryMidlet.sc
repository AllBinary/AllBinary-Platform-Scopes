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
# jpackage org.allbinary.midlet
# jclass AllBinaryMidlet extends MIDlet implements CommandListener
# jfield AllBinaryMidlet logUtil commonStrings SET_DISPLAY SETTING_ _DISPLAY_ SETTING_NO_TITLE hashtable midletDestroyed
global AllBinaryMidlet__sinit = 0:i64
global AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET = 0:i64
# jsig AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET -> i64
fn AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET ()
    returning i64
    (AllBinaryMidlet__clinit)
    return (deref AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET)
# jsig AllBinaryMidlet__sset_NULL_ALLBINARY_MIDLET i64 -> i64
fn AllBinaryMidlet__sset_NULL_ALLBINARY_MIDLET (v)
    returning i64
    let v = (jI v)
    (AllBinaryMidlet__clinit)
    AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET = v
    return v
# jsig AllBinaryMidlet__clinit -> i64
fn AllBinaryMidlet__clinit ()
    returning i64
    if ((deref AllBinaryMidlet__sinit) != 0:i64)
        return 0:i64
    AllBinaryMidlet__sinit = 1:i64
    (MIDlet__clinit)
    AllBinaryMidlet__sv_NULL_ALLBINARY_MIDLET = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig AllBinaryMidlet__initFields i64 -> i64
fn AllBinaryMidlet__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryMidlet__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset_SET_DISPLAY this (jr_str "setDisplay"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset_SETTING_ this (jr_str "Setting: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset__DISPLAY_ this (jr_str " Display: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset_SETTING_NO_TITLE this (jr_str "Setting: No Title, Display: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMidlet__s_getNullInstance_0 -> i64
fn AllBinaryMidlet__s_getNullInstance_0 ()
    returning i64
    (AllBinaryMidlet__clinit)
    if (jt (jb ((AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (AllBinaryMidlet__sset_NULL_ALLBINARY_MIDLET (AllBinaryMidlet__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AllBinaryMidlet__sget_NULL_ALLBINARY_MIDLET)
# jsig AllBinaryMidlet__init_0 i64 -> i64
fn AllBinaryMidlet__init_0 (this)
    returning i64
    let this = (jI this)
    (MIDlet__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__initFields this)
    (jm_putF_3__hSOS (AllBinaryMidlet__uget_logUtil this) (jgetf_CONSTRUCTOR (AllBinaryMidlet__uget_commonStrings this)) this (jr_str "AllBinaryMidlet::AllBinaryMidlet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMidlet__new_0 -> i64
fn AllBinaryMidlet__new_0 ()
    returning i64
    (AllBinaryMidlet__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryMidlet) (deref jsize_AllBinaryMidlet))
    (AllBinaryMidlet__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryMidlet__m_setDisplay_1__pO__xDisplayable i64 i64 -> i64
fn AllBinaryMidlet__m_setDisplay_1__pO__xDisplayable (this p_newDisplay)
    returning i64
    let this = (jI this)
    let p_newDisplay = (jI p_newDisplay)
    local l_newDisplay : i64 = p_newDisplay
    local l_title : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_newDisplay) != (NullCanvas__sget_NULL_CANVAS))))
        l_title = (jm_getTitle_0 (deref l_newDisplay))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (AllBinaryMidlet__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (AllBinaryMidlet__uget_SETTING_ this)) (deref l_title)) (AllBinaryMidlet__uget__DISPLAY_ this)) (jm_toString_1__hO__xDisplayable (StringUtil__s_getInstance_0) (deref l_newDisplay)))) this (AllBinaryMidlet__uget_SET_DISPLAY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_display : i64 = (jm_getDisplay_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrent_1__hO__xDisplayable (deref l_display) (deref l_newDisplay))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMidlet__m_getDisplay_0 i64 -> i64
fn AllBinaryMidlet__m_getDisplay_0 (this)
    returning i64
    let this = (jI this)
    return (Display__s_getDisplay_1__hO this)
# jsig AllBinaryMidlet__m_getCurrentDisplayable_0 i64 -> i64
fn AllBinaryMidlet__m_getCurrentDisplayable_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCurrent_0 (Display__s_getDisplay_1__hO this))
# jsig AllBinaryMidlet__m_setDestroyed_1__pZ i64 i64 -> i64
fn AllBinaryMidlet__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (AllBinaryMidlet__uset_midletDestroyed this (deref l_destroyed))
    return 0:i64
# jsig AllBinaryMidlet__m_isDestroyed_0 i64 -> i64
fn AllBinaryMidlet__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryMidlet__uget_midletDestroyed this)
# jsig AllBinaryMidlet__m_startApp_0 i64 -> i64
fn AllBinaryMidlet__m_startApp_0 (this)
    returning i64
    let this = (jI this)
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMidlet__m_pauseApp_0 i64 -> i64
fn AllBinaryMidlet__m_pauseApp_0 (this)
    returning i64
    let this = (jI this)
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMidlet__m_destroyAppInRunnable_2__pZZ i64 i64 i64 -> i64
fn AllBinaryMidlet__m_destroyAppInRunnable_2__pZZ (this p_unconditional p_isProgress)
    returning i64
    let this = (jI this)
    let p_unconditional = (jI p_unconditional)
    let p_isProgress = (jI p_isProgress)
    local l_unconditional : i64 = p_unconditional
    local l_isProgress : i64 = p_isProgress
    return 0:i64
# jsig AllBinaryMidlet__m_destroyApp_1__pZ i64 i64 -> i64
fn AllBinaryMidlet__m_destroyApp_1__pZ (this p_unconditional)
    returning i64
    let this = (jI this)
    let p_unconditional = (jI p_unconditional)
    local l_unconditional : i64 = p_unconditional
    local l_METHOD_NAME : i64 = (jr_str "AllBinaryMidlet::destroyApp")
    loop ()
        (jm_putF_3__hSOS (AllBinaryMidlet__uget_logUtil this) (jgetf_START (AllBinaryMidlet__uget_commonStrings this)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (Memory__s_getInfo_0) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDestroyed_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinaryMidlet__uget_logUtil this) (jgetf_EXCEPTION (AllBinaryMidlet__uget_commonStrings this)) this (deref l_METHOD_NAME) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryMidlet__m_setStartStateHashtable_1__pO__xABHashtable i64 i64 -> i64
fn AllBinaryMidlet__m_setStartStateHashtable_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    (jm_putF_3__hSOS (AllBinaryMidlet__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_1__hO__xABHashtable (StringUtil__s_getInstance_0) (deref l_hashtable)))) this (jr_str "setStartStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMidlet__uset_hashtable this (deref l_hashtable))
    return 0:i64
# jsig AllBinaryMidlet__m_getStartStateHashtable_0 i64 -> i64
fn AllBinaryMidlet__m_getStartStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryMidlet__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_1__hO (StringUtil__s_getInstance_0) (AllBinaryMidlet__uget_hashtable this)))) this (jr_str "getStartStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryMidlet__uget_hashtable this)
# jsig AllBinaryMidlet__m_getCurrentStateHashtable_0 i64 -> i64
fn AllBinaryMidlet__m_getCurrentStateHashtable_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinaryMidlet__uget_logUtil this) (jgetf_START (AllBinaryMidlet__uget_commonStrings this)) this (jr_str "getStateHashtable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig AllBinaryMidlet__m_commandAction_2__pOO__xCommand_Displayable i64 i64 i64 -> i64
fn AllBinaryMidlet__m_commandAction_2__pOO__xCommand_Displayable (this p_command p_displayable)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_displayable = (jI p_displayable)
    local l_command : i64 = p_command
    local l_displayable : i64 = p_displayable
    return 0:i64

