# Generated Code Do Not Modify
# jpackage org.allbinary.time
# jclass StupidTimer extends Object
# jfield StupidTimer logUtil commonStrings nullUtil threadObjectUtil
global StupidTimer__sinit = 0:i64
# jsig StupidTimer__clinit -> i64
fn StupidTimer__clinit ()
    returning i64
    if ((deref StupidTimer__sinit) != 0:i64)
        return 0:i64
    StupidTimer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StupidTimer__initFields i64 -> i64
fn StupidTimer__initFields (this)
    returning i64
    let this = (jI this)
    (StupidTimer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StupidTimer__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StupidTimer__uset_nullUtil this (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StupidTimer__uset_threadObjectUtil this (ThreadObjectUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StupidTimer__init_0 i64 -> i64
fn StupidTimer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StupidTimer__initFields this)
# jsig StupidTimer__new_0 -> i64
fn StupidTimer__new_0 ()
    returning i64
    (StupidTimer__clinit)
    local this : i64 = (jnew (deref jcid_StupidTimer) (deref jsize_StupidTimer))
    (StupidTimer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StupidTimer__m_visitBool_1__pO__xVisitor i64 i64 -> i64
fn StupidTimer__m_visitBool_1__pO__xVisitor (this p_visitorInterface)
    returning i64
    let this = (jI this)
    let p_visitorInterface = (jI p_visitorInterface)
    local l_visitorInterface : i64 = p_visitorInterface
    local l_result : i64 = (jm_visit_1__hU (deref l_visitorInterface) (jgetf_NULL_OBJECT (StupidTimer__uget_nullUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result2 : i64 = (jm_booleanValue_0 (deref l_result))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_result2)
# jsig StupidTimer__m_visit_2__pOO__xVisitor_TimeDelayHelper i64 i64 i64 -> i64
fn StupidTimer__m_visit_2__pOO__xVisitor_TimeDelayHelper (this p_visitorInterface p_timeDelayHelper)
    returning i64
    let this = (jI this)
    let p_visitorInterface = (jI p_visitorInterface)
    let p_timeDelayHelper = (jI p_timeDelayHelper)
    local l_visitorInterface : i64 = p_visitorInterface
    local l_timeDelayHelper : i64 = p_timeDelayHelper
    local l_tookTooLong : i64 = 0:i64
    local l_WAITING_FOR : i64 = (jr_str "Waiting for: ")
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_WAITING_FOR)) (jm_toString_1__hO__xVisitor (StringUtil__s_getInstance_0) (deref l_visitorInterface)))) this (jgetf_VISIT (StupidTimer__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jm_visitBool_1__hO__xVisitor this (deref l_visitorInterface)))
            if (jt (jb ((jirem (deref l_index) 10:i64) == 0:i64)))
                (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (deref l_WAITING_FOR)) (deref l_index))) this (jgetf_VISIT (StupidTimer__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_index = (ji ((deref l_index) + 1:i64))
            (jm_waitObjectFor_2__hOI (StupidTimer__uget_threadObjectUtil this) this 1800:i64)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isTimeTNT_0 (deref l_timeDelayHelper)))
                l_tookTooLong = 1:i64
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_tookTooLong))
        (jm_put_4__hSOSO (StupidTimer__uget_logUtil this) (jgetf_EXCEPTION (StupidTimer__uget_commonStrings this)) this (jgetf_VISIT (StupidTimer__uget_commonStrings this)) (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Took Too Long: ")) (jm_toString_1__hO__xVisitor (StringUtil__s_getInstance_0) (deref l_visitorInterface))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_timeDelayHelper)) this (jgetf_VISIT (StupidTimer__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig StupidTimer__m_stopWaiting_0 i64 -> i64
fn StupidTimer__m_stopWaiting_0 (this)
    returning i64
    let this = (jI this)
    (jm_notifyObject_1__hO (StupidTimer__uget_threadObjectUtil this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

