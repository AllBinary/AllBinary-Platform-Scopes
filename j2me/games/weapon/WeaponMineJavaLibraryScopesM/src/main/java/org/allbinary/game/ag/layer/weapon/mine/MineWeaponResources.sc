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
# jpackage org.allbinary.game.ag.layer.weapon.mine
# jclass MineWeaponResources extends BasicGameResources
# jfield MineWeaponResources DROP_TEXT_RESOURCE DROP_RESOURCE DROP_ICON_RESOURCE
global MineWeaponResources__sinit = 0:i64
global MineWeaponResources__sv_instance = 0:i64
# jsig MineWeaponResources__sget_instance -> i64
fn MineWeaponResources__sget_instance ()
    returning i64
    (MineWeaponResources__clinit)
    return (deref MineWeaponResources__sv_instance)
# jsig MineWeaponResources__sset_instance i64 -> i64
fn MineWeaponResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (MineWeaponResources__clinit)
    MineWeaponResources__sv_instance = v
    return v
# jsig MineWeaponResources__clinit -> i64
fn MineWeaponResources__clinit ()
    returning i64
    if ((deref MineWeaponResources__sinit) != 0:i64)
        return 0:i64
    MineWeaponResources__sinit = 1:i64
    (BasicGameResources__clinit)
    MineWeaponResources__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig MineWeaponResources__initFields i64 -> i64
fn MineWeaponResources__initFields (this)
    returning i64
    let this = (jI this)
    (MineWeaponResources__uset_DROP_TEXT_RESOURCE this (jr_str "/mine_drop_text_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineWeaponResources__uset_DROP_RESOURCE this (jr_str "/mine_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineWeaponResources__uset_DROP_ICON_RESOURCE this (jr_str "/mine_drop_icon_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineWeaponResources__s_getInstance_0 -> i64
fn MineWeaponResources__s_getInstance_0 ()
    returning i64
    (MineWeaponResources__clinit)
    if (jt (jb ((MineWeaponResources__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (MineWeaponResources__sset_instance (MineWeaponResources__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (MineWeaponResources__sget_instance)
# jsig MineWeaponResources__init_0 i64 -> i64
fn MineWeaponResources__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicGameResources__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineWeaponResources__initFields this)
    local l_ROOT : i64 = (jr_str "/mine")
    local l_SMALL : i64 = (jr_str "_20_by_20.png")
    local l_MEDIUM : i64 = (deref l_SMALL)
    local l_SIZE_FOUR : i64 = (deref l_SMALL)
    local l_SIZE_FIVE : i64 = (deref l_SMALL)
    local l_SIZE_SIX : i64 = (deref l_SMALL)
    local l_SIZE : i64 = (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 (deref l_SMALL)) (jr_aput ja1 1:i64 (deref l_MEDIUM)) (jr_aput ja1 2:i64 (deref l_SIZE_FOUR)) (jr_aput ja1 3:i64 (deref l_SIZE_FIVE)) (jr_aput ja1 4:i64 (deref l_SIZE_SIX)) ja1)
    (BasicGameResources__m_init_2__hSA__xString_StringA this (deref l_ROOT) (deref l_SIZE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MineWeaponResources__new_0 -> i64
fn MineWeaponResources__new_0 ()
    returning i64
    (MineWeaponResources__clinit)
    local this : i64 = (jnew (deref jcid_MineWeaponResources) (deref jsize_MineWeaponResources))
    (MineWeaponResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

