# Generated Code Do Not Modify
# jpackage org.allbinary.logic.math
# jclass MathUtil extends Object
# jfield MathUtil ACCURACY
global MathUtil__sinit = 0:i64
global MathUtil__sv_instance = 0:i64
# jsig MathUtil__sget_instance -> i64
fn MathUtil__sget_instance ()
    returning i64
    (MathUtil__clinit)
    return (deref MathUtil__sv_instance)
# jsig MathUtil__sset_instance i64 -> i64
fn MathUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MathUtil__clinit)
    MathUtil__sv_instance = v
    return v
# jsig MathUtil__clinit -> i64
fn MathUtil__clinit ()
    returning i64
    if ((deref MathUtil__sinit) != 0:i64)
        return 0:i64
    MathUtil__sinit = 1:i64
    (Object__clinit)
    MathUtil__sv_instance = (MathUtil__new_0)
    return 0:i64
# jsig MathUtil__initFields i64 -> i64
fn MathUtil__initFields (this)
    returning i64
    let this = (jI this)
    (MathUtil__uset_ACCURACY this 100:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MathUtil__init_0 i64 -> i64
fn MathUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MathUtil__initFields this)
# jsig MathUtil__new_0 -> i64
fn MathUtil__new_0 ()
    returning i64
    (MathUtil__clinit)
    local this : i64 = (jnew (deref jcid_MathUtil) (deref jsize_MathUtil))
    (MathUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MathUtil__s_getInstance_0 -> i64
fn MathUtil__s_getInstance_0 ()
    returning i64
    (MathUtil__clinit)
    return (MathUtil__sget_instance)
# jsig MathUtil__m_getTotalDigits_1__pI i64 i64 -> i64
fn MathUtil__m_getTotalDigits_1__pI (this p_digits)
    returning i64
    let this = (jI this)
    let p_digits = (jI p_digits)
    local l_digits : i64 = p_digits
    local l_total : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_digits) > 0:i64)))
            l_digits = (jidiv (deref l_digits) 10:i64)
            l_total = (ji ((deref l_total) + 1:i64))
            repeat;
        else
            break;
    return (deref l_total)
# jsig MathUtil__m_sqrt_1__pI i64 i64 -> i64
fn MathUtil__m_sqrt_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jb ((deref l_value) <= 1:i64)))
        return (deref l_value)
    local l_accumulated : i64 = (jishr (deref l_value) 1:i64)
    local l_result : i64 = (jishr (ji ((deref l_accumulated) + (jidiv (deref l_value) (deref l_accumulated)))) 1:i64)
    local jfirst_N66096 : bool = true
    loop ()
        if ((not (deref jfirst_N66096)) and (not (jt (jb ((deref l_accumulated) > (deref l_result))))))
            break;
        jfirst_N66096 = false
        l_accumulated = (deref l_result)
        l_result = (jishr (ji ((deref l_accumulated) + (jidiv (deref l_value) (deref l_accumulated)))) 1:i64)
        repeat;
    return (deref l_accumulated)
# jsig MathUtil__m_sqrtd_1__pI i64 i64 -> i64
fn MathUtil__m_sqrtd_1__pI (this p_x)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    local l_x : i64 = p_x
    if (jt (jb ((deref l_x) == 0:i64)))
        return (jd 0.0:f64)
    if (jt (jb ((deref l_x) < 0:i64)))
        return (jd (0.0:f64 - (jf (jd 1.0:f64))))
    local l_result : i64 = (jl2d (deref l_x))
    local l_index : i64 = 0:i64
    local jfirst_N66452 : bool = true
    loop ()
        if (not (deref jfirst_N66452))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66452 = false
        if (not (jt (jb ((deref l_index) < (MathUtil__uget_ACCURACY this)))))
            break;
        l_result = (jd ((jf (jd ((jf (deref l_result)) + (jf (jd ((jf (jl2d (deref l_x))) / (jf (deref l_result)))))))) / (jf (jd 2.0:f64))))
        repeat;
    return (deref l_result)
# jsig MathUtil__m_abs_1__pI i64 i64 -> i64
fn MathUtil__m_abs_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (do (if (jt (jb ((deref l_value) < 0:i64))) (ji (0:i64 - (deref l_value)))) (else (deref l_value)))
# jsig MathUtil__m_abslong_1__pL i64 i64 -> i64
fn MathUtil__m_abslong_1__pL (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (do (if (jt (jb ((deref l_value) < 0:i64))) (jlneg (deref l_value))) (else (deref l_value)))
# jsig MathUtil__m_min_2__pII i64 i64 i64 -> i64
fn MathUtil__m_min_2__pII (this p_value p_value2)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_value2 = (jI p_value2)
    local l_value : i64 = p_value
    local l_value2 : i64 = p_value2
    return (do (if (jt (jb ((deref l_value) <= (deref l_value2)))) (deref l_value)) (else (deref l_value2)))
# jsig MathUtil__m_max_2__pII i64 i64 i64 -> i64
fn MathUtil__m_max_2__pII (this p_value p_value2)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_value2 = (jI p_value2)
    local l_value : i64 = p_value
    local l_value2 : i64 = p_value2
    return (do (if (jt (jb ((deref l_value) >= (deref l_value2)))) (deref l_value)) (else (deref l_value2)))

