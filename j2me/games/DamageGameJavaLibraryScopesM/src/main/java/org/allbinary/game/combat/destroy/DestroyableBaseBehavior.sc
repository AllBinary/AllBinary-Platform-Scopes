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
# jpackage org.allbinary.game.combat.destroy
# jclass DestroyableBaseBehavior extends Object implements DestroyableInterface
global DestroyableBaseBehavior__sinit = 0:i64
global DestroyableBaseBehavior__sv_instance = 0:i64
# jsig DestroyableBaseBehavior__sget_instance -> i64
fn DestroyableBaseBehavior__sget_instance ()
    returning i64
    (DestroyableBaseBehavior__clinit)
    return (deref DestroyableBaseBehavior__sv_instance)
# jsig DestroyableBaseBehavior__sset_instance i64 -> i64
fn DestroyableBaseBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (DestroyableBaseBehavior__clinit)
    DestroyableBaseBehavior__sv_instance = v
    return v
# jsig DestroyableBaseBehavior__clinit -> i64
fn DestroyableBaseBehavior__clinit ()
    returning i64
    if ((deref DestroyableBaseBehavior__sinit) != 0:i64)
        return 0:i64
    DestroyableBaseBehavior__sinit = 1:i64
    (Object__clinit)
    DestroyableBaseBehavior__sv_instance = (DestroyableBaseBehavior__new_0)
    return 0:i64
# jsig DestroyableBaseBehavior__initFields i64 -> i64
fn DestroyableBaseBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DestroyableBaseBehavior__init_0 i64 -> i64
fn DestroyableBaseBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DestroyableBaseBehavior__initFields this)
# jsig DestroyableBaseBehavior__new_0 -> i64
fn DestroyableBaseBehavior__new_0 ()
    returning i64
    (DestroyableBaseBehavior__clinit)
    local this : i64 = (jnew (deref jcid_DestroyableBaseBehavior) (deref jsize_DestroyableBaseBehavior))
    (DestroyableBaseBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyableBaseBehavior__s_getInstance_0 -> i64
fn DestroyableBaseBehavior__s_getInstance_0 ()
    returning i64
    (DestroyableBaseBehavior__clinit)
    return (DestroyableBaseBehavior__sget_instance)
# jsig DestroyableBaseBehavior__m_getName_0 i64 -> i64
fn DestroyableBaseBehavior__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig DestroyableBaseBehavior__m_isDestroyed_0 i64 -> i64
fn DestroyableBaseBehavior__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyableBaseBehavior__m_setDestroyed_1__pZ i64 i64 -> i64
fn DestroyableBaseBehavior__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    return 0:i64

