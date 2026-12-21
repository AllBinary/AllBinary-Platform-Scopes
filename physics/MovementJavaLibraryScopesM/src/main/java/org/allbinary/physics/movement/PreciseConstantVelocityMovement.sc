# Generated Code Do Not Modify
# jpackage org.allbinary.physics.movement
# jclass PreciseConstantVelocityMovement extends BasicConstantVelocityMovement
# jfield PreciseConstantVelocityMovement accumulatedX accumulatedY accumulatedZ factorValue
global PreciseConstantVelocityMovement__sinit = 0:i64
# jsig PreciseConstantVelocityMovement__clinit -> i64
fn PreciseConstantVelocityMovement__clinit ()
    returning i64
    if ((deref PreciseConstantVelocityMovement__sinit) != 0:i64)
        return 0:i64
    PreciseConstantVelocityMovement__sinit = 1:i64
    (BasicConstantVelocityMovement__clinit)
    return 0:i64
# jsig PreciseConstantVelocityMovement__initFields i64 -> i64
fn PreciseConstantVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    (PreciseConstantVelocityMovement__uset_factorValue this (jgetf_DEFAULT_SCALE_VALUE (ScaleFactorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreciseConstantVelocityMovement__init_2 i64 i64 i64 -> i64
fn PreciseConstantVelocityMovement__init_2 (this p_basicDecimal p_velocityProperties)
    returning i64
    let this = (jI this)
    let p_basicDecimal = (jI p_basicDecimal)
    let p_velocityProperties = (jI p_velocityProperties)
    local l_basicDecimal : i64 = p_basicDecimal
    local l_velocityProperties : i64 = p_velocityProperties
    (BasicConstantVelocityMovement__init_2 this (deref l_basicDecimal) (deref l_velocityProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreciseConstantVelocityMovement__initFields this)
    return 0:i64
# jsig PreciseConstantVelocityMovement__new_2 i64 i64 -> i64
fn PreciseConstantVelocityMovement__new_2 (p_basicDecimal p_velocityProperties)
    returning i64
    let p_basicDecimal = (jI p_basicDecimal)
    let p_velocityProperties = (jI p_velocityProperties)
    (PreciseConstantVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_PreciseConstantVelocityMovement) (deref jsize_PreciseConstantVelocityMovement))
    (PreciseConstantVelocityMovement__init_2 (deref this) p_basicDecimal p_velocityProperties)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreciseConstantVelocityMovement__m_init_3__pOII__xBasicDecimal_int_int i64 i64 i64 i64 -> i64
fn PreciseConstantVelocityMovement__m_init_3__pOII__xBasicDecimal_int_int (this p_speedBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    return 0:i64
# jsig PreciseConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn PreciseConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    local l_mathUtil : i64 = (MathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreciseConstantVelocityMovement__uset_accumulatedX this (ji (jladd (PreciseConstantVelocityMovement__uget_accumulatedX this) (jm_getUnscaled_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityProperties))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreciseConstantVelocityMovement__uset_accumulatedY this (ji (jladd (PreciseConstantVelocityMovement__uget_accumulatedY this) (jm_getUnscaled_0 (jm_getVelocityYBasicDecimalP_0 (deref l_velocityProperties))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreciseConstantVelocityMovement__uset_accumulatedZ this (ji (jladd (PreciseConstantVelocityMovement__uget_accumulatedZ this) (jm_getUnscaled_0 (jm_getVelocityZBasicDecimalP_0 (deref l_velocityProperties))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveDXYZ_3__hIII (deref l_layer) (jidiv (PreciseConstantVelocityMovement__uget_accumulatedX this) (PreciseConstantVelocityMovement__uget_factorValue this)) (jidiv (PreciseConstantVelocityMovement__uget_accumulatedY this) (PreciseConstantVelocityMovement__uget_factorValue this)) (jidiv (PreciseConstantVelocityMovement__uget_accumulatedZ this) (PreciseConstantVelocityMovement__uget_factorValue this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_abs_1__hI (deref l_mathUtil) (PreciseConstantVelocityMovement__uget_accumulatedX this)) > (PreciseConstantVelocityMovement__uget_factorValue this))))
        (PreciseConstantVelocityMovement__uset_accumulatedX this 0:i64)
        _;
    if (jt (jb ((jm_abs_1__hI (deref l_mathUtil) (PreciseConstantVelocityMovement__uget_accumulatedY this)) > (PreciseConstantVelocityMovement__uget_factorValue this))))
        (PreciseConstantVelocityMovement__uset_accumulatedY this 0:i64)
        _;
    if (jt (jb ((jm_abs_1__hI (deref l_mathUtil) (PreciseConstantVelocityMovement__uget_accumulatedZ this)) > (PreciseConstantVelocityMovement__uget_factorValue this))))
        (PreciseConstantVelocityMovement__uset_accumulatedZ this 0:i64)
        _;
    return 0:i64

