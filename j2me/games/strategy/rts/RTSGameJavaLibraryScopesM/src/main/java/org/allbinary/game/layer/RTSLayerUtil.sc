#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass RTSLayerUtil extends Object
# jfield RTSLayerUtil logUtil groupCommonFactory MAX_RELOAD_TIME
global RTSLayerUtil__sinit = 0:i64
global RTSLayerUtil__sv_instance = 0:i64
# jsig RTSLayerUtil__sget_instance -> i64
fn RTSLayerUtil__sget_instance ()
    returning i64
    (RTSLayerUtil__clinit)
    return (deref RTSLayerUtil__sv_instance)
# jsig RTSLayerUtil__sset_instance i64 -> i64
fn RTSLayerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (RTSLayerUtil__clinit)
    RTSLayerUtil__sv_instance = v
    return v
# jsig RTSLayerUtil__clinit -> i64
fn RTSLayerUtil__clinit ()
    returning i64
    if ((deref RTSLayerUtil__sinit) != 0:i64)
        return 0:i64
    RTSLayerUtil__sinit = 1:i64
    (Object__clinit)
    RTSLayerUtil__sv_instance = (RTSLayerUtil__new_0)
    return 0:i64
# jsig RTSLayerUtil__initFields i64 -> i64
fn RTSLayerUtil__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerUtil__uset_groupCommonFactory this (GroupCommonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerUtil__uset_MAX_RELOAD_TIME this (jldiv (Integer__sget_MAX_VALUE) 100000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerUtil__init_0 i64 -> i64
fn RTSLayerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayerUtil__initFields this)
# jsig RTSLayerUtil__new_0 -> i64
fn RTSLayerUtil__new_0 ()
    returning i64
    (RTSLayerUtil__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerUtil) (deref jsize_RTSLayerUtil))
    (RTSLayerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerUtil__s_getInstance_0 -> i64
fn RTSLayerUtil__s_getInstance_0 ()
    returning i64
    (RTSLayerUtil__clinit)
    return (RTSLayerUtil__sget_instance)
# jsig RTSLayerUtil__m_createWeaponProperties_3__pOII__xWeaponProperties_int_int i64 i64 i64 i64 -> i64
fn RTSLayerUtil__m_createWeaponProperties_3__pOII__xWeaponProperties_int_int (this p_weaponProperties p_currentLevel p_lastLevel)
    returning i64
    let this = (jI this)
    let p_weaponProperties = (jI p_weaponProperties)
    let p_currentLevel = (jI p_currentLevel)
    let p_lastLevel = (jI p_lastLevel)
    local l_weaponProperties : i64 = p_weaponProperties
    local l_currentLevel : i64 = p_currentLevel
    local l_lastLevel : i64 = p_lastLevel
    local l_reloadTime : i64 = (jm_getReloadTime_0 (deref l_weaponProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_lastLevel) > (deref l_currentLevel))))
        l_reloadTime = (jladd (deref l_reloadTime) 50:i64)
        _;
    else
        if (jt (jb ((deref l_lastLevel) < (deref l_currentLevel))))
            l_reloadTime = (jlsub (deref l_reloadTime) 50:i64)
            _;
        _;
    local l_newWeaponProperties : i64 = (WeaponProperties__new_5 (deref l_reloadTime) (jm_getTargetingTime_0 (deref l_weaponProperties)) (jm_getUnscaled_0 (jm_getSpeed_0 (deref l_weaponProperties))) (ji ((jidiv (jm_getDamage_0 (deref l_weaponProperties)) (deref l_lastLevel)) * (deref l_currentLevel))) (jm_getDissipation_0 (deref l_weaponProperties)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newWeaponProperties)
# jsig RTSLayerUtil__m_downgrade_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerUtil__m_downgrade_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_setLevel_1__hI (deref l_rtsLayer) (ji ((jm_getLevel_0 (deref l_rtsLayer)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_partInterface : i64 = 0:i64
    local l_index : i64 = (deref l_size)
    local jfirst_N80822 : bool = true
    loop ()
        jfirst_N80822 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_partInterface = (jr_aget (deref l_partInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setWeaponProperties_1__hO (deref l_partInterface) (jm_createWeaponProperties_3__hUII this (jm_getWeaponProperties_0 (deref l_partInterface)) (jm_getLevel_0 (deref l_rtsLayer)) (ji ((jm_getLevel_0 (deref l_rtsLayer)) + 1:i64))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_select_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerUtil__m_upgrade_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerUtil__m_upgrade_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_setLevel_1__hI (deref l_rtsLayer) (ji ((jm_getLevel_0 (deref l_rtsLayer)) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_partInterface : i64 = 0:i64
    local l_index : i64 = (deref l_size)
    local jfirst_N81276 : bool = true
    loop ()
        jfirst_N81276 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_partInterface = (jr_aget (deref l_partInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setWeaponProperties_1__hO (deref l_partInterface) (jm_createWeaponProperties_3__hUII this (jm_getWeaponProperties_0 (deref l_partInterface)) (jm_getLevel_0 (deref l_rtsLayer)) (ji ((jm_getLevel_0 (deref l_rtsLayer)) - 1:i64))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_select_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerUtil__m_getCostExponential_1__pL i64 i64 -> i64
fn RTSLayerUtil__m_getCostExponential_1__pL (this p_cost)
    returning i64
    let this = (jI this)
    let p_cost = (jI p_cost)
    local l_cost : i64 = p_cost
    return (jldiv (jlmul (jlmul (deref l_cost) (deref l_cost)) (deref l_cost)) (jlmul (deref l_cost) 1000:i64))
# jsig RTSLayerUtil__m_getWeaponPropertiesCost_1__pO__xWeaponProperties i64 i64 -> i64
fn RTSLayerUtil__m_getWeaponPropertiesCost_1__pO__xWeaponProperties (this p_weaponProperties)
    returning i64
    let this = (jI this)
    let p_weaponProperties = (jI p_weaponProperties)
    local l_weaponProperties : i64 = p_weaponProperties
    local l_cost : i64 = (jladd (ji ((jm_getDamage_0 (deref l_weaponProperties)) + (jm_getRange_0 (deref l_weaponProperties)))) (jlshr (jldiv (RTSLayerUtil__uget_MAX_RELOAD_TIME this) (jm_getReloadTime_0 (deref l_weaponProperties))) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_cost = (jm_getCostExponential_1__hL this (deref l_cost))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ji (deref l_cost))
# jsig RTSLayerUtil__m_getCost_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerUtil__m_getCost_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    local l_total : i64 = 0:i64
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_partInterface : i64 = 0:i64
    local l_weaponProperties : i64 = 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N82166 : bool = true
    loop ()
        if (not (deref jfirst_N82166))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N82166 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_partInterface = (jr_aget (deref l_partInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_weaponProperties = (jm_getWeaponProperties_0 (deref l_partInterface))
        if ((deref jexc) != 0:i64)
            break;
        l_total = (ji ((deref l_total) + (jm_getWeaponPropertiesCost_1__hO__xWeaponProperties this (deref l_weaponProperties))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_total)
# jsig RTSLayerUtil__m_getDowngradeCost_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerUtil__m_getDowngradeCost_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_downgradeCost : i64 = 0:i64
    local l_partInterface : i64 = 0:i64
    local l_weaponProperties : i64 = 0:i64
    local l_downgradeWeaponCost : i64 = 0:i64
    local l_currentWeaponCost : i64 = 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N82656 : bool = true
    loop ()
        if (not (deref jfirst_N82656))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N82656 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_partInterface = (jr_aget (deref l_partInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_weaponProperties = (jm_getWeaponProperties_0 (deref l_partInterface))
        if ((deref jexc) != 0:i64)
            break;
        l_downgradeWeaponCost = (jm_getWeaponPropertiesCost_1__hO this (jm_createWeaponProperties_3__hOII__xWeaponProperties_int_int this (deref l_weaponProperties) (ji ((jm_getLevel_0 (deref l_rtsLayer)) - 1:i64)) (jm_getLevel_0 (deref l_rtsLayer))))
        if ((deref jexc) != 0:i64)
            break;
        l_currentWeaponCost = (jm_getWeaponPropertiesCost_1__hO__xWeaponProperties this (deref l_weaponProperties))
        if ((deref jexc) != 0:i64)
            break;
        l_downgradeCost = (ji ((deref l_downgradeCost) + (ji ((deref l_currentWeaponCost) - (deref l_downgradeWeaponCost)))))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_downgradeCost = (jidiv (ji ((deref l_downgradeCost) * 9:i64)) 10:i64)
    (jm_putF_3__hSOS (RTSLayerUtil__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Total Cost: ")) (deref l_downgradeCost))) this (jr_str "getDowngradeCost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_downgradeCost)
# jsig RTSLayerUtil__m_getUpgradeCost_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerUtil__m_getUpgradeCost_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    local l_upgradeCost : i64 = 0:i64
    local l_partInterfaceArray : i64 = (jm_getPartInterfaceArray_0 (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_partInterfaceArray))
    local l_partInterface : i64 = 0:i64
    local l_weaponProperties : i64 = 0:i64
    local l_upgradedWeaponCost : i64 = 0:i64
    local l_currentWeaponCost : i64 = 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N83419 : bool = true
    loop ()
        if (not (deref jfirst_N83419))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N83419 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_partInterface = (jr_aget (deref l_partInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_weaponProperties = (jm_getWeaponProperties_0 (deref l_partInterface))
        if ((deref jexc) != 0:i64)
            break;
        l_upgradedWeaponCost = (jm_getWeaponPropertiesCost_1__hO this (jm_createWeaponProperties_3__hOII__xWeaponProperties_int_int this (deref l_weaponProperties) (ji ((jm_getLevel_0 (deref l_rtsLayer)) + 1:i64)) (jm_getLevel_0 (deref l_rtsLayer))))
        if ((deref jexc) != 0:i64)
            break;
        l_currentWeaponCost = (jm_getWeaponPropertiesCost_1__hO__xWeaponProperties this (deref l_weaponProperties))
        if ((deref jexc) != 0:i64)
            break;
        l_upgradeCost = (ji ((deref l_upgradeCost) + (ji ((deref l_upgradedWeaponCost) - (deref l_currentWeaponCost)))))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (RTSLayerUtil__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Total Cost: ")) (deref l_upgradeCost))) this (jr_str "getUpgradeCost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_upgradeCost)
# jsig RTSLayerUtil__m_destroyAndClear_1__pO__xBasicArrayList i64 i64 -> i64
fn RTSLayerUtil__m_destroyAndClear_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_rtsLayer : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N83938 : bool = true
    loop ()
        if (not (deref jfirst_N83938))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N83938 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_rtsLayer = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDestroyed_1__hZ (deref l_rtsLayer) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerUtil__m_createFakeRTSLayerHashtable_1__pO__xBaseRaceTrackGeographicMap i64 i64 -> i64
fn RTSLayerUtil__m_createFakeRTSLayerHashtable_1__pO__xBaseRaceTrackGeographicMap (this p_baseRaceTrackGeographicMap)
    returning i64
    let this = (jI this)
    let p_baseRaceTrackGeographicMap = (jI p_baseRaceTrackGeographicMap)
    local l_baseRaceTrackGeographicMap : i64 = p_baseRaceTrackGeographicMap
    local l_hashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerManager : i64 = (FakeLayerManager__new_1 (GameInfo__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGeographicMapInterface_1__hA__xBasicGeographicMapA (deref l_layerManager) (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (deref l_baseRaceTrackGeographicMap)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUO (deref l_hashtable) (AllBinaryGameLayerManager__sget_ID) (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSU (deref l_hashtable) (jgetf_NAME (DirectionFactory__s_getInstance_0)) (jgetf_LEFT (DirectionFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (deref l_hashtable) (jgetf_ID (RTSLayerUtil__uget_groupCommonFactory this)) (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)

