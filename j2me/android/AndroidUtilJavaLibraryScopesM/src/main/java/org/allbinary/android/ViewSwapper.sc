# Generated Code Do Not Modify
# jpackage org.allbinary.android
# jclass ViewSwapper extends Object
# jfield ViewSwapper rootViewId activity currentMainViewId mainViewArray topViewArray
global ViewSwapper__sinit = 0:i64
global ViewSwapper__sv_NULL_VIEW_ARRAY = 0:i64
# jsig ViewSwapper__sget_NULL_VIEW_ARRAY -> i64
fn ViewSwapper__sget_NULL_VIEW_ARRAY ()
    returning i64
    (ViewSwapper__clinit)
    return (deref ViewSwapper__sv_NULL_VIEW_ARRAY)
# jsig ViewSwapper__sset_NULL_VIEW_ARRAY i64 -> i64
fn ViewSwapper__sset_NULL_VIEW_ARRAY (v)
    returning i64
    let v = (jI v)
    (ViewSwapper__clinit)
    ViewSwapper__sv_NULL_VIEW_ARRAY = v
    return v
# jsig ViewSwapper__clinit -> i64
fn ViewSwapper__clinit ()
    returning i64
    if ((deref ViewSwapper__sinit) != 0:i64)
        return 0:i64
    ViewSwapper__sinit = 1:i64
    (Object__clinit)
    ViewSwapper__sv_NULL_VIEW_ARRAY = (jr_newArray 0:i64)
    return 0:i64
# jsig ViewSwapper__initFields i64 -> i64
fn ViewSwapper__initFields (this)
    returning i64
    let this = (jI this)
    (ViewSwapper__uset_currentMainViewId this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewSwapper__uset_mainViewArray this (ViewSwapper__sget_NULL_VIEW_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewSwapper__uset_topViewArray this (ViewSwapper__sget_NULL_VIEW_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewSwapper__init_2 i64 i64 i64 -> i64
fn ViewSwapper__init_2 (this p_activity p_rootViewId)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    let p_rootViewId = (jI p_rootViewId)
    local l_activity : i64 = p_activity
    local l_rootViewId : i64 = p_rootViewId
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewSwapper__initFields this)
    (ViewSwapper__uset_activity this (deref l_activity))
    (ViewSwapper__uset_rootViewId this (deref l_rootViewId))
    return 0:i64
# jsig ViewSwapper__new_2 i64 i64 -> i64
fn ViewSwapper__new_2 (p_activity p_rootViewId)
    returning i64
    let p_activity = (jI p_activity)
    let p_rootViewId = (jI p_rootViewId)
    (ViewSwapper__clinit)
    local this : i64 = (jnew (deref jcid_ViewSwapper) (deref jsize_ViewSwapper))
    (ViewSwapper__init_2 (deref this) p_activity p_rootViewId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewSwapper__m_setMainViews_1__pA__xViewA i64 i64 -> i64
fn ViewSwapper__m_setMainViews_1__pA__xViewA (this p_viewArray)
    returning i64
    let this = (jI this)
    let p_viewArray = (jI p_viewArray)
    local l_viewArray : i64 = p_viewArray
    (ViewSwapper__uset_mainViewArray this (deref l_viewArray))
    return 0:i64
# jsig ViewSwapper__m_setTopViewArray_1__pA__xViewA i64 i64 -> i64
fn ViewSwapper__m_setTopViewArray_1__pA__xViewA (this p_topViewArray)
    returning i64
    let this = (jI this)
    let p_topViewArray = (jI p_topViewArray)
    local l_topViewArray : i64 = p_topViewArray
    (ViewSwapper__uset_topViewArray this (deref l_topViewArray))
    return 0:i64
# jsig ViewSwapper__m_setMainView_1__pI i64 i64 -> i64
fn ViewSwapper__m_setMainView_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_viewGroup : i64 = (jm_findViewById_1__hI (ViewSwapper__uget_activity this) (ViewSwapper__uget_rootViewId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_id) != (ViewSwapper__uget_currentMainViewId this))))
        local l_index : i64 = 0:i64
        local jfirst_N66398 : bool = true
        loop ()
            if (not (deref jfirst_N66398))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N66398 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (ViewSwapper__uget_topViewArray this))))))
                break;
            (jm_removeView_1__hO (deref l_viewGroup) (jr_aget (ViewSwapper__uget_topViewArray this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N66529 : bool = true
        loop ()
            if (not (deref jfirst_N66529))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N66529 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (ViewSwapper__uget_mainViewArray this))))))
                break;
            if (jt (jb ((deref l_id) != (jm_getId_0 (jr_aget (ViewSwapper__uget_mainViewArray this) (deref l_index))))))
                (jm_removeView_1__hO (deref l_viewGroup) (jr_aget (ViewSwapper__uget_mainViewArray this) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N66715 : bool = true
        loop ()
            if (not (deref jfirst_N66715))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N66715 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (ViewSwapper__uget_mainViewArray this))))))
                break;
            if (jt (jb ((deref l_id) == (jm_getId_0 (jr_aget (ViewSwapper__uget_mainViewArray this) (deref l_index))))))
                (jm_addView_1__hO (deref l_viewGroup) (jr_aget (ViewSwapper__uget_mainViewArray this) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                (ViewSwapper__uset_currentMainViewId this (deref l_id))
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N66929 : bool = true
        loop ()
            if (not (deref jfirst_N66929))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N66929 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (ViewSwapper__uget_topViewArray this))))))
                break;
            (jm_addView_1__hO (deref l_viewGroup) (jr_aget (ViewSwapper__uget_topViewArray this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

