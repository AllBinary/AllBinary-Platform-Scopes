# Generated Code Do Not Modify
# jpackage org.allbinary.thread
# jclass ThreadObjectUtil extends Object
# jfield ThreadObjectUtil NULL_PRIORITY_RUNNABLE
global ThreadObjectUtil__sinit = 0:i64
global ThreadObjectUtil__sv_instance = 0:i64
# jsig ThreadObjectUtil__sget_instance -> i64
fn ThreadObjectUtil__sget_instance ()
    returning i64
    (ThreadObjectUtil__clinit)
    return (deref ThreadObjectUtil__sv_instance)
# jsig ThreadObjectUtil__sset_instance i64 -> i64
fn ThreadObjectUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThreadObjectUtil__clinit)
    ThreadObjectUtil__sv_instance = v
    return v
# jsig ThreadObjectUtil__clinit -> i64
fn ThreadObjectUtil__clinit ()
    returning i64
    if ((deref ThreadObjectUtil__sinit) != 0:i64)
        return 0:i64
    ThreadObjectUtil__sinit = 1:i64
    (Object__clinit)
    ThreadObjectUtil__sv_instance = (ThreadObjectUtil__new_0)
    return 0:i64
# jsig ThreadObjectUtil__initFields i64 -> i64
fn ThreadObjectUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ThreadObjectUtil__uset_NULL_PRIORITY_RUNNABLE this (NullPriorityRunnable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadObjectUtil__init_0 i64 -> i64
fn ThreadObjectUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThreadObjectUtil__initFields this)
# jsig ThreadObjectUtil__new_0 -> i64
fn ThreadObjectUtil__new_0 ()
    returning i64
    (ThreadObjectUtil__clinit)
    local this : i64 = (jnew (deref jcid_ThreadObjectUtil) (deref jsize_ThreadObjectUtil))
    (ThreadObjectUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreadObjectUtil__s_getInstance_0 -> i64
fn ThreadObjectUtil__s_getInstance_0 ()
    returning i64
    (ThreadObjectUtil__clinit)
    return (ThreadObjectUtil__sget_instance)
# jsig ThreadObjectUtil__m_notifyObject_1__pO__xAny i64 i64 -> i64
fn ThreadObjectUtil__m_notifyObject_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_notify_0 (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadObjectUtil__m_waitObject_1__pO__xAny i64 i64 -> i64
fn ThreadObjectUtil__m_waitObject_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_wait_0 (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadObjectUtil__m_waitObjectFor_2__pOL__xAny_long i64 i64 i64 -> i64
fn ThreadObjectUtil__m_waitObjectFor_2__pOL__xAny_long (this p_anyType p_delay)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_delay = (jI p_delay)
    local l_anyType : i64 = p_anyType
    local l_delay : i64 = p_delay
    (jm_waitFor_2__hOL__xAny_long (TsUtil__s_getInstance_0) (deref l_anyType) (deref l_delay))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadObjectUtil__m_processThread_1__pO__xRunnable i64 i64 -> i64
fn ThreadObjectUtil__m_processThread_1__pO__xRunnable (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    local l_thread : i64 = (Thread__new_1 (deref l_runnable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_start_0 (deref l_thread))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

