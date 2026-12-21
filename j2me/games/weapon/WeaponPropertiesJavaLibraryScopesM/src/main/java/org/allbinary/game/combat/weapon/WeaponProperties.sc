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
# jpackage org.allbinary.game.combat.weapon
# jclass WeaponProperties extends SimpleWeaponProperties
# jfield WeaponProperties reloadTime targetingTime speed MAX ZERO
global WeaponProperties__sinit = 0:i64
global WeaponProperties__sv_NULL_WEAPON_PROPERTIES = 0:i64
# jsig WeaponProperties__sget_NULL_WEAPON_PROPERTIES -> i64
fn WeaponProperties__sget_NULL_WEAPON_PROPERTIES ()
    returning i64
    (WeaponProperties__clinit)
    return (deref WeaponProperties__sv_NULL_WEAPON_PROPERTIES)
# jsig WeaponProperties__sset_NULL_WEAPON_PROPERTIES i64 -> i64
fn WeaponProperties__sset_NULL_WEAPON_PROPERTIES (v)
    returning i64
    let v = (jI v)
    (WeaponProperties__clinit)
    WeaponProperties__sv_NULL_WEAPON_PROPERTIES = v
    return v
global WeaponProperties__sv_messageSent = 0:i64
# jsig WeaponProperties__sget_messageSent -> i64
fn WeaponProperties__sget_messageSent ()
    returning i64
    (WeaponProperties__clinit)
    return (deref WeaponProperties__sv_messageSent)
# jsig WeaponProperties__sset_messageSent i64 -> i64
fn WeaponProperties__sset_messageSent (v)
    returning i64
    let v = (jI v)
    (WeaponProperties__clinit)
    WeaponProperties__sv_messageSent = v
    return v
global WeaponProperties__sv_DAMAGE = 0:i64
# jsig WeaponProperties__sget_DAMAGE -> i64
fn WeaponProperties__sget_DAMAGE ()
    returning i64
    (WeaponProperties__clinit)
    return (deref WeaponProperties__sv_DAMAGE)
# jsig WeaponProperties__sset_DAMAGE i64 -> i64
fn WeaponProperties__sset_DAMAGE (v)
    returning i64
    let v = (jI v)
    (WeaponProperties__clinit)
    WeaponProperties__sv_DAMAGE = v
    return v
global WeaponProperties__sv_RANGE = 0:i64
# jsig WeaponProperties__sget_RANGE -> i64
fn WeaponProperties__sget_RANGE ()
    returning i64
    (WeaponProperties__clinit)
    return (deref WeaponProperties__sv_RANGE)
# jsig WeaponProperties__sset_RANGE i64 -> i64
fn WeaponProperties__sset_RANGE (v)
    returning i64
    let v = (jI v)
    (WeaponProperties__clinit)
    WeaponProperties__sv_RANGE = v
    return v
global WeaponProperties__sv_RELOAD = 0:i64
# jsig WeaponProperties__sget_RELOAD -> i64
fn WeaponProperties__sget_RELOAD ()
    returning i64
    (WeaponProperties__clinit)
    return (deref WeaponProperties__sv_RELOAD)
# jsig WeaponProperties__sset_RELOAD i64 -> i64
fn WeaponProperties__sset_RELOAD (v)
    returning i64
    let v = (jI v)
    (WeaponProperties__clinit)
    WeaponProperties__sv_RELOAD = v
    return v
# jsig WeaponProperties__clinit -> i64
fn WeaponProperties__clinit ()
    returning i64
    if ((deref WeaponProperties__sinit) != 0:i64)
        return 0:i64
    WeaponProperties__sinit = 1:i64
    (SimpleWeaponProperties__clinit)
    WeaponProperties__sv_NULL_WEAPON_PROPERTIES = (WeaponProperties__new_5 0:i64 0:i64 0:i64 0:i64 (jr_i16 0:i64))
    WeaponProperties__sv_messageSent = 0:i64
    WeaponProperties__sv_DAMAGE = (jr_str "Damage: ")
    WeaponProperties__sv_RANGE = (jr_str "Range: ")
    WeaponProperties__sv_RELOAD = (jr_str "Reload: ")
    return 0:i64
