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
# jpackage org.allbinary.game.configuration.feature
# jclass Features extends Object
# jfield Features logUtil commonStrings list defaultList
global Features__sinit = 0:i64
global Features__sv_SINGLETON = 0:i64
# jsig Features__sget_SINGLETON -> i64
fn Features__sget_SINGLETON ()
    returning i64
    (Features__clinit)
    return (deref Features__sv_SINGLETON)
# jsig Features__sset_SINGLETON i64 -> i64
fn Features__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (Features__clinit)
    Features__sv_SINGLETON = v
    return v
# jsig Features__clinit -> i64
fn Features__clinit ()
    returning i64
    if ((deref Features__sinit) != 0:i64)
        return 0:i64
    Features__sinit = 1:i64
    (Object__clinit)
    Features__sv_SINGLETON = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig Features__initFields i64 -> i64
fn Features__initFields (this)
    returning i64
    let this = (jI this)
    (Features__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Features__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Features__s_getInstance_0 -> i64
fn Features__s_getInstance_0 ()
    returning i64
    (Features__clinit)
    if (jt (jb ((Features__sget_SINGLETON) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (Features__sset_SINGLETON (Features__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (Features__sget_SINGLETON)
# jsig Features__init_0 i64 -> i64
fn Features__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Features__initFields this)
    (Features__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Features__uset_defaultList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Features__new_0 -> i64
fn Features__new_0 ()
    returning i64
    (Features__clinit)
    local this : i64 = (jnew (deref jcid_Features) (deref jsize_Features))
    (Features__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Features__m_addDefault_1__pO__xFeature i64 i64 -> i64
fn Features__m_addDefault_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    (jm_add_1__hO__xFeature this (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_contains_1__hO__xFeature (Features__uget_defaultList this) (deref l_gameFeature))))
        (jm_add_1__hO__xFeature (Features__uget_defaultList this) (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Features__m_add_1__pO__xFeature i64 i64 -> i64
fn Features__m_add_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    if (jt (jnot (jm_contains_1__hO__xFeature (Features__uget_list this) (deref l_gameFeature))))
        (jm_putF_3__hSOS (Features__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_0 (deref l_gameFeature)))) this (jgetf_ADD (Features__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xFeature (Features__uget_list this) (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireEvent_1__hO__xGameFeatureEvent (GameFeatureEventHandler__s_getInstance_0) (GameFeatureEvent__new_2 (deref l_gameFeature) (jm_toString_0 (deref l_gameFeature))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Features__m_removeDefault_1__pO__xFeature i64 i64 -> i64
fn Features__m_removeDefault_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    (jm_putF_3__hSOS (Features__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jm_toString_0 (deref l_gameFeature)))) this (jr_str "removeDefault"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xFeature this (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xFeature (Features__uget_defaultList this) (deref l_gameFeature))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Features__m_remove_1__pO__xFeature i64 i64 -> i64
fn Features__m_remove_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    if (jt (jm_contains_1__hO__xFeature (Features__uget_list this) (deref l_gameFeature)))
        (jm_putF_3__hSOS (Features__uget_logUtil this) (jgetf_START (Features__uget_commonStrings this)) this (jgetf_REMOVE (Features__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_remove_1__hO__xFeature (Features__uget_list this) (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_fireEvent_1__hO__xGameFeatureEvent (GameFeatureEventHandler__s_getInstance_0) (GameFeatureEvent__new_2 (deref l_gameFeature) (jm_toString_0 (deref l_gameFeature))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig Features__m_init_0 i64 -> i64
fn Features__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_gameFeatureFactory : i64 = (GameFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_inputFeatureFactory : i64 = (InputFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_sensorFeatureFactory : i64 = (SensorFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_touchFeatureFactory : i64 = (TouchFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_ARTIFICIAL_INTELLEGENCE_PROCESSOR (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_COLLIDABLE_INTERFACE_LAYER_PROCESSOR (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_GAME_INPUT_LAYER_PROCESSOR (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_TICKABLE_LAYER_PROCESSOR (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_MULTI_KEY_PRESS (deref l_inputFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_REMOVE_DUPLICATE_KEY_PRESSES (deref l_inputFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_SCREEN_SHAKE (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_POST_IMAGE_LOADING_MODIFICATION (deref l_gameFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isOverScan_0 (deref l_operatingSystemInterface)))
            (jm_addDefault_1__hU this (jgetf_NO_ORIENTATION (deref l_sensorFeatureFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addDefault_1__hU this (jgetf_HIDE_SCREEN_BUTTONS (deref l_touchFeatureFactory)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_addDefault_1__hU this (jgetf_ORIENTATION_SENSORS (deref l_sensorFeatureFactory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addDefault_1__hU this (jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS (deref l_touchFeatureFactory)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_addDefault_1__hU this (jgetf_TOUCH_ENABLED (deref l_touchFeatureFactory)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_FULL_SCREEN (MainFeatureFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addDefault_1__hU this (jgetf_LOAD_ONDEMAND (MainFeatureFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (Features__uget_commonStrings this)) this (jgetf_INIT (Features__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Features__m_isDefault_1__pO__xFeature i64 i64 -> i64
fn Features__m_isDefault_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    return (jm_contains_1__hO__xFeature (Features__uget_defaultList this) (deref l_gameFeature))
# jsig Features__m_isFeature_1__pO__xFeature i64 i64 -> i64
fn Features__m_isFeature_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    return (jm_contains_1__hO__xFeature (Features__uget_list this) (deref l_gameFeature))
# jsig Features__m_toggle_1__pO__xFeature i64 i64 -> i64
fn Features__m_toggle_1__pO__xFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    if (jt (jm_isFeature_1__hO__xFeature this (deref l_gameFeature)))
        (jm_remove_1__hO__xFeature this (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_add_1__hO__xFeature this (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

