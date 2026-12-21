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
# jpackage org.allbinary.game.combat.damage
# jclass DamageUtil extends Object
# jfield DamageUtil logUtil COLLIDE
global DamageUtil__sinit = 0:i64
global DamageUtil__sv_instance = 0:i64
# jsig DamageUtil__sget_instance -> i64
fn DamageUtil__sget_instance ()
    returning i64
    (DamageUtil__clinit)
    return (deref DamageUtil__sv_instance)
# jsig DamageUtil__sset_instance i64 -> i64
fn DamageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (DamageUtil__clinit)
    DamageUtil__sv_instance = v
    return v
# jsig DamageUtil__clinit -> i64
fn DamageUtil__clinit ()
    returning i64
    if ((deref DamageUtil__sinit) != 0:i64)
        return 0:i64
    DamageUtil__sinit = 1:i64
    (Object__clinit)
    DamageUtil__sv_instance = (DamageUtil__new_0)
    return 0:i64
# jsig DamageUtil__initFields i64 -> i64
fn DamageUtil__initFields (this)
    returning i64
    let this = (jI this)
    (DamageUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DamageUtil__uset_COLLIDE this (jr_str "collide"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DamageUtil__s_getInstance_0 -> i64
fn DamageUtil__s_getInstance_0 ()
    returning i64
    (DamageUtil__clinit)
    return (DamageUtil__sget_instance)
# jsig DamageUtil__init_0 i64 -> i64
fn DamageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DamageUtil__initFields this)
    return 0:i64
# jsig DamageUtil__new_0 -> i64
fn DamageUtil__new_0 ()
    returning i64
    (DamageUtil__clinit)
    local this : i64 = (jnew (deref jcid_DamageUtil) (deref jsize_DamageUtil))
    (DamageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DamageUtil__m_process_2__pOO__xDamageableInterface_DamageableInterface i64 i64 i64 -> i64
fn DamageUtil__m_process_2__pOO__xDamageableInterface_DamageableInterface (this p_damageableInterface p_damageableInterface2)
    returning i64
    let this = (jI this)
    let p_damageableInterface = (jI p_damageableInterface)
    let p_damageableInterface2 = (jI p_damageableInterface2)
    local l_damageableInterface : i64 = p_damageableInterface
    local l_damageableInterface2 : i64 = p_damageableInterface2
    (jm_damage_2__hII (deref l_damageableInterface) (jm_getDamage_1__hI (deref l_damageableInterface2) 0:i64) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DamageUtil__m_debugDamage_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn DamageUtil__m_debugDamage_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_collidableInterfaceCompositeInterface1 p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_collidableInterfaceCompositeInterface1 = (jI p_collidableInterfaceCompositeInterface1)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_collidableInterfaceCompositeInterface1 : i64 = p_collidableInterfaceCompositeInterface1
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_collidableDestroyableDamageableLayer : i64 = (deref l_collidableInterfaceCompositeInterface)
    local l_damage : i64 = (jm_getDamage_1__hI (deref l_collidableDestroyableDamageableLayer) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_damage) > 20000:i64)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Collision "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_collidableInterfaceCompositeInterface1)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " with: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_collidableInterfaceCompositeInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " damage: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_damage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS__xString_CollidableCompositeLayer_String (DamageUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) (deref l_collidableInterfaceCompositeInterface1) (DamageUtil__uget_COLLIDE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

