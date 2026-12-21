# Generated Code Do Not Modify
# jpackage org.allbinary.android
# jclass ToastUtil extends Object
# jfield ToastUtil logUtil
global ToastUtil__sinit = 0:i64
global ToastUtil__sv_instance = 0:i64
# jsig ToastUtil__sget_instance -> i64
fn ToastUtil__sget_instance ()
    returning i64
    (ToastUtil__clinit)
    return (deref ToastUtil__sv_instance)
# jsig ToastUtil__sset_instance i64 -> i64
fn ToastUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ToastUtil__clinit)
    ToastUtil__sv_instance = v
    return v
# jsig ToastUtil__clinit -> i64
fn ToastUtil__clinit ()
    returning i64
    if ((deref ToastUtil__sinit) != 0:i64)
        return 0:i64
    ToastUtil__sinit = 1:i64
    (Object__clinit)
    ToastUtil__sv_instance = (ToastUtil__new_0)
    return 0:i64
# jsig ToastUtil__initFields i64 -> i64
fn ToastUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ToastUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ToastUtil__init_0 i64 -> i64
fn ToastUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ToastUtil__initFields this)
# jsig ToastUtil__new_0 -> i64
fn ToastUtil__new_0 ()
    returning i64
    (ToastUtil__clinit)
    local this : i64 = (jnew (deref jcid_ToastUtil) (deref jsize_ToastUtil))
    (ToastUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToastUtil__s_getInstance_0 -> i64
fn ToastUtil__s_getInstance_0 ()
    returning i64
    (ToastUtil__clinit)
    return (ToastUtil__sget_instance)
# jsig ToastUtil__m_makeToast_4__pOOSI__xView_Context_String_int i64 i64 i64 i64 i64 -> i64
fn ToastUtil__m_makeToast_4__pOOSI__xView_Context_String_int (this p_view p_context p_message p_time)
    returning i64
    let this = (jI this)
    let p_view = (jI p_view)
    let p_context = (jI p_context)
    let p_message = (jI p_message)
    let p_time = (jI p_time)
    local l_view : i64 = p_view
    local l_context : i64 = p_context
    local l_message : i64 = p_message
    local l_time : i64 = p_time
    (jm_post_1__hO__xMakeToast (deref l_view) (MakeToast__new_3 (deref l_context) (deref l_message) (deref l_time)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MakeToast extends Object implements Runnable
# jfield MakeToast context string time
# jouter MakeToast ToastUtil
global MakeToast__sinit = 0:i64
# jsig MakeToast__clinit -> i64
fn MakeToast__clinit ()
    returning i64
    if ((deref MakeToast__sinit) != 0:i64)
        return 0:i64
    MakeToast__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MakeToast__initFields i64 -> i64
fn MakeToast__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MakeToast__init_3 i64 i64 i64 i64 -> i64
fn MakeToast__init_3 (this p_context p_string p_time)
    returning i64
    let this = (jI this)
    let p_context = (jI p_context)
    let p_string = (jI p_string)
    let p_time = (jI p_time)
    local l_context : i64 = p_context
    local l_string : i64 = p_string
    local l_time : i64 = p_time
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MakeToast__initFields this)
    (MakeToast__uset_context this (deref l_context))
    (MakeToast__uset_string this (deref l_string))
    (MakeToast__uset_time this (deref l_time))
    return 0:i64
# jsig MakeToast__new_3 i64 i64 i64 -> i64
fn MakeToast__new_3 (p_context p_string p_time)
    returning i64
    let p_context = (jI p_context)
    let p_string = (jI p_string)
    let p_time = (jI p_time)
    (MakeToast__clinit)
    local this : i64 = (jnew (deref jcid_MakeToast) (deref jsize_MakeToast))
    (MakeToast__init_3 (deref this) p_context p_string p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MakeToast__m_run_0 i64 -> i64
fn MakeToast__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_show_0 (Toast__s_makeText_3__hOSI (MakeToast__uget_context this) (MakeToast__uget_string this) (MakeToast__uget_time this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

