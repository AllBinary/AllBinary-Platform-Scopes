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
# jpackage org.allbinary.logic.communication.smtp.queue
# jclass BasicEmailQueue extends BasicQueue implements EmailQueueInterface
# jfield BasicEmailQueue logUtil
global BasicEmailQueue__sinit = 0:i64
global BasicEmailQueue__sv_instance = 0:i64
# jsig BasicEmailQueue__sget_instance -> i64
fn BasicEmailQueue__sget_instance ()
    returning i64
    (BasicEmailQueue__clinit)
    return (deref BasicEmailQueue__sv_instance)
# jsig BasicEmailQueue__sset_instance i64 -> i64
fn BasicEmailQueue__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicEmailQueue__clinit)
    BasicEmailQueue__sv_instance = v
    return v
global BasicEmailQueue__sv_basicEmailQueue = 0:i64
# jsig BasicEmailQueue__sget_basicEmailQueue -> i64
fn BasicEmailQueue__sget_basicEmailQueue ()
    returning i64
    (BasicEmailQueue__clinit)
    return (deref BasicEmailQueue__sv_basicEmailQueue)
# jsig BasicEmailQueue__sset_basicEmailQueue i64 -> i64
fn BasicEmailQueue__sset_basicEmailQueue (v)
    returning i64
    let v = (jI v)
    (BasicEmailQueue__clinit)
    BasicEmailQueue__sv_basicEmailQueue = v
    return v
# jsig BasicEmailQueue__clinit -> i64
fn BasicEmailQueue__clinit ()
    returning i64
    if ((deref BasicEmailQueue__sinit) != 0:i64)
        return 0:i64
    BasicEmailQueue__sinit = 1:i64
    (BasicQueue__clinit)
    BasicEmailQueue__sv_instance = (BasicEmailQueue__new_0)
    return 0:i64
# jsig BasicEmailQueue__initFields i64 -> i64
fn BasicEmailQueue__initFields (this)
    returning i64
    let this = (jI this)
    (BasicEmailQueue__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEmailQueue__init_0 i64 -> i64
fn BasicEmailQueue__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicQueue__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEmailQueue__initFields this)
    return 0:i64
# jsig BasicEmailQueue__new_0 -> i64
fn BasicEmailQueue__new_0 ()
    returning i64
    (BasicEmailQueue__clinit)
    local this : i64 = (jnew (deref jcid_BasicEmailQueue) (deref jsize_BasicEmailQueue))
    (BasicEmailQueue__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicEmailQueue__s_getInstance_0 -> i64
fn BasicEmailQueue__s_getInstance_0 ()
    returning i64
    (BasicEmailQueue__clinit)
    if (jt (jb ((BasicEmailQueue__sget_basicEmailQueue) == 0:i64)))
        (BasicEmailQueue__sset_basicEmailQueue (BasicEmailQueue__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicEmailQueue__sget_basicEmailQueue)
# jsig BasicEmailQueue__m_offer_1__pO__xEmailInterface i64 i64 -> i64
fn BasicEmailQueue__m_offer_1__pO__xEmailInterface (this p_emailInterface)
    returning i64
    let this = (jI this)
    let p_emailInterface = (jI p_emailInterface)
    local l_emailInterface : i64 = p_emailInterface
    (jm_offer_1__hO__xAny this (deref l_emailInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_post_1__hO__xEmailInterface this (deref l_emailInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig BasicEmailQueue__m_remove_1__pO__xEmailInterface i64 i64 -> i64
fn BasicEmailQueue__m_remove_1__pO__xEmailInterface (this p_emailInterface)
    returning i64
    let this = (jI this)
    let p_emailInterface = (jI p_emailInterface)
    local l_emailInterface : i64 = p_emailInterface
    (jm_remove_1__hO__xAny this (deref l_emailInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEmailQueue__m_remove_0 i64 -> i64
fn BasicEmailQueue__m_remove_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicEmailQueue__m_post_1__pO__xEmailInterface i64 i64 -> i64
fn BasicEmailQueue__m_post_1__pO__xEmailInterface (this p_emailInterface)
    returning i64
    let this = (jI this)
    let p_emailInterface = (jI p_emailInterface)
    local l_emailInterface : i64 = p_emailInterface
    if (jt (jm_send_1__hO__xEmailInterface this (deref l_emailInterface)))
        (jm_remove_1__hO__xEmailInterface this (deref l_emailInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processAllUnsent_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicEmailQueue__m_processAllUnsent_0 i64 -> i64
fn BasicEmailQueue__m_processAllUnsent_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (BasicEmailQueue__uget_queueVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69207 : bool = true
    loop ()
        if (not (deref jfirst_N69207))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69207 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_emailInterface : i64 = (jm_get_1__hI (BasicEmailQueue__uget_queueVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_send_1__hO__xEmailInterface this (deref l_emailInterface)))
            (jm_remove_1__hO__xEmailInterface this (deref l_emailInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processAllUnsent_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEmailQueue__m_send_1__pO__xEmailInterface i64 i64 -> i64
fn BasicEmailQueue__m_send_1__pO__xEmailInterface (this p_emailInterface)
    returning i64
    let this = (jI this)
    let p_emailInterface = (jI p_emailInterface)
    local l_emailInterface : i64 = p_emailInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicEmailQueue__uget_logUtil this) (jr_concat (jr_str "Sending: ") (jm_log_0 (deref l_emailInterface))) this (jr_str "send"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (Transport__s_send_1__hU (jm_getMimeMessage_0 (deref l_emailInterface)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicEmailQueue__uget_logUtil this) (jr_concat (jr_str "Email Send Debug: ") (jm_getDebugInfo_0 (deref l_emailInterface))) this (jr_str "send"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicEmailQueue__uget_logUtil this) (jr_concat (jr_str "Failed Email Send Debug: ") (jm_getDebugInfo_0 (deref l_emailInterface))) this (jr_str "send") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

