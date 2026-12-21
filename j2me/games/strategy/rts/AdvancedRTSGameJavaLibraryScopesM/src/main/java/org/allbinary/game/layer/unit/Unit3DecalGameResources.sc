#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.unit
# jclass Unit3DecalGameResources extends BasicGameResources
global Unit3DecalGameResources__sinit = 0:i64
global Unit3DecalGameResources__sv_instance = 0:i64
# jsig Unit3DecalGameResources__sget_instance -> i64
fn Unit3DecalGameResources__sget_instance ()
    returning i64
    (Unit3DecalGameResources__clinit)
    return (deref Unit3DecalGameResources__sv_instance)
# jsig Unit3DecalGameResources__sset_instance i64 -> i64
fn Unit3DecalGameResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (Unit3DecalGameResources__clinit)
    Unit3DecalGameResources__sv_instance = v
    return v
# jsig Unit3DecalGameResources__clinit -> i64
fn Unit3DecalGameResources__clinit ()
    returning i64
    if ((deref Unit3DecalGameResources__sinit) != 0:i64)
        return 0:i64
    Unit3DecalGameResources__sinit = 1:i64
    (BasicGameResources__clinit)
    Unit3DecalGameResources__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig Unit3DecalGameResources__initFields i64 -> i64
fn Unit3DecalGameResources__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Unit3DecalGameResources__s_getInstance_0 -> i64
fn Unit3DecalGameResources__s_getInstance_0 ()
    returning i64
    (Unit3DecalGameResources__clinit)
    if (jt (jb ((Unit3DecalGameResources__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (Unit3DecalGameResources__sset_instance (Unit3DecalGameResources__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (Unit3DecalGameResources__sget_instance)
# jsig Unit3DecalGameResources__init_0 i64 -> i64
fn Unit3DecalGameResources__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicGameResources__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Unit3DecalGameResources__initFields this)
    local l_ROOT : i64 = (jr_str "/unit_decal")
    local l_SMALL : i64 = (jr_str "_40_by_40.png")
    local l_MEDIUM : i64 = (deref l_SMALL)
    local l_SIZE_FOUR : i64 = (deref l_SMALL)
    local l_SIZE_FIVE : i64 = (deref l_SMALL)
    local l_SIZE_SIX : i64 = (deref l_SMALL)
    local l_SIZE : i64 = (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 (deref l_SMALL)) (jr_aput ja1 1:i64 (deref l_MEDIUM)) (jr_aput ja1 2:i64 (deref l_SIZE_FOUR)) (jr_aput ja1 3:i64 (deref l_SIZE_FIVE)) (jr_aput ja1 4:i64 (deref l_SIZE_SIX)) ja1)
    (BasicGameResources__m_init_2__hSA__xString_StringA this (deref l_ROOT) (deref l_SIZE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Unit3DecalGameResources__new_0 -> i64
fn Unit3DecalGameResources__new_0 ()
    returning i64
    (Unit3DecalGameResources__clinit)
    local this : i64 = (jnew (deref jcid_Unit3DecalGameResources) (deref jsize_Unit3DecalGameResources))
    (Unit3DecalGameResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Unit3DecalGameResources__m_append_2__pSS i64 i64 i64 -> i64
fn Unit3DecalGameResources__m_append_2__pSS (this p_ROOT p_sizeString)
    returning i64
    let this = (jI this)
    let p_ROOT = (jI p_ROOT)
    let p_sizeString = (jI p_sizeString)
    local l_ROOT : i64 = p_ROOT
    local l_sizeString : i64 = p_sizeString
    (BasicGameResources__m_append_2__hSS this (deref l_ROOT) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Unit3DecalGameResources__m_getString_0 i64 -> i64
fn Unit3DecalGameResources__m_getString_0 (this)
    returning i64
    let this = (jI this)
    if (jt (AndroidUtil__s_isAndroid_0))
        return (jm_getStringForFeature_1__hU (GameGraphicsResourceUtil__s_getInstance_0) (jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS (GraphicsFeatureFactory__s_getInstance_0)))
    else
        return (BasicGameResources__m_getString_0 this)

