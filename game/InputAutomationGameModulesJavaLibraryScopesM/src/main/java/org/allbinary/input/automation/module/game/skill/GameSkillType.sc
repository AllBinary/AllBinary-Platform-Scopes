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
# jpackage org.allbinary.input.automation.module.game.skill
# jclass GameSkillType extends Object
# jfield GameSkillType SPELL_GAME_SKILL_TYPE name
global GameSkillType__sinit = 0:i64
global GameSkillType__sv_MANA = 0:i64
# jsig GameSkillType__sget_MANA -> i64
fn GameSkillType__sget_MANA ()
    returning i64
    (GameSkillType__clinit)
    return (deref GameSkillType__sv_MANA)
# jsig GameSkillType__sset_MANA i64 -> i64
fn GameSkillType__sset_MANA (v)
    returning i64
    let v = (jI v)
    (GameSkillType__clinit)
    GameSkillType__sv_MANA = v
    return v
global GameSkillType__sv_REPLENISH = 0:i64
# jsig GameSkillType__sget_REPLENISH -> i64
fn GameSkillType__sget_REPLENISH ()
    returning i64
    (GameSkillType__clinit)
    return (deref GameSkillType__sv_REPLENISH)
# jsig GameSkillType__sset_REPLENISH i64 -> i64
fn GameSkillType__sset_REPLENISH (v)
    returning i64
    let v = (jI v)
    (GameSkillType__clinit)
    GameSkillType__sv_REPLENISH = v
    return v
global GameSkillType__sv_TIMED = 0:i64
# jsig GameSkillType__sget_TIMED -> i64
fn GameSkillType__sget_TIMED ()
    returning i64
    (GameSkillType__clinit)
    return (deref GameSkillType__sv_TIMED)
# jsig GameSkillType__sset_TIMED i64 -> i64
fn GameSkillType__sset_TIMED (v)
    returning i64
    let v = (jI v)
    (GameSkillType__clinit)
    GameSkillType__sv_TIMED = v
    return v
global GameSkillType__sv_ATTACK = 0:i64
# jsig GameSkillType__sget_ATTACK -> i64
fn GameSkillType__sget_ATTACK ()
    returning i64
    (GameSkillType__clinit)
    return (deref GameSkillType__sv_ATTACK)
# jsig GameSkillType__sset_ATTACK i64 -> i64
fn GameSkillType__sset_ATTACK (v)
    returning i64
    let v = (jI v)
    (GameSkillType__clinit)
    GameSkillType__sv_ATTACK = v
    return v
global GameSkillType__sv_TRANSPORT = 0:i64
# jsig GameSkillType__sget_TRANSPORT -> i64
fn GameSkillType__sget_TRANSPORT ()
    returning i64
    (GameSkillType__clinit)
    return (deref GameSkillType__sv_TRANSPORT)
# jsig GameSkillType__sset_TRANSPORT i64 -> i64
fn GameSkillType__sset_TRANSPORT (v)
    returning i64
    let v = (jI v)
    (GameSkillType__clinit)
    GameSkillType__sv_TRANSPORT = v
    return v
# jsig GameSkillType__clinit -> i64
fn GameSkillType__clinit ()
    returning i64
    if ((deref GameSkillType__sinit) != 0:i64)
        return 0:i64
    GameSkillType__sinit = 1:i64
    (Object__clinit)
    GameSkillType__sv_MANA = (GameSkillType__new_1 (jr_str "Mana"))
    GameSkillType__sv_REPLENISH = (GameSkillType__new_1 (jr_str "Replenish"))
    GameSkillType__sv_TIMED = (GameSkillType__new_1 (jr_str "Timed"))
    GameSkillType__sv_ATTACK = (GameSkillType__new_1 (jr_str "Attack"))
    GameSkillType__sv_TRANSPORT = (GameSkillType__new_1 (jr_str "Transport"))
    return 0:i64
# jsig GameSkillType__initFields i64 -> i64
fn GameSkillType__initFields (this)
    returning i64
    let this = (jI this)
    (GameSkillType__uset_SPELL_GAME_SKILL_TYPE this (jr_str "SpellGameSkillType: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameSkillType__init_1 i64 i64 -> i64
fn GameSkillType__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameSkillType__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameSkillType__new_1 i64 -> i64
fn GameSkillType__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (GameSkillType__clinit)
    local this : i64 = (jnew (deref jcid_GameSkillType) (deref jsize_GameSkillType))
    (GameSkillType__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameSkillType__m_getName_0 i64 -> i64
fn GameSkillType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GameSkillType__uget_name this)
# jsig GameSkillType__m_setName_1__pS i64 i64 -> i64
fn GameSkillType__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GameSkillType__uset_name this (deref l_name))
    return 0:i64
# jsig GameSkillType__m_toString_0 i64 -> i64
fn GameSkillType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (GameSkillType__uget_SPELL_GAME_SKILL_TYPE this) (jm_getName_0 this))

