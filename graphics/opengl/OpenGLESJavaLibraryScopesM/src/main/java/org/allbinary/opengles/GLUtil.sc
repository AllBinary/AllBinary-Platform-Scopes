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
# jpackage org.allbinary.opengles
# jclass GLUtil extends Object
# jfield GLUtil BYTES_PER_FLOAT NULL_FLOAT_BUFFER
global GLUtil__sinit = 0:i64
global GLUtil__sv_instance = 0:i64
# jsig GLUtil__sget_instance -> i64
fn GLUtil__sget_instance ()
    returning i64
    (GLUtil__clinit)
    return (deref GLUtil__sv_instance)
# jsig GLUtil__sset_instance i64 -> i64
fn GLUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GLUtil__clinit)
    GLUtil__sv_instance = v
    return v
# jsig GLUtil__clinit -> i64
fn GLUtil__clinit ()
    returning i64
    if ((deref GLUtil__sinit) != 0:i64)
        return 0:i64
    GLUtil__sinit = 1:i64
    (Object__clinit)
    GLUtil__sv_instance = (GLUtil__new_0)
    return 0:i64
# jsig GLUtil__initFields i64 -> i64
fn GLUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GLUtil__uset_BYTES_PER_FLOAT this 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GLUtil__uset_NULL_FLOAT_BUFFER this (jm_asFloatBuffer_0 (ByteBuffer__s_allocateDirect_1__hI 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GLUtil__init_0 i64 -> i64
fn GLUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GLUtil__initFields this)
# jsig GLUtil__new_0 -> i64
fn GLUtil__new_0 ()
    returning i64
    (GLUtil__clinit)
    local this : i64 = (jnew (deref jcid_GLUtil) (deref jsize_GLUtil))
    (GLUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GLUtil__s_getInstance_0 -> i64
fn GLUtil__s_getInstance_0 ()
    returning i64
    (GLUtil__clinit)
    return (GLUtil__sget_instance)
# jsig GLUtil__m_makeFloatBuffer3_3__pDDD i64 i64 i64 i64 -> i64
fn GLUtil__m_makeFloatBuffer3_3__pDDD (this p_p_a p_p_b p_p_c)
    returning i64
    let this = (jI this)
    let p_p_a = (jI p_p_a)
    let p_p_b = (jI p_p_b)
    let p_p_c = (jI p_p_c)
    local l_p_a : i64 = p_p_a
    local l_p_b : i64 = p_p_b
    local l_p_c : i64 = p_p_c
    local l_b : i64 = (ByteBuffer__s_allocateDirect_1__hI (ji (3:i64 * (GLUtil__uget_BYTES_PER_FLOAT this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_order_1__hU (deref l_b) (ByteOrder__s_nativeOrder_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_buffer : i64 = (jm_asFloatBuffer_0 (deref l_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_a))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_c))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI__xFloatBuffer_int this (deref l_buffer) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_buffer)
# jsig GLUtil__m_makeFloatBuffer4_4__pDDDD i64 i64 i64 i64 i64 -> i64
fn GLUtil__m_makeFloatBuffer4_4__pDDDD (this p_p_a p_p_b p_p_c p_p_d)
    returning i64
    let this = (jI this)
    let p_p_a = (jI p_p_a)
    let p_p_b = (jI p_p_b)
    let p_p_c = (jI p_p_c)
    let p_p_d = (jI p_p_d)
    local l_p_a : i64 = p_p_a
    local l_p_b : i64 = p_p_b
    local l_p_c : i64 = p_p_c
    local l_p_d : i64 = p_p_d
    local l_b : i64 = (ByteBuffer__s_allocateDirect_1__hI (ji (4:i64 * (GLUtil__uget_BYTES_PER_FLOAT this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_order_1__hU (deref l_b) (ByteOrder__s_nativeOrder_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_buffer : i64 = (jm_asFloatBuffer_0 (deref l_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_a))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_c))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (deref l_buffer) (deref l_p_d))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI__xFloatBuffer_int this (deref l_buffer) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_buffer)
# jsig GLUtil__m_makeFloatBuffer_1__pO__xByteBuffer i64 i64 -> i64
fn GLUtil__m_makeFloatBuffer_1__pO__xByteBuffer (this p_byteBuffer)
    returning i64
    let this = (jI this)
    let p_byteBuffer = (jI p_byteBuffer)
    local l_byteBuffer : i64 = p_byteBuffer
    local l_b : i64 = (ByteBuffer__s_allocateDirect_1__hU (ji ((jm_limit_0 (deref l_byteBuffer)) * (GLUtil__uget_BYTES_PER_FLOAT this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_order_1__hU (deref l_b) (ByteOrder__s_nativeOrder_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_buffer : i64 = (jm_asFloatBuffer_0 (deref l_b))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_unsigned : i64 = 0:i64
    local l_v : i64 = 0:i64
    loop ()
        if (jt (jm_hasRemaining_0 (deref l_byteBuffer)))
            l_unsigned = ((ji (jm_get_0 (deref l_byteBuffer))) & 255:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_v = (jd2f (jd ((jf (jd2f (jl2d (deref l_unsigned)))) / (jf (jd 255.0:f64)))))
            (jm_put_1__hD (deref l_buffer) (deref l_v))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI__xFloatBuffer_int this (deref l_buffer) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_buffer)
# jsig GLUtil__m_position_2__pOI__xBuffer_int i64 i64 i64 -> i64
fn GLUtil__m_position_2__pOI__xBuffer_int (this p_buffer p_newPosition)
    returning i64
    let this = (jI this)
    let p_buffer = (jI p_buffer)
    let p_newPosition = (jI p_newPosition)
    local l_buffer : i64 = p_buffer
    local l_newPosition : i64 = p_newPosition
    return (jm_position_1__hI (deref l_buffer) (deref l_newPosition))
# jsig GLUtil__m_rotateUVs_4__pADDD__xfloatA_float_float_float i64 i64 i64 i64 i64 -> i64
fn GLUtil__m_rotateUVs_4__pADDD__xfloatA_float_float_float (this p_uvs p_angleDegrees p_pivotU p_pivotV)
    returning i64
    let this = (jI this)
    let p_uvs = (jI p_uvs)
    let p_angleDegrees = (jI p_angleDegrees)
    let p_pivotU = (jI p_pivotU)
    let p_pivotV = (jI p_pivotV)
    local l_uvs : i64 = p_uvs
    local l_angleDegrees : i64 = p_angleDegrees
    local l_pivotU : i64 = p_pivotU
    local l_pivotV : i64 = p_pivotV
    local l_angleRad : i64 = (Math__s_toRadians_1 (deref l_angleDegrees))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cosA : i64 = (Math__s_cos_1 (deref l_angleRad))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sinA : i64 = (Math__s_sin_1 (deref l_angleRad))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N67646 : bool = true
    loop ()
        if (not (deref jfirst_N67646))
            l_i = (ji ((deref l_i) + 2:i64))
            _;
        jfirst_N67646 = false
        if (not (jt (jb ((deref l_i) < (jr_alen (deref l_uvs))))))
            break;
        local l_u : i64 = (jr_aget (deref l_uvs) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_v : i64 = (jr_aget (deref l_uvs) (ji ((deref l_i) + 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        local l_du : i64 = (jd2f (jd ((jf (deref l_u)) - (jf (deref l_pivotU)))))
        local l_dv : i64 = (jd2f (jd ((jf (deref l_v)) - (jf (deref l_pivotV)))))
        local l_ru : i64 = (jd2f (jd ((jf (jd2f (jd ((jf (jd ((jf (deref l_du)) * (jf (deref l_cosA))))) - (jf (jd ((jf (deref l_dv)) * (jf (deref l_sinA))))))))) + (jf (deref l_pivotU)))))
        local l_rv : i64 = (jd2f (jd ((jf (jd2f (jd ((jf (jd ((jf (deref l_du)) * (jf (deref l_sinA))))) + (jf (jd ((jf (deref l_dv)) * (jf (deref l_cosA))))))))) + (jf (deref l_pivotV)))))
        (jr_aset (deref l_uvs) (deref l_i) (deref l_ru))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_uvs) (ji ((deref l_i) + 1:i64)) (deref l_rv))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