# jsig WeaponProperties__initFields i64 -> i64
fn WeaponProperties__initFields (this)
    returning i64
    let this = (jI this)
    (WeaponProperties__uset_speed this (BasicDecimal__sget_ZERO_BIGDECIMAL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponProperties__uset_MAX this 10240:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponProperties__uset_ZERO this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WeaponProperties__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn WeaponProperties__init_5 (this p_reloadTime p_targetingTime p_speed p_damage p_dissipation)
    returning i64
    let this = (jI this)
    let p_reloadTime = (jI p_reloadTime)
    let p_targetingTime = (jI p_targetingTime)
    let p_speed = (jI p_speed)
    let p_damage = (jI p_damage)
    let p_dissipation = (jI p_dissipation)
    local l_reloadTime : i64 = p_reloadTime
    local l_targetingTime : i64 = p_targetingTime
    local l_speed : i64 = p_speed
    local l_damage : i64 = p_damage
    local l_dissipation : i64 = p_dissipation
    (SimpleWeaponProperties__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WeaponProperties__initFields this)
    if (jt (jb ((jt (jb ((jt (jb ((deref l_speed) < (WeaponProperties__uget_MAX this)))) and (jt (jb ((deref l_speed) != 0:i64)))))) and (jt (jnot (WeaponProperties__sget_messageSent))))))
        local l_MESSAGE : i64 = (jr_str "Danger Danger Danger: Speed probably to slow if using 1 degree calculations as velocity for a single axis could be below 1024: ")
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (deref l_MESSAGE)) (deref l_speed))) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (WeaponProperties__sset_messageSent 1:i64)
        _;
    (jm_setReloadTime_1__hL this (deref l_reloadTime))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTargetingTime_1__hL this (deref l_targetingTime))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDamage_1__hI this (deref l_damage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDissipation_1__hI this (deref l_dissipation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSpeed_1__hO__xBasicDecimal this (BasicDecimal__new_1 (deref l_speed)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_dissipation) != (WeaponProperties__uget_ZERO this))))
        local l_unscaledDamage : i64 = (jlmul (jm_getUnscaled_0 (WeaponProperties__uget_speed this)) (deref l_damage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_scaledDissipation : i64 = (ji ((deref l_dissipation) * (jm_getScaledFactorValue_0 (WeaponProperties__uget_speed this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_value : i64 = (jldiv (deref l_unscaledDamage) (deref l_scaledDissipation))
        (jm_setRange_1__hI this (jidiv (ji (jlmul (deref l_value) 9:i64)) 10:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WeaponProperties__new_5 i64 i64 i64 i64 i64 -> i64
fn WeaponProperties__new_5 (p_reloadTime p_targetingTime p_speed p_damage p_dissipation)
    returning i64
    let p_reloadTime = (jI p_reloadTime)
    let p_targetingTime = (jI p_targetingTime)
    let p_speed = (jI p_speed)
    let p_damage = (jI p_damage)
    let p_dissipation = (jI p_dissipation)
    (WeaponProperties__clinit)
    local this : i64 = (jnew (deref jcid_WeaponProperties) (deref jsize_WeaponProperties))
    (WeaponProperties__init_5 (deref this) p_reloadTime p_targetingTime p_speed p_damage p_dissipation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WeaponProperties__m_setReloadTime_1__pL i64 i64 -> i64
fn WeaponProperties__m_setReloadTime_1__pL (this p_reloadTime)
    returning i64
    let this = (jI this)
    let p_reloadTime = (jI p_reloadTime)
    local l_reloadTime : i64 = p_reloadTime
    (WeaponProperties__uset_reloadTime this (deref l_reloadTime))
    return 0:i64
# jsig WeaponProperties__m_getReloadTime_0 i64 -> i64
fn WeaponProperties__m_getReloadTime_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponProperties__uget_reloadTime this)
# jsig WeaponProperties__m_setTargetingTime_1__pL i64 i64 -> i64
fn WeaponProperties__m_setTargetingTime_1__pL (this p_targetingTime)
    returning i64
    let this = (jI this)
    let p_targetingTime = (jI p_targetingTime)
    local l_targetingTime : i64 = p_targetingTime
    (WeaponProperties__uset_targetingTime this (deref l_targetingTime))
    return 0:i64
# jsig WeaponProperties__m_getTargetingTime_0 i64 -> i64
fn WeaponProperties__m_getTargetingTime_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponProperties__uget_targetingTime this)
# jsig WeaponProperties__m_getSpeed_0 i64 -> i64
fn WeaponProperties__m_getSpeed_0 (this)
    returning i64
    let this = (jI this)
    return (WeaponProperties__uget_speed this)
# jsig WeaponProperties__m_setSpeed_1__pO__xBasicDecimal i64 i64 -> i64
fn WeaponProperties__m_setSpeed_1__pO__xBasicDecimal (this p_speed)
    returning i64
    let this = (jI this)
    let p_speed = (jI p_speed)
    local l_speed : i64 = p_speed
    (WeaponProperties__uset_speed this (deref l_speed))
    return 0:i64
# jsig WeaponProperties__m_getDamageI_1__pI i64 i64 -> i64
fn WeaponProperties__m_getDamageI_1__pI (this p_range)
    returning i64
    let this = (jI this)
    let p_range = (jI p_range)
    local l_range : i64 = p_range
    return (ji ((jm_getDamage_0 this) - (jidiv (ji ((jm_getDissipation_0 this) * (deref l_range))) (jm_getScaled_0 (WeaponProperties__uget_speed this)))))
# jsig WeaponProperties__m_toStringArray_0 i64 -> i64
fn WeaponProperties__m_toStringArray_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = 0:i64
    local l_stringArray : i64 = (jr_newArray 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_stringArray) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (deref l_stringBuffer) (WeaponProperties__sget_DAMAGE)) (jm_getDamage_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_stringArray) (do (let jo2 = (deref l_index)) (l_index = (ji (jo2 + 1:i64))) jo2) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (deref l_stringBuffer) (WeaponProperties__sget_RANGE)) (jm_getRange_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_stringArray) (do (let jo3 = (deref l_index)) (l_index = (ji (jo3 + 1:i64))) jo3) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (deref l_stringBuffer) (WeaponProperties__sget_RELOAD)) (jm_getReloadTime_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_stringArray)
# jsig WeaponProperties__m_toString_0 i64 -> i64
fn WeaponProperties__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (jm_append_1__hS (deref l_stringBuffer) (WeaponProperties__sget_DAMAGE)) (jm_getDamage_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (jm_append_1__hS (deref l_stringBuffer) (WeaponProperties__sget_RANGE)) (jm_getRange_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (jm_append_1__hS (deref l_stringBuffer) (WeaponProperties__sget_RELOAD)) (jm_getReloadTime_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

