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
# jclass GameSkill extends Object
# jfield GameSkill gameSkillType extra time vector GAME_SKILL_LABEL EXTRA_LABEL TIME_LABEL
global GameSkill__sinit = 0:i64
global GameSkill__sv_hashMap = 0:i64
# jsig GameSkill__sget_hashMap -> i64
fn GameSkill__sget_hashMap ()
    returning i64
    (GameSkill__clinit)
    return (deref GameSkill__sv_hashMap)
# jsig GameSkill__sset_hashMap i64 -> i64
fn GameSkill__sset_hashMap (v)
    returning i64
    let v = (jI v)
    (GameSkill__clinit)
    GameSkill__sv_hashMap = v
    return v
# jsig GameSkill__clinit -> i64
fn GameSkill__clinit ()
    returning i64
    if ((deref GameSkill__sinit) != 0:i64)
        return 0:i64
    GameSkill__sinit = 1:i64
    (Object__clinit)
    GameSkill__sv_hashMap = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig GameSkill__initFields i64 -> i64
fn GameSkill__initFields (this)
    returning i64
    let this = (jI this)
    (GameSkill__uset_GAME_SKILL_LABEL this (jr_str "GameSkill: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameSkill__uset_EXTRA_LABEL this (jr_str "Extra: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameSkill__uset_TIME_LABEL this (jr_str "Time: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameSkill__init_3 i64 i64 i64 i64 -> i64
fn GameSkill__init_3 (this p_gameSkillType p_extra p_time)
    returning i64
    let this = (jI this)
    let p_gameSkillType = (jI p_gameSkillType)
    let p_extra = (jI p_extra)
    let p_time = (jI p_time)
    local l_gameSkillType : i64 = p_gameSkillType
    local l_extra : i64 = p_extra
    local l_time : i64 = p_time
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameSkill__initFields this)
    (jm_setGameSkillType_1__hO__xGameSkillType this (deref l_gameSkillType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setExtra_1__hS this (deref l_extra))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTime_1__hI this (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameSkill__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (GameSkill__sget_hashMap) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (jm_getGameSkillType_0 this))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_extra))) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameSkill__new_3 i64 i64 i64 -> i64
fn GameSkill__new_3 (p_gameSkillType p_extra p_time)
    returning i64
    let p_gameSkillType = (jI p_gameSkillType)
    let p_extra = (jI p_extra)
    let p_time = (jI p_time)
    (GameSkill__clinit)
    local this : i64 = (jnew (deref jcid_GameSkill) (deref jsize_GameSkill))
    (GameSkill__init_3 (deref this) p_gameSkillType p_extra p_time)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameSkill__m_getGameSkillType_0 i64 -> i64
fn GameSkill__m_getGameSkillType_0 (this)
    returning i64
    let this = (jI this)
    return (GameSkill__uget_gameSkillType this)
# jsig GameSkill__m_setGameSkillType_1__pO__xGameSkillType i64 i64 -> i64
fn GameSkill__m_setGameSkillType_1__pO__xGameSkillType (this p_gameSkillType)
    returning i64
    let this = (jI this)
    let p_gameSkillType = (jI p_gameSkillType)
    local l_gameSkillType : i64 = p_gameSkillType
    (GameSkill__uset_gameSkillType this (deref l_gameSkillType))
    return 0:i64
# jsig GameSkill__m_getExtra_0 i64 -> i64
fn GameSkill__m_getExtra_0 (this)
    returning i64
    let this = (jI this)
    return (GameSkill__uget_extra this)
# jsig GameSkill__m_setExtra_1__pS i64 i64 -> i64
fn GameSkill__m_setExtra_1__pS (this p_extra)
    returning i64
    let this = (jI this)
    let p_extra = (jI p_extra)
    local l_extra : i64 = p_extra
    (GameSkill__uset_extra this (deref l_extra))
    return 0:i64
# jsig GameSkill__m_getTime_0 i64 -> i64
fn GameSkill__m_getTime_0 (this)
    returning i64
    let this = (jI this)
    return (GameSkill__uget_time this)
# jsig GameSkill__m_setTime_1__pI i64 i64 -> i64
fn GameSkill__m_setTime_1__pI (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    (GameSkill__uset_time this (deref l_time))
    return 0:i64
# jsig GameSkill__m_addProperty_1__pO__xGameSkillPropertyInterface i64 i64 -> i64
fn GameSkill__m_addProperty_1__pO__xGameSkillPropertyInterface (this p_gameSkillPropertyInterface)
    returning i64
    let this = (jI this)
    let p_gameSkillPropertyInterface = (jI p_gameSkillPropertyInterface)
    local l_gameSkillPropertyInterface : i64 = p_gameSkillPropertyInterface
    (jm_add_1__hO__xGameSkillPropertyInterface (GameSkill__uget_vector this) (deref l_gameSkillPropertyInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameSkill__m_getProperties_0 i64 -> i64
fn GameSkill__m_getProperties_0 (this)
    returning i64
    let this = (jI this)
    return (GameSkill__uget_vector this)
# jsig GameSkill__s_getInstance_2__pOS i64 i64 -> i64
fn GameSkill__s_getInstance_2__pOS (p_gameSkillType p_extra)
    returning i64
    let p_gameSkillType = (jI p_gameSkillType)
    let p_extra = (jI p_extra)
    (GameSkill__clinit)
    local l_gameSkillType : i64 = p_gameSkillType
    local l_extra : i64 = p_extra
    return (jm_get_1__hS (GameSkill__sget_hashMap) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_gameSkillType))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_extra))))
# jsig GameSkill__m_toString_0 i64 -> i64
fn GameSkill__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameSkill__uget_GAME_SKILL_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getGameSkillType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameSkill__uget_EXTRA_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getExtra_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameSkill__uget_TIME_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hI (deref l_stringBuffer) (jm_getTime_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

