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
# jpackage org.allbinary.game.layer.pickup
# jclass PickupBehavior extends Object implements PickupBehaviorInterface
# jfield PickupBehavior logUtil countedIndex ownerLayerInterface
global PickupBehavior__sinit = 0:i64
global PickupBehavior__sv_NULL_PICKUP_BEHAVIOR = 0:i64
# jsig PickupBehavior__sget_NULL_PICKUP_BEHAVIOR -> i64
fn PickupBehavior__sget_NULL_PICKUP_BEHAVIOR ()
    returning i64
    (PickupBehavior__clinit)
    return (deref PickupBehavior__sv_NULL_PICKUP_BEHAVIOR)
# jsig PickupBehavior__sset_NULL_PICKUP_BEHAVIOR i64 -> i64
fn PickupBehavior__sset_NULL_PICKUP_BEHAVIOR (v)
    returning i64
    let v = (jI v)
    (PickupBehavior__clinit)
    PickupBehavior__sv_NULL_PICKUP_BEHAVIOR = v
    return v
# jsig PickupBehavior__clinit -> i64
fn PickupBehavior__clinit ()
    returning i64
    if ((deref PickupBehavior__sinit) != 0:i64)
        return 0:i64
    PickupBehavior__sinit = 1:i64
    (Object__clinit)
    PickupBehavior__sv_NULL_PICKUP_BEHAVIOR = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig PickupBehavior__initFields i64 -> i64
fn PickupBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (PickupBehavior__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupBehavior__s_getNullInstance_0 -> i64
fn PickupBehavior__s_getNullInstance_0 ()
    returning i64
    (PickupBehavior__clinit)
    if (jt (jb ((PickupBehavior__sget_NULL_PICKUP_BEHAVIOR) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (PickupBehavior__sset_NULL_PICKUP_BEHAVIOR (PickupBehavior__new_2 (CollidableCompositeLayer__s_getNullInstance_0) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PickupBehavior__sget_NULL_PICKUP_BEHAVIOR)
# jsig PickupBehavior__init_2 i64 i64 i64 -> i64
fn PickupBehavior__init_2 (this p_ownerLayerInterface p_countedIndex)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_countedIndex = (jI p_countedIndex)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_countedIndex : i64 = p_countedIndex
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickupBehavior__initFields this)
    (PickupBehavior__uset_ownerLayerInterface this (deref l_ownerLayerInterface))
    (PickupBehavior__uset_countedIndex this (deref l_countedIndex))
    return 0:i64
# jsig PickupBehavior__new_2 i64 i64 -> i64
fn PickupBehavior__new_2 (p_ownerLayerInterface p_countedIndex)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_countedIndex = (jI p_countedIndex)
    (PickupBehavior__clinit)
    local this : i64 = (jnew (deref jcid_PickupBehavior) (deref jsize_PickupBehavior))
    (PickupBehavior__init_2 (deref this) p_ownerLayerInterface p_countedIndex)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickupBehavior__m_doPickup_1__pO__xPickupProcessorInterface i64 i64 -> i64
fn PickupBehavior__m_doPickup_1__pO__xPickupProcessorInterface (this p_pickupProcessorInterface)
    returning i64
    let this = (jI this)
    let p_pickupProcessorInterface = (jI p_pickupProcessorInterface)
    local l_pickupProcessorInterface : i64 = p_pickupProcessorInterface
    loop ()
        local l_healthInterfaceCompositeInterface : i64 = (PickupBehavior__uget_ownerLayerInterface this)
        if (jt (jm_isAlive_0 (jm_getHealthInterface_0 (deref l_healthInterfaceCompositeInterface))))
            (jm_process_1__hO (deref l_pickupProcessorInterface) (PickupBehavior__uget_ownerLayerInterface this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (PickupBehavior__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "doPickup") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupBehavior__m_doPickupLayer_1__pO__xPickedUpLayerInterface i64 i64 -> i64
fn PickupBehavior__m_doPickupLayer_1__pO__xPickedUpLayerInterface (this p_pickupLayerInterface)
    returning i64
    let this = (jI this)
    let p_pickupLayerInterface = (jI p_pickupLayerInterface)
    local l_pickupLayerInterface : i64 = p_pickupLayerInterface
    loop ()
        local l_pickedUpLayerInterfaceFactoryInterface : i64 = (jm_getPickedUpLayerInterfaceFactoryInterface_0 (deref l_pickupLayerInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_pickedUpLayerType : i64 = (jm_getPickedUpLayerType_0 (deref l_pickedUpLayerInterfaceFactoryInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_pickedUpLayerTypeFactory : i64 = (PickedUpLayerTypeFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_pickedUpLayerType) == (jgetf_BEAM (deref l_pickedUpLayerTypeFactory))))) or (jt (jb ((deref l_pickedUpLayerType) == (jgetf_MINE (deref l_pickedUpLayerTypeFactory)))))))) or (jt (jb ((deref l_pickedUpLayerType) == (jgetf_PROJECTILE (deref l_pickedUpLayerTypeFactory)))))))) or (jt (jb ((deref l_pickedUpLayerType) == (jgetf_ENHANCEMENT (deref l_pickedUpLayerTypeFactory))))))))
            (jm_add_1__hO__xCountedPickedUpLayerInterfaceFactoryInterface this (deref l_pickedUpLayerInterfaceFactoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_getPickedUpLayerType_0 (deref l_pickedUpLayerInterfaceFactoryInterface)) == (jgetf_PART (deref l_pickedUpLayerTypeFactory)))))
                local l_collidableDestroyableDamageableLayer : i64 = (PickupBehavior__uget_ownerLayerInterface this)
                (jm_addPart_1__hO__xPickedUpLayerInterfaceFactoryInterface (deref l_collidableDestroyableDamageableLayer) (deref l_pickedUpLayerInterfaceFactoryInterface))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((deref l_pickedUpLayerType) == (jgetf_NONE (deref l_pickedUpLayerTypeFactory)))))
                    _;
                else
                    local l_pickupProcessorInterface : i64 = (deref l_pickedUpLayerInterfaceFactoryInterface)
                    (jm_doPickup_1__hO__xPickupProcessorInterface this (deref l_pickupProcessorInterface))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        (jm_setPickedUp_0 (deref l_pickupLayerInterface))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "doPickup") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupBehavior__m_add_1__pO__xCountedPickedUpLayerInterfaceFactoryInterface i64 i64 -> i64
