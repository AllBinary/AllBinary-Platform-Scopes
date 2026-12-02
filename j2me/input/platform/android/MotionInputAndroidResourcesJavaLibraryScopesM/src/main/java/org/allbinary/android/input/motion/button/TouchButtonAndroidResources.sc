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
# jpackage org.allbinary.android.input.motion.button
# jclass TouchButtonAndroidResources extends Init
global TouchButtonAndroidResources__sinit = 0:i64
# jsig TouchButtonAndroidResources__clinit -> i64
fn TouchButtonAndroidResources__clinit ()
    returning i64
    if ((deref TouchButtonAndroidResources__sinit) != 0:i64)
        return 0:i64
    TouchButtonAndroidResources__sinit = 1:i64
    (Init__clinit)
    return 0:i64
# jsig TouchButtonAndroidResources__initFields i64 -> i64
fn TouchButtonAndroidResources__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchButtonAndroidResources__init_0 i64 -> i64
fn TouchButtonAndroidResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Init__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchButtonAndroidResources__initFields this)
# jsig TouchButtonAndroidResources__new_0 -> i64
fn TouchButtonAndroidResources__new_0 ()
    returning i64
    (TouchButtonAndroidResources__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonAndroidResources) (deref jsize_TouchButtonAndroidResources))
    (TouchButtonAndroidResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonAndroidResources__m_init_0 i64 -> i64
fn TouchButtonAndroidResources__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_androidResources : i64 = (AndroidResources__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_RESOURCE_STRING_ARRAY : i64 = (do (let ja1 = (jr_newArray 9:i64)) (jr_aput ja1 0:i64 (TouchButtonBlankResource__s_getInstance_0)) (jr_aput ja1 1:i64 (TouchButtonGenericActionResource__s_getInstance_0)) (jr_aput ja1 2:i64 (TouchButtonStartResource__s_getInstance_0)) (jr_aput ja1 3:i64 (TouchButtonUpResource__s_getInstance_0)) (jr_aput ja1 4:i64 (TouchButtonDownResource__s_getInstance_0)) (jr_aput ja1 5:i64 (TouchButtonTurnLeftResource__s_getInstance_0)) (jr_aput ja1 6:i64 (TouchButtonTurnRightResource__s_getInstance_0)) (jr_aput ja1 7:i64 (TouchButtonStrafeLeftResource__s_getInstance_0)) (jr_aput ja1 8:i64 (TouchButtonStrafeRightResource__s_getInstance_0)) ja1)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_RESOURCE_ARRAY : i64 = (jr_newArray (jr_alen (deref l_RESOURCE_STRING_ARRAY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_STANDARD_BUTTON_SIZE (CommonButtons__s_getInstance_0)) == 128:i64)))
        (jr_aset (deref l_RESOURCE_ARRAY) 0:i64 (jgetf_touch_button_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 1:i64 (jgetf_touch_button_generic_action_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 2:i64 (jgetf_touch_button_start_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 3:i64 (jgetf_touch_button_up_arrow_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 4:i64 (jgetf_touch_button_down_arrow_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 5:i64 (jgetf_touch_button_turn_left_arrow_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 6:i64 (jgetf_touch_button_turn_right_arrow_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 7:i64 (jgetf_touch_button_strafe_left_arrow_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 8:i64 (jgetf_touch_button_strafe_right_arrow_128_by_128 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isOverScan_0 (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))))
            (jm_addResource_2__hSU (deref l_resourceUtil) (jgetf_HINT (jr_aget (deref l_RESOURCE_STRING_ARRAY) 2:i64)) (Integer__s_valueOf_1__hI (jgetf_ouya_o (jgetf_raw (deref l_androidResources)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jr_aset (deref l_RESOURCE_ARRAY) 0:i64 (jgetf_touch_button_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 1:i64 (jgetf_touch_button_generic_action_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 2:i64 (jgetf_touch_button_start_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 3:i64 (jgetf_touch_button_up_arrow_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 4:i64 (jgetf_touch_button_down_arrow_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 5:i64 (jgetf_touch_button_turn_left_arrow_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 6:i64 (jgetf_touch_button_turn_right_arrow_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 7:i64 (jgetf_touch_button_strafe_left_arrow_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_RESOURCE_ARRAY) 8:i64 (jgetf_touch_button_strafe_right_arrow_64_by_64 (jgetf_raw (deref l_androidResources))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_index : i64 = 0:i64
    local jfirst_N70302 : bool = true
    loop ()
        if (not (deref jfirst_N70302))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70302 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_RESOURCE_ARRAY))))))
            break;
        (jm_addResource_2__hSU (deref l_resourceUtil) (jgetf_RESOURCE (jr_aget (deref l_RESOURCE_STRING_ARRAY) (deref l_index))) (Integer__s_valueOf_1__hI (jr_aget (deref l_RESOURCE_ARRAY) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

