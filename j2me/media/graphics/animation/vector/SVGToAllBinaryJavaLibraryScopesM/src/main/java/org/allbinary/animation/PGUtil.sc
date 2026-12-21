# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass PGUtil extends Object
global PGUtil__sinit = 0:i64
global PGUtil__sv_instance = 0:i64
# jsig PGUtil__sget_instance -> i64
fn PGUtil__sget_instance ()
    returning i64
    (PGUtil__clinit)
    return (deref PGUtil__sv_instance)
# jsig PGUtil__sset_instance i64 -> i64
fn PGUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PGUtil__clinit)
    PGUtil__sv_instance = v
    return v
# jsig PGUtil__clinit -> i64
fn PGUtil__clinit ()
    returning i64
    if ((deref PGUtil__sinit) != 0:i64)
        return 0:i64
    PGUtil__sinit = 1:i64
    (Object__clinit)
    PGUtil__sv_instance = (PGUtil__new_0)
    return 0:i64
# jsig PGUtil__initFields i64 -> i64
fn PGUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PGUtil__init_0 i64 -> i64
fn PGUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PGUtil__initFields this)
# jsig PGUtil__new_0 -> i64
fn PGUtil__new_0 ()
    returning i64
    (PGUtil__clinit)
    local this : i64 = (jnew (deref jcid_PGUtil) (deref jsize_PGUtil))
    (PGUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PGUtil__s_getInstance_0 -> i64
fn PGUtil__s_getInstance_0 ()
    returning i64
    (PGUtil__clinit)
    return (PGUtil__sget_instance)
# jsig PGUtil__m_flattenCubicBezier_12__pIIIIIIIIAAAI__xint_int_int_int_int_int_int_int_intA_intA_intA_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PGUtil__m_flattenCubicBezier_12__pIIIIIIIIAAAI__xint_int_int_int_int_int_int_int_intA_intA_intA_int (this p_x0 p_y0 p_x1 p_y1 p_x2 p_y2 p_x3 p_y3 p_outX p_outY p_count p_maxPoints)
    returning i64
    let this = (jI this)
    let p_x0 = (jI p_x0)
    let p_y0 = (jI p_y0)
    let p_x1 = (jI p_x1)
    let p_y1 = (jI p_y1)
    let p_x2 = (jI p_x2)
    let p_y2 = (jI p_y2)
    let p_x3 = (jI p_x3)
    let p_y3 = (jI p_y3)
    let p_outX = (jI p_outX)
    let p_outY = (jI p_outY)
    let p_count = (jI p_count)
    let p_maxPoints = (jI p_maxPoints)
    local l_x0 : i64 = p_x0
    local l_y0 : i64 = p_y0
    local l_x1 : i64 = p_x1
    local l_y1 : i64 = p_y1
    local l_x2 : i64 = p_x2
    local l_y2 : i64 = p_y2
    local l_x3 : i64 = p_x3
    local l_y3 : i64 = p_y3
    local l_outX : i64 = p_outX
    local l_outY : i64 = p_outY
    local l_count : i64 = p_count
    local l_maxPoints : i64 = p_maxPoints
    local l_fixedPoint : i64 = (FixedPoint__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_steps : i64 = 10:i64
    local l_i : i64 = 1:i64
    local jfirst_N65848 : bool = true
    loop ()
        if (not (deref jfirst_N65848))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N65848 = false
        if (not (jt (jb ((deref l_i) <= (deref l_steps)))))
            break;
        local l_t : i64 = (jm_div_2__hII (deref l_fixedPoint) (jm_toFixed_1__hD (deref l_fixedPoint) (jl2d (deref l_i))) (jm_toFixed_1__hI (deref l_fixedPoint) (deref l_steps)))
        if ((deref jexc) != 0:i64)
            break;
        local l_mt : i64 = (ji ((jgetf_ONE (deref l_fixedPoint)) - (deref l_t)))
        local l_mt3 : i64 = (jm_mul_2__hII (deref l_fixedPoint) (jm_mul_2__hII (deref l_fixedPoint) (deref l_mt) (deref l_mt)) (deref l_mt))
        if ((deref jexc) != 0:i64)
            break;
        local l_mt2t3 : i64 = (ji (3:i64 * (jm_mul_2__hII (deref l_fixedPoint) (jm_mul_2__hII (deref l_fixedPoint) (deref l_mt) (deref l_mt)) (deref l_t))))
        if ((deref jexc) != 0:i64)
            break;
        local l_mtt23 : i64 = (ji (3:i64 * (jm_mul_2__hII (deref l_fixedPoint) (jm_mul_2__hII (deref l_fixedPoint) (deref l_mt) (deref l_t)) (deref l_t))))
        if ((deref jexc) != 0:i64)
            break;
        local l_t3 : i64 = (jm_mul_2__hII (deref l_fixedPoint) (jm_mul_2__hII (deref l_fixedPoint) (deref l_t) (deref l_t)) (deref l_t))
        if ((deref jexc) != 0:i64)
            break;
        local l_x : i64 = (ji ((ji ((ji ((jm_mul_2__hII (deref l_fixedPoint) (deref l_mt3) (deref l_x0)) + (jm_mul_2__hII (deref l_fixedPoint) (deref l_mt2t3) (deref l_x1)))) + (jm_mul_2__hII (deref l_fixedPoint) (deref l_mtt23) (deref l_x2)))) + (jm_mul_2__hII (deref l_fixedPoint) (deref l_t3) (deref l_x3))))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (ji ((ji ((ji ((jm_mul_2__hII (deref l_fixedPoint) (deref l_mt3) (deref l_y0)) + (jm_mul_2__hII (deref l_fixedPoint) (deref l_mt2t3) (deref l_y1)))) + (jm_mul_2__hII (deref l_fixedPoint) (deref l_mtt23) (deref l_y2)))) + (jm_mul_2__hII (deref l_fixedPoint) (deref l_t3) (deref l_y3))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (deref l_count) 0:i64) < (deref l_maxPoints))))
            (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_x))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_y))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

