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
# jpackage org.allbinary.game.health
# jclass Health extends Object implements HealthInterface
# jfield Health health maxHealth healthListenerInterface
global Health__sinit = 0:i64
global Health__sv_NULL_HEALTH = 0:i64
# jsig Health__sget_NULL_HEALTH -> i64
fn Health__sget_NULL_HEALTH ()
    returning i64
    (Health__clinit)
    return (deref Health__sv_NULL_HEALTH)
# jsig Health__sset_NULL_HEALTH i64 -> i64
fn Health__sset_NULL_HEALTH (v)
    returning i64
    let v = (jI v)
    (Health__clinit)
    Health__sv_NULL_HEALTH = v
    return v
global Health__sv_NAME = 0:i64
# jsig Health__sget_NAME -> i64
fn Health__sget_NAME ()
    returning i64
    (Health__clinit)
    return (deref Health__sv_NAME)
# jsig Health__sset_NAME i64 -> i64
fn Health__sset_NAME (v)
    returning i64
    let v = (jI v)
    (Health__clinit)
    Health__sv_NAME = v
    return v
global Health__sv_HEALTH_LABEL = 0:i64
# jsig Health__sget_HEALTH_LABEL -> i64
fn Health__sget_HEALTH_LABEL ()
    returning i64
    (Health__clinit)
    return (deref Health__sv_HEALTH_LABEL)
# jsig Health__sset_HEALTH_LABEL i64 -> i64
fn Health__sset_HEALTH_LABEL (v)
    returning i64
    let v = (jI v)
    (Health__clinit)
    Health__sv_HEALTH_LABEL = v
    return v
global Health__sv_MAX_HEALTH_LABEL = 0:i64
# jsig Health__sget_MAX_HEALTH_LABEL -> i64
fn Health__sget_MAX_HEALTH_LABEL ()
    returning i64
    (Health__clinit)
    return (deref Health__sv_MAX_HEALTH_LABEL)
# jsig Health__sset_MAX_HEALTH_LABEL i64 -> i64
fn Health__sset_MAX_HEALTH_LABEL (v)
    returning i64
    let v = (jI v)
    (Health__clinit)
    Health__sv_MAX_HEALTH_LABEL = v
    return v
# jsig Health__clinit -> i64
fn Health__clinit ()
    returning i64
    if ((deref Health__sinit) != 0:i64)
        return 0:i64
    Health__sinit = 1:i64
    (Object__clinit)
    Health__sv_NULL_HEALTH = (Health__new_1 0:i64)
    Health__sv_NAME = (jr_str "Health Resource")
    Health__sv_HEALTH_LABEL = (jr_str "Health: ")
    Health__sv_MAX_HEALTH_LABEL = (jr_str " Max: ")
    return 0:i64
# jsig Health__initFields i64 -> i64
fn Health__initFields (this)
    returning i64
    let this = (jI this)
    (Health__uset_healthListenerInterface this (NullHealthListener__sget_NULL_HEALTH_LISTENER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Health__init_1 i64 i64 -> i64
fn Health__init_1 (this p_maxHealth)
    returning i64
    let this = (jI this)
    let p_maxHealth = (jI p_maxHealth)
    local l_maxHealth : i64 = p_maxHealth
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Health__initFields this)
    (jm_setMaxHealth_1__hI this (deref l_maxHealth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHealth_1__hI this (deref l_maxHealth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Health__new_1 i64 -> i64
fn Health__new_1 (p_maxHealth)
    returning i64
    let p_maxHealth = (jI p_maxHealth)
    (Health__clinit)
    local this : i64 = (jnew (deref jcid_Health) (deref jsize_Health))
    (Health__init_1 (deref this) p_maxHealth)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Health__m_heal_1__pI i64 i64 -> i64
fn Health__m_heal_1__pI (this p_ahealth)
    returning i64
    let this = (jI this)
    let p_ahealth = (jI p_ahealth)
    local l_ahealth : i64 = p_ahealth
    local l_newHealth : i64 = (ji ((jm_getHealth_0 this) + (deref l_ahealth)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_newHealth) > (jm_getMaxHealth_0 this))))
        (jm_setHealth_1__hI this (jm_getMaxHealth_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setHealth_1__hI this (deref l_newHealth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Health__m_healMax_0 i64 -> i64
fn Health__m_healMax_0 (this)
    returning i64
    let this = (jI this)
    (jm_setHealth_1__hI this (jm_getMaxHealth_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Health__m_isDamaged_0 i64 -> i64
fn Health__m_isDamaged_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getHealth_0 this) != (jm_getMaxHealth_0 this))))
        return 1:i64
    else
        return 0:i64
# jsig Health__m_damage_1__pI i64 i64 -> i64
fn Health__m_damage_1__pI (this p_ahealth)
    returning i64
    let this = (jI this)
    let p_ahealth = (jI p_ahealth)
    local l_ahealth : i64 = p_ahealth
    if (jt (jb ((deref l_ahealth) < 0:i64)))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "******* Trying to heal when damaging. Damage: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_ahealth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ForcedLogUtil__s_log_2__hSO (jm_toString_0 (deref l_stringBuffer)) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local l_health : i64 = (ji ((jm_getHealth_0 this) - (deref l_ahealth)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHealth_1__hI this (deref l_health))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Health__m_isAlive_0 i64 -> i64
fn Health__m_isAlive_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getHealth_0 this) <= 0:i64)))
        return 0:i64
    else
        return 1:i64
# jsig Health__m_getMaxHealth_0 i64 -> i64
fn Health__m_getMaxHealth_0 (this)
    returning i64
    let this = (jI this)
    return (Health__uget_maxHealth this)
# jsig Health__m_setMaxHealth_1__pI i64 i64 -> i64
fn Health__m_setMaxHealth_1__pI (this p_maxHealth)
    returning i64
    let this = (jI this)
    let p_maxHealth = (jI p_maxHealth)
    local l_maxHealth : i64 = p_maxHealth
    (Health__uset_maxHealth this (deref l_maxHealth))
    return 0:i64
# jsig Health__m_setHealth_1__pI i64 i64 -> i64
fn Health__m_setHealth_1__pI (this p_health)
    returning i64
    let this = (jI this)
    let p_health = (jI p_health)
    local l_health : i64 = p_health
    if (jt (jb ((deref l_health) > (jm_getMaxHealth_0 this))))
        (Health__uset_health this (jm_getMaxHealth_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_health) < 0:i64)))
            (Health__uset_health this 0:i64)
            _;
        else
            (Health__uset_health this (deref l_health))
            _;
        _;
    if (jt (jb ((Health__uget_healthListenerInterface this) != 0:i64)))
        (jm_onHealthChange_0 (Health__uget_healthListenerInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Health__m_getHealth_0 i64 -> i64
fn Health__m_getHealth_0 (this)
    returning i64
    let this = (jI this)
    return (Health__uget_health this)
# jsig Health__m_addListener_1__pO__xHealthListenerInterface i64 i64 -> i64
fn Health__m_addListener_1__pO__xHealthListenerInterface (this p_healthGraphic)
    returning i64
    let this = (jI this)
    let p_healthGraphic = (jI p_healthGraphic)
    local l_healthGraphic : i64 = p_healthGraphic
    (Health__uset_healthListenerInterface this (deref l_healthGraphic))
    return 0:i64
# jsig Health__m_toString_0 i64 -> i64
fn Health__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Health__sget_HEALTH_LABEL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (Health__uget_health this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Health__sget_MAX_HEALTH_LABEL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (Health__uget_maxHealth this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

