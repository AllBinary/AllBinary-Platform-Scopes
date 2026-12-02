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
# jpackage org.allbinary.input.automation.module.game
# jclass HitPointGameObject extends MeteredGameObject implements HitPointGameObjectInterface
# jfield HitPointGameObject damaged closeDeath HP_LABEL IS_DAMAGED_LABEL IS_CLOSE_DEATH_LABEL
global HitPointGameObject__sinit = 0:i64
# jsig HitPointGameObject__clinit -> i64
fn HitPointGameObject__clinit ()
    returning i64
    if ((deref HitPointGameObject__sinit) != 0:i64)
        return 0:i64
    HitPointGameObject__sinit = 1:i64
    (MeteredGameObject__clinit)
    return 0:i64
# jsig HitPointGameObject__initFields i64 -> i64
fn HitPointGameObject__initFields (this)
    returning i64
    let this = (jI this)
    (HitPointGameObject__uset_damaged this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HitPointGameObject__uset_closeDeath this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HitPointGameObject__uset_HP_LABEL this (jr_str "HP: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HitPointGameObject__uset_IS_DAMAGED_LABEL this (jr_str "isDamaged: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HitPointGameObject__uset_IS_CLOSE_DEATH_LABEL this (jr_str "isCloseDeath: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HitPointGameObject__init_4 i64 i64 i64 i64 i64 -> i64
fn HitPointGameObject__init_4 (this p_bufferedImage p_minX p_maxX p_y)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_minX = (jI p_minX)
    let p_maxX = (jI p_maxX)
    let p_y = (jI p_y)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_minX : i64 = p_minX
    local l_maxX : i64 = p_maxX
    local l_y : i64 = p_y
    (MeteredGameObject__init_4 this (deref l_bufferedImage) (deref l_minX) (deref l_maxX) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HitPointGameObject__initFields this)
    if (jt (jb ((jf (jm_doubleValue_0 (jr_aget (jm_getRatios_0 this) (ji ((jr_alen (deref l_bufferedImage)) - 1:i64))))) < (jf (jd 1.0:f64)))))
        (jm_setDamaged_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setDamaged_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jf (jm_doubleValue_0 (jr_aget (jm_getRatios_0 this) (ji ((jr_alen (deref l_bufferedImage)) - 1:i64))))) > (jf (jd (bitcast 4598175219545276416:i64 f64))))))
        (HitPointGameObject__uset_closeDeath this 0:i64)
        _;
    else
        (HitPointGameObject__uset_closeDeath this 1:i64)
        _;
    return 0:i64
# jsig HitPointGameObject__new_4 i64 i64 i64 i64 -> i64
fn HitPointGameObject__new_4 (p_bufferedImage p_minX p_maxX p_y)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_minX = (jI p_minX)
    let p_maxX = (jI p_maxX)
    let p_y = (jI p_y)
    (HitPointGameObject__clinit)
    local this : i64 = (jnew (deref jcid_HitPointGameObject) (deref jsize_HitPointGameObject))
    (HitPointGameObject__init_4 (deref this) p_bufferedImage p_minX p_maxX p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HitPointGameObject__m_isMoreThan_1__pD i64 i64 -> i64
fn HitPointGameObject__m_isMoreThan_1__pD (this p_aFloat)
    returning i64
    let this = (jI this)
    let p_aFloat = (jI p_aFloat)
    local l_aFloat : i64 = p_aFloat
    if (jt (jb ((jf (jm_doubleValue_0 (jr_aget (jm_getRatios_0 this) (ji ((jr_alen (jm_getRatios_0 this)) - 1:i64))))) > (jf (deref l_aFloat)))))
        return 1:i64
    else
        return 0:i64
# jsig HitPointGameObject__m_isCloseDeath_0 i64 -> i64
fn HitPointGameObject__m_isCloseDeath_0 (this)
    returning i64
    let this = (jI this)
    return (HitPointGameObject__uget_closeDeath this)
# jsig HitPointGameObject__m_setCloseDeath_1__pZ i64 i64 -> i64
fn HitPointGameObject__m_setCloseDeath_1__pZ (this p_closeDeath)
    returning i64
    let this = (jI this)
    let p_closeDeath = (jI p_closeDeath)
    local l_closeDeath : i64 = p_closeDeath
    (HitPointGameObject__uset_closeDeath this (deref l_closeDeath))
    return 0:i64
# jsig HitPointGameObject__m_isDamaged_0 i64 -> i64
fn HitPointGameObject__m_isDamaged_0 (this)
    returning i64
    let this = (jI this)
    return (HitPointGameObject__uget_damaged this)
# jsig HitPointGameObject__m_setDamaged_1__pZ i64 i64 -> i64
fn HitPointGameObject__m_setDamaged_1__pZ (this p_damaged)
    returning i64
    let this = (jI this)
    let p_damaged = (jI p_damaged)
    local l_damaged : i64 = p_damaged
    (HitPointGameObject__uset_damaged this (deref l_damaged))
    return 0:i64
# jsig HitPointGameObject__m_toString_0 i64 -> i64
fn HitPointGameObject__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HitPointGameObject__uget_HP_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MeteredGameObject__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HitPointGameObject__uget_IS_DAMAGED_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isDamaged_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HitPointGameObject__uget_IS_CLOSE_DEATH_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isCloseDeath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

