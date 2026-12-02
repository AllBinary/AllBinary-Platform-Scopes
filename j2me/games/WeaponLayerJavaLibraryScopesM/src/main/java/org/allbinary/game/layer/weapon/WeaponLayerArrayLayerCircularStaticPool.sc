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
# jpackage org.allbinary.game.layer.weapon
# jclass WeaponLayerArrayLayerCircularStaticPool extends Object
# jfield WeaponLayerArrayLayerCircularStaticPool MAX circularIndexUtil WEAPONLAYER_ARRAY TWO_WEAPONLAYER_ARRAY THREE_WEAPONLAYER_ARRAY
global WeaponLayerArrayLayerCircularStaticPool__sinit = 0:i64
global WeaponLayerArrayLayerCircularStaticPool__sv_instance = 0:i64
# jsig WeaponLayerArrayLayerCircularStaticPool__sget_instance -> i64
fn WeaponLayerArrayLayerCircularStaticPool__sget_instance ()
    returning i64
    (WeaponLayerArrayLayerCircularStaticPool__clinit)
    return (deref WeaponLayerArrayLayerCircularStaticPool__sv_instance)
# jsig WeaponLayerArrayLayerCircularStaticPool__sset_instance i64 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (WeaponLayerArrayLayerCircularStaticPool__clinit)
    WeaponLayerArrayLayerCircularStaticPool__sv_instance = v
    return v
# jsig WeaponLayerArrayLayerCircularStaticPool__clinit -> i64
fn WeaponLayerArrayLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref WeaponLayerArrayLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    WeaponLayerArrayLayerCircularStaticPool__sinit = 1:i64
    (Object__clinit)
    WeaponLayerArrayLayerCircularStaticPool__sv_instance = (WeaponLayerArrayLayerCircularStaticPool__new_0)
    return 0:i64
# jsig WeaponLayerArrayLayerCircularStaticPool__initFields i64 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    (WeaponLayerArrayLayerCircularStaticPool__uset_MAX this 5:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayerArrayLayerCircularStaticPool__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (WeaponLayerArrayLayerCircularStaticPool__uget_MAX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayerArrayLayerCircularStaticPool__uset_WEAPONLAYER_ARRAY this (jr_newArray (ji ((WeaponLayerArrayLayerCircularStaticPool__uget_MAX this) * 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayerArrayLayerCircularStaticPool__uset_TWO_WEAPONLAYER_ARRAY this (jr_newArray (WeaponLayerArrayLayerCircularStaticPool__uget_MAX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayerArrayLayerCircularStaticPool__uset_THREE_WEAPONLAYER_ARRAY this (jr_newArray (WeaponLayerArrayLayerCircularStaticPool__uget_MAX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayerArrayLayerCircularStaticPool__init_0 i64 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WeaponLayerArrayLayerCircularStaticPool__initFields this)
# jsig WeaponLayerArrayLayerCircularStaticPool__new_0 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__new_0 ()
    returning i64
    (WeaponLayerArrayLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_WeaponLayerArrayLayerCircularStaticPool) (deref jsize_WeaponLayerArrayLayerCircularStaticPool))
    (WeaponLayerArrayLayerCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeaponLayerArrayLayerCircularStaticPool__s_getInstance_0 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__s_getInstance_0 ()
    returning i64
    (WeaponLayerArrayLayerCircularStaticPool__clinit)
    return (WeaponLayerArrayLayerCircularStaticPool__sget_instance)
# jsig WeaponLayerArrayLayerCircularStaticPool__m_init_0 i64 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = 0:i64
    local jfirst_N72117 : bool = true
    loop ()
        if (not (deref jfirst_N72117))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72117 = false
        if (not (jt (jb ((deref l_index) < (WeaponLayerArrayLayerCircularStaticPool__uget_MAX this)))))
            break;
        (jr_aset (WeaponLayerArrayLayerCircularStaticPool__uget_WEAPONLAYER_ARRAY this) (deref l_index) (jr_newArray 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (WeaponLayerArrayLayerCircularStaticPool__uget_TWO_WEAPONLAYER_ARRAY this) (deref l_index) (jr_newArray 2:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (WeaponLayerArrayLayerCircularStaticPool__uget_THREE_WEAPONLAYER_ARRAY this) (deref l_index) (jr_newArray 3:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponLayerArrayLayerCircularStaticPool__uset_WEAPONLAYER_ARRAY this (WeaponLayerArrayLayerCircularStaticPool__uget_WEAPONLAYER_ARRAY this))
    (WeaponLayerArrayLayerCircularStaticPool__uset_TWO_WEAPONLAYER_ARRAY this (WeaponLayerArrayLayerCircularStaticPool__uget_TWO_WEAPONLAYER_ARRAY this))
    (WeaponLayerArrayLayerCircularStaticPool__uset_THREE_WEAPONLAYER_ARRAY this (WeaponLayerArrayLayerCircularStaticPool__uget_THREE_WEAPONLAYER_ARRAY this))
    return 0:i64
# jsig WeaponLayerArrayLayerCircularStaticPool__m_getWeaponLayerArrays_1__pI i64 i64 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__m_getWeaponLayerArrays_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    if (jt (jb ((deref l_size) == 1:i64)))
        return (WeaponLayerArrayLayerCircularStaticPool__uget_WEAPONLAYER_ARRAY this)
    else
        if (jt (jb ((deref l_size) == 2:i64)))
            return (WeaponLayerArrayLayerCircularStaticPool__uget_TWO_WEAPONLAYER_ARRAY this)
        else
            if (jt (jb ((deref l_size) == 3:i64)))
                return (WeaponLayerArrayLayerCircularStaticPool__uget_THREE_WEAPONLAYER_ARRAY this)
            _;
        _;
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponLayerArrayLayerCircularStaticPool__m_getInstanceArray_1__pI i64 i64 -> i64
fn WeaponLayerArrayLayerCircularStaticPool__m_getInstanceArray_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    local l_weaponLayerArray : i64 = (jr_aget (jm_getWeaponLayerArrays_1__hI this (deref l_size)) (jm_getIndex_0 (WeaponLayerArrayLayerCircularStaticPool__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (WeaponLayerArrayLayerCircularStaticPool__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_weaponLayerArray)

