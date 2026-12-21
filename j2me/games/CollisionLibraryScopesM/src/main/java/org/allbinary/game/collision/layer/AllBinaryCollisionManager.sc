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
# jpackage org.allbinary.game.collision.layer
# jclass AllBinaryCollisionManager extends Object
global AllBinaryCollisionManager__sinit = 0:i64
global AllBinaryCollisionManager__sv_allBinaryCollisionManager = 0:i64
# jsig AllBinaryCollisionManager__sget_allBinaryCollisionManager -> i64
fn AllBinaryCollisionManager__sget_allBinaryCollisionManager ()
    returning i64
    (AllBinaryCollisionManager__clinit)
    return (deref AllBinaryCollisionManager__sv_allBinaryCollisionManager)
# jsig AllBinaryCollisionManager__sset_allBinaryCollisionManager i64 -> i64
fn AllBinaryCollisionManager__sset_allBinaryCollisionManager (v)
    returning i64
    let v = (jI v)
    (AllBinaryCollisionManager__clinit)
    AllBinaryCollisionManager__sv_allBinaryCollisionManager = v
    return v
# jsig AllBinaryCollisionManager__clinit -> i64
fn AllBinaryCollisionManager__clinit ()
    returning i64
    if ((deref AllBinaryCollisionManager__sinit) != 0:i64)
        return 0:i64
    AllBinaryCollisionManager__sinit = 1:i64
    (Object__clinit)
    AllBinaryCollisionManager__sv_allBinaryCollisionManager = (AllBinaryCollisionManager__new_0)
    return 0:i64
# jsig AllBinaryCollisionManager__initFields i64 -> i64
fn AllBinaryCollisionManager__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryCollisionManager__init_0 i64 -> i64
fn AllBinaryCollisionManager__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryCollisionManager__initFields this)
    return 0:i64
# jsig AllBinaryCollisionManager__new_0 -> i64
fn AllBinaryCollisionManager__new_0 ()
    returning i64
    (AllBinaryCollisionManager__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryCollisionManager) (deref jsize_AllBinaryCollisionManager))
    (AllBinaryCollisionManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryCollisionManager__s_getInstance_0 -> i64
fn AllBinaryCollisionManager__s_getInstance_0 ()
    returning i64
    (AllBinaryCollisionManager__clinit)
    return (AllBinaryCollisionManager__sget_allBinaryCollisionManager)
# jsig AllBinaryCollisionManager__m_process_3__pOOI__xLayerManager_CollidableInterfaceCompositeInterface_int i64 i64 i64 i64 -> i64
fn AllBinaryCollisionManager__m_process_3__pOOI__xLayerManager_CollidableInterfaceCompositeInterface_int (this p_layerManager p_collidableInterfaceCompositeInterface p_startIndex)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    let p_startIndex = (jI p_startIndex)
    local l_layerManager : i64 = p_layerManager
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_startIndex : i64 = p_startIndex
    local l_size : i64 = (jm_getSize_0 (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_startIndex) + 1:i64))
    local jfirst_N69984 : bool = true
    loop ()
        if (not (deref jfirst_N69984))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69984 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_collidableInterfaceCompositeInterface2 : i64 = (jm_getLayerAt_1__hI (deref l_layerManager) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_collide_3__hOOO__xLayerManager_CollidableInterfaceCompositeInterface_CollidableInterfaceCompositeInterface this (deref l_layerManager) (deref l_collidableInterfaceCompositeInterface) (deref l_collidableInterfaceCompositeInterface2))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryCollisionManager__m_collide_3__pOOO__xLayerManager_CollidableInterfaceCompositeInterface_CollidableInterfaceCompositeInterface i64 i64 i64 i64 -> i64
fn AllBinaryCollisionManager__m_collide_3__pOOO__xLayerManager_CollidableInterfaceCompositeInterface_CollidableInterfaceCompositeInterface (this p_layerManager p_collidableInterfaceCompositeInterface p_collidableInterfaceCompositeInterface2)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    let p_collidableInterfaceCompositeInterface2 = (jI p_collidableInterfaceCompositeInterface2)
    local l_layerManager : i64 = p_layerManager
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_collidableInterfaceCompositeInterface2 : i64 = p_collidableInterfaceCompositeInterface2
    local l_collidableBase2 : i64 = (jm_getCollidableInferface_0 (deref l_collidableInterfaceCompositeInterface2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_collidableBase : i64 = (jm_getCollidableInferface_0 (deref l_collidableInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isCollidable_1__hO__xCollidableCompositeLayer (deref l_collidableBase2) (deref l_collidableInterfaceCompositeInterface)))
        if (jt (jm_isCollisionInterface_2__hOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (deref l_collidableBase) (deref l_collidableInterfaceCompositeInterface) (deref l_collidableInterfaceCompositeInterface2)))
            (jm_collideInterface_2__hOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (deref l_collidableBase) (deref l_collidableInterfaceCompositeInterface) (deref l_collidableInterfaceCompositeInterface2))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_collideInterface_2__hOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (deref l_collidableBase2) (deref l_collidableInterfaceCompositeInterface) (deref l_collidableInterfaceCompositeInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

