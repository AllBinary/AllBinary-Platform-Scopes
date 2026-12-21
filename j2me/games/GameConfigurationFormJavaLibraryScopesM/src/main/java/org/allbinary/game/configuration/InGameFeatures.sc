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
# jpackage org.allbinary.game.configuration
# jclass InGameFeatures extends Init
global InGameFeatures__sinit = 0:i64
# jsig InGameFeatures__clinit -> i64
fn InGameFeatures__clinit ()
    returning i64
    if ((deref InGameFeatures__sinit) != 0:i64)
        return 0:i64
    InGameFeatures__sinit = 1:i64
    (Init__clinit)
    return 0:i64
# jsig InGameFeatures__initFields i64 -> i64
fn InGameFeatures__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InGameFeatures__init_0 i64 -> i64
fn InGameFeatures__init_0 (this)
    returning i64
    let this = (jI this)
    (Init__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InGameFeatures__initFields this)
# jsig InGameFeatures__new_0 -> i64
fn InGameFeatures__new_0 ()
    returning i64
    (InGameFeatures__clinit)
    local this : i64 = (jnew (deref jcid_InGameFeatures) (deref jsize_InGameFeatures))
    (InGameFeatures__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InGameFeatures__m_init_0 i64 -> i64
fn InGameFeatures__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_LABEL : i64 = (jr_str "Screen Buttons")
    local l_orientationData : i64 = (OrientationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_exclusiveOrientationSensorVector : i64 = (jm_get_1__hO__xAny (jm_get_0 (GameFeatureChoiceGroups__s_getExclusiveInstance_0)) (jgetf_ORIENTATION_SENSOR_INPUT (deref l_orientationData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inGameFeatureChoiceGroups : i64 = (InGameFeatureChoiceGroups__s_getExclusiveInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_exclusiveOrientationSensorVector) != 0:i64)))
        local l_inGameExclusiveOrientationSensorVectorCanBeNull : i64 = (jm_get_1__hO__xAny (jm_get_0 (deref l_inGameFeatureChoiceGroups)) (jgetf_ORIENTATION_SENSOR_INPUT (deref l_orientationData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_inGameExclusiveOrientationSensorVectorCanBeNull) == 0:i64)))
            (jm_addToInGameMenu_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            local l_inGameExclusiveOrientationSensorVector : i64 = (deref l_inGameExclusiveOrientationSensorVectorCanBeNull)
            if (jt (jb ((jm_size_0 (deref l_inGameExclusiveOrientationSensorVector)) == 0:i64)))
                (jm_addToInGameMenu_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jm_isFeature_1__hU (deref l_features) (jgetf_SHOW_SCREEN_BUTTONS (TouchFeatureFactory__s_getInstance_0)))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS (TouchFeatureFactory__s_getInstance_0))))))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_HIDE_SCREEN_BUTTONS (TouchFeatureFactory__s_getInstance_0)))))))
        local l_exclusiveScreenButtonsVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_touchFeatureFactory : i64 = (TouchFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_exclusiveScreenButtonsVector) (jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS (deref l_touchFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_exclusiveScreenButtonsVector) (jgetf_SHOW_SCREEN_BUTTONS (deref l_touchFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (deref l_exclusiveScreenButtonsVector) (jgetf_HIDE_SCREEN_BUTTONS (deref l_touchFeatureFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hSO__xString_BasicArrayList (deref l_inGameFeatureChoiceGroups) (deref l_LABEL) (deref l_exclusiveScreenButtonsVector))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InGameFeatures__m_addToInGameMenu_0 i64 -> i64
fn InGameFeatures__m_addToInGameMenu_0 (this)
    returning i64
    let this = (jI this)
    local l_orientationData : i64 = (OrientationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inGameExclusiveOrientationSensorVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_inGameExclusiveOrientationSensorVector) (jgetf_ORIENTATION_SENSORS (SensorFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (deref l_inGameExclusiveOrientationSensorVector) (jgetf_NO_ORIENTATION (SensorFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hSO__xString_BasicArrayList (InGameFeatureChoiceGroups__s_getExclusiveInstance_0) (jgetf_ORIENTATION_SENSOR_INPUT (deref l_orientationData)) (deref l_inGameExclusiveOrientationSensorVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InGameFeatures__m_isAny_0 i64 -> i64
fn InGameFeatures__m_isAny_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchFeatureFactory : i64 = (TouchFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jm_isFeature_1__hU (deref l_features) (jgetf_SHOW_SCREEN_BUTTONS (deref l_touchFeatureFactory)))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS (deref l_touchFeatureFactory))))))) or (jt (jm_isFeature_1__hU (deref l_features) (jgetf_HIDE_SCREEN_BUTTONS (deref l_touchFeatureFactory)))))))
        return 1:i64
    local l_exclusiveOrientationSensorVector : i64 = (jm_get_1__hO__xAny (jm_get_0 (GameFeatureChoiceGroups__s_getExclusiveInstance_0)) (jgetf_ORIENTATION_SENSOR_INPUT (OrientationData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_exclusiveOrientationSensorVector) != 0:i64)))
        return 1:i64
    return 0:i64