fn PickupBehavior__m_add_1__pO__xCountedPickedUpLayerInterfaceFactoryInterface (this p_countedPickedUpLayerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_countedPickedUpLayerInterfaceFactoryInterface = (jI p_countedPickedUpLayerInterfaceFactoryInterface)
    local l_countedPickedUpLayerInterfaceFactoryInterface : i64 = p_countedPickedUpLayerInterfaceFactoryInterface
    local l_partIndex : i64 = (ji ((jm_getId_0 (deref l_countedPickedUpLayerInterfaceFactoryInterface)) + (PickupBehavior__uget_countedIndex this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAt_2__hOI__xCountedPickedUpLayerInterfaceFactoryInterface_int this (deref l_countedPickedUpLayerInterfaceFactoryInterface) (deref l_partIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupBehavior__m_addAt_2__pOI__xCountedPickedUpLayerInterfaceFactoryInterface_int i64 i64 i64 -> i64
fn PickupBehavior__m_addAt_2__pOI__xCountedPickedUpLayerInterfaceFactoryInterface_int (this p_countedPickedUpLayerInterfaceFactoryInterface p_partIndex)
    returning i64
    let this = (jI this)
    let p_countedPickedUpLayerInterfaceFactoryInterface = (jI p_countedPickedUpLayerInterfaceFactoryInterface)
    let p_partIndex = (jI p_partIndex)
    local l_countedPickedUpLayerInterfaceFactoryInterface : i64 = p_countedPickedUpLayerInterfaceFactoryInterface
    local l_partIndex : i64 = p_partIndex
    local l_collidableDestroyableDamageableLayer : i64 = (PickupBehavior__uget_ownerLayerInterface this)
    local l_countedLayerInterfaceFactory : i64 = (jr_aget (jm_getPartInterfaceArray_0 (deref l_collidableDestroyableDamageableLayer)) (deref l_partIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTotal_1__hI (deref l_countedLayerInterfaceFactory) (ji ((jm_getTotal_0 (deref l_countedLayerInterfaceFactory)) + (jm_getTotal_0 (deref l_countedPickedUpLayerInterfaceFactoryInterface)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickupBehavior__m_getFirstAvailableCountedLayerInterfaceFactory_1__pA__xPickedUpLayerTypeA i64 i64 -> i64
fn PickupBehavior__m_getFirstAvailableCountedLayerInterfaceFactory_1__pA__xPickedUpLayerTypeA (this p_pickedUpLayerTypeArray)
    returning i64
    let this = (jI this)
    let p_pickedUpLayerTypeArray = (jI p_pickedUpLayerTypeArray)
    local l_pickedUpLayerTypeArray : i64 = p_pickedUpLayerTypeArray
    local l_collidableDestroyableDamageableLayer : i64 = (PickupBehavior__uget_ownerLayerInterface this)
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_collidableDestroyableDamageableLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_nextCountedLayerInterfaceFactory : i64 = 0:i64
    local l_countedPickedUpLayerInterfaceFactory : i64 = 0:i64
    local l_index : i64 = (PickupBehavior__uget_countedIndex this)
    local jfirst_N74698 : bool = true
    loop ()
        if (not (deref jfirst_N74698))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74698 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextCountedLayerInterfaceFactory = (jr_aget (jm_getPartInterfaceArray_0 (deref l_collidableDestroyableDamageableLayer)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_countedPickedUpLayerInterfaceFactory = (jm_getCountedPickedUpLayerInterfaceFactory_0 (deref l_nextCountedLayerInterfaceFactory))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = (jr_alen (deref l_pickedUpLayerTypeArray))
        local jfirst_N74796 : bool = true
        loop ()
            jfirst_N74796 = false
            if (not (jt (jb ((do (l_index2 = (ji ((deref l_index2) - 1:i64))) (deref l_index2)) >= 0:i64))))
                break;
            if (jt (jb ((jm_getPickedUpLayerType_0 (deref l_countedPickedUpLayerInterfaceFactory)) == (jr_aget (deref l_pickedUpLayerTypeArray) (deref l_index2)))))
                if (jt (jb ((jm_getTotal_0 (deref l_nextCountedLayerInterfaceFactory)) > 0:i64)))
                    return (deref l_nextCountedLayerInterfaceFactory)
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CountedLayerInterfaceFactoryPart__sget_NULL_COUNTED_LAYER_INTERFACE_FACTORY)
# jsig PickupBehavior__m_getCountedLayerInterfaceFactoryForSlot_1__pI i64 i64 -> i64
fn PickupBehavior__m_getCountedLayerInterfaceFactoryForSlot_1__pI (this p_slotIndex)
    returning i64
    let this = (jI this)
    let p_slotIndex = (jI p_slotIndex)
    local l_slotIndex : i64 = p_slotIndex
    local l_currentSlot : i64 = 0:i64
    local l_collidableDestroyableDamageableLayer : i64 = (PickupBehavior__uget_ownerLayerInterface this)
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_collidableDestroyableDamageableLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_nextCountedLayerInterfaceFactory : i64 = 0:i64
    local l_index : i64 = (PickupBehavior__uget_countedIndex this)
    local jfirst_N75331 : bool = true
    loop ()
        if (not (deref jfirst_N75331))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75331 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextCountedLayerInterfaceFactory = (jr_aget (jm_getPartInterfaceArray_0 (deref l_collidableDestroyableDamageableLayer)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getTotal_0 (deref l_nextCountedLayerInterfaceFactory)) > 0:i64)))
            if (jt (jb ((deref l_currentSlot) == (deref l_slotIndex))))
                return (deref l_nextCountedLayerInterfaceFactory)
            else
                l_currentSlot = (ji ((deref l_currentSlot) + 1:i64))
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CountedLayerInterfaceFactoryPart__sget_NULL_COUNTED_LAYER_INTERFACE_FACTORY)
# jsig PickupBehavior__m_getCountedIndex_0 i64 -> i64
fn PickupBehavior__m_getCountedIndex_0 (this)
    returning i64
    let this = (jI this)
    return (PickupBehavior__uget_countedIndex this)

