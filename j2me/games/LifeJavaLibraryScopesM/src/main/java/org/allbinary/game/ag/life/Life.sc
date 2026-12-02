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
# jpackage org.allbinary.game.ag.life
# jclass Life extends Object implements LifeInterface
# jfield Life lives startLives maxlives
global Life__sinit = 0:i64
global Life__sv_NO_LIFE = 0:i64
# jsig Life__sget_NO_LIFE -> i64
fn Life__sget_NO_LIFE ()
    returning i64
    (Life__clinit)
    return (deref Life__sv_NO_LIFE)
# jsig Life__sset_NO_LIFE i64 -> i64
fn Life__sset_NO_LIFE (v)
    returning i64
    let v = (jI v)
    (Life__clinit)
    Life__sv_NO_LIFE = v
    return v
# jsig Life__clinit -> i64
fn Life__clinit ()
    returning i64
    if ((deref Life__sinit) != 0:i64)
        return 0:i64
    Life__sinit = 1:i64
    (Object__clinit)
    Life__sv_NO_LIFE = (Life__s_createLife_0)
    return 0:i64
# jsig Life__initFields i64 -> i64
fn Life__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Life__s_createLife_0 -> i64
fn Life__s_createLife_0 ()
    returning i64
    (Life__clinit)
    loop ()
        return (Life__new_2 (jr_i16 0:i64) (jr_i16 0:i64))
# jsig Life__init_2 i64 i64 i64 -> i64
fn Life__init_2 (this p_lives p_maxlives)
    returning i64
    let this = (jI this)
    let p_lives = (jI p_lives)
    let p_maxlives = (jI p_maxlives)
    local l_lives : i64 = p_lives
    local l_maxlives : i64 = p_maxlives
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Life__initFields this)
    (Life__uset_maxlives this (deref l_maxlives))
    if (jt (jb ((deref l_lives) > (Life__uget_maxlives this))))
        (jthrow (Exception__new_1 (jr_str "To Many Lives")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Life__uset_lives this (deref l_lives))
    (Life__uset_startLives this (deref l_lives))
    return 0:i64
# jsig Life__new_2 i64 i64 -> i64
fn Life__new_2 (p_lives p_maxlives)
    returning i64
    let p_lives = (jI p_lives)
    let p_maxlives = (jI p_maxlives)
    (Life__clinit)
    local this : i64 = (jnew (deref jcid_Life) (deref jsize_Life))
    (Life__init_2 (deref this) p_lives p_maxlives)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Life__m_get_0 i64 -> i64
fn Life__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (Life__uget_lives this)
# jsig Life__m_set_1__pI i64 i64 -> i64
fn Life__m_set_1__pI (this p_lives)
    returning i64
    let this = (jI this)
    let p_lives = (jI p_lives)
    local l_lives : i64 = p_lives
    (Life__uset_lives this (deref l_lives))
    return 0:i64
# jsig Life__m_reset_0 i64 -> i64
fn Life__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (Life__uset_lives this (Life__uget_startLives this))
    return 0:i64
# jsig Life__m_add_1__pI i64 i64 -> i64
fn Life__m_add_1__pI (this p_lives)
    returning i64
    let this = (jI this)
    let p_lives = (jI p_lives)
    local l_lives : i64 = p_lives
    if (jt (jnot (jm_reachedLimit_0 this)))
        if (jt (jb ((ji ((Life__uget_lives this) + (deref l_lives))) <= (jm_getMaxlives_0 this))))
            (Life__uset_lives this (jr_i16 (ji ((Life__uget_lives this) + (deref l_lives)))))
            _;
        else
            (Life__uset_lives this (jm_getMaxlives_0 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig Life__m_isAlive_0 i64 -> i64
fn Life__m_isAlive_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((Life__uget_lives this) <= 0:i64)))
        return 0:i64
    else
        return 1:i64
# jsig Life__m_getMaxlives_0 i64 -> i64
fn Life__m_getMaxlives_0 (this)
    returning i64
    let this = (jI this)
    return (Life__uget_maxlives this)
# jsig Life__m_reachedLimit_0 i64 -> i64
fn Life__m_reachedLimit_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((Life__uget_lives this) > (Life__uget_maxlives this)))) or (jt (jb ((Life__uget_lives this) < 0:i64))))))
        return 1:i64
    else
        return 0:i64
# jsig Life__m_deaths_1__pI i64 i64 -> i64
fn Life__m_deaths_1__pI (this p_lives)
    returning i64
    let this = (jI this)
    let p_lives = (jI p_lives)
    local l_lives : i64 = p_lives
    if (jt (jnot (jm_reachedLimit_0 this)))
        if (jt (jb ((ji ((Life__uget_lives this) - (deref l_lives))) >= 0:i64)))
            (Life__uset_lives this (jr_i16 (ji ((Life__uget_lives this) - (deref l_lives)))))
            _;
        else
            (Life__uset_lives this 0:i64)
            _;
        _;
    return 0:i64
# jsig Life__m_getStartLives_0 i64 -> i64
fn Life__m_getStartLives_0 (this)
    returning i64
    let this = (jI this)
    return (Life__uget_startLives this)
# jsig Life__m_setStartLives_1__pI i64 i64 -> i64
fn Life__m_setStartLives_1__pI (this p_startLives)
    returning i64
    let this = (jI this)
    let p_startLives = (jI p_startLives)
    local l_startLives : i64 = p_startLives
    (Life__uset_startLives this (deref l_startLives))
    return 0:i64

