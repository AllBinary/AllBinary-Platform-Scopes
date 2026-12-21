# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass FixedPoint extends Object
# jfield FixedPoint ONE
global FixedPoint__sinit = 0:i64
global FixedPoint__sv_instance = 0:i64
# jsig FixedPoint__sget_instance -> i64
fn FixedPoint__sget_instance ()
    returning i64
    (FixedPoint__clinit)
    return (deref FixedPoint__sv_instance)
# jsig FixedPoint__sset_instance i64 -> i64
fn FixedPoint__sset_instance (v)
    returning i64
    let v = (jI v)
    (FixedPoint__clinit)
    FixedPoint__sv_instance = v
    return v
# jsig FixedPoint__clinit -> i64
fn FixedPoint__clinit ()
    returning i64
    if ((deref FixedPoint__sinit) != 0:i64)
        return 0:i64
    FixedPoint__sinit = 1:i64
    (Object__clinit)
    FixedPoint__sv_instance = (FixedPoint__new_0)
    return 0:i64
# jsig FixedPoint__initFields i64 -> i64
fn FixedPoint__initFields (this)
    returning i64
    let this = (jI this)
    (FixedPoint__uset_ONE this (jishl 1:i64 16:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FixedPoint__init_0 i64 -> i64
fn FixedPoint__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FixedPoint__initFields this)
# jsig FixedPoint__new_0 -> i64
fn FixedPoint__new_0 ()
    returning i64
    (FixedPoint__clinit)
    local this : i64 = (jnew (deref jcid_FixedPoint) (deref jsize_FixedPoint))
    (FixedPoint__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FixedPoint__s_getInstance_0 -> i64
fn FixedPoint__s_getInstance_0 ()
    returning i64
    (FixedPoint__clinit)
    return (FixedPoint__sget_instance)
# jsig FixedPoint__m_toFixed_1__pD__xdouble i64 i64 -> i64
fn FixedPoint__m_toFixed_1__pD__xdouble (this p_val)
    returning i64
    let this = (jI this)
    let p_val = (jI p_val)
    local l_val : i64 = p_val
    return (jr_d2i (jd ((jf (deref l_val)) * (jf (jd 65536.0:f64)))))
# jsig FixedPoint__m_toFixed_1__pD__xfloat i64 i64 -> i64
fn FixedPoint__m_toFixed_1__pD__xfloat (this p_val)
    returning i64
    let this = (jI this)
    let p_val = (jI p_val)
    local l_val : i64 = p_val
    return (jr_d2i (jd2f (jd ((jf (deref l_val)) * (jf (jd 65536.0:f64))))))
# jsig FixedPoint__m_mul_2__pII i64 i64 i64 -> i64
fn FixedPoint__m_mul_2__pII (this p_a p_b)
    returning i64
    let this = (jI this)
    let p_a = (jI p_a)
    let p_b = (jI p_b)
    local l_a : i64 = p_a
    local l_b : i64 = p_b
    return (ji (jlshr (jlmul (deref l_a) (deref l_b)) 16:i64))
# jsig FixedPoint__m_div_2__pII i64 i64 i64 -> i64
fn FixedPoint__m_div_2__pII (this p_a p_b)
    returning i64
    let this = (jI this)
    let p_a = (jI p_a)
    let p_b = (jI p_b)
    local l_a : i64 = p_a
    local l_b : i64 = p_b
    return (ji (jldiv (jlshl (deref l_a) 16:i64) (deref l_b)))
# jsig FixedPoint__m_toInt_1__pI i64 i64 -> i64
fn FixedPoint__m_toInt_1__pI (this p_fixed)
    returning i64
    let this = (jI this)
    let p_fixed = (jI p_fixed)
    local l_fixed : i64 = p_fixed
    return (jishr (deref l_fixed) 16:i64)

