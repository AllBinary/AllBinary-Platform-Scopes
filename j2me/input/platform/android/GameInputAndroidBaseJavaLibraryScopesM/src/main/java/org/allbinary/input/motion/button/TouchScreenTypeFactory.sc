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
# jpackage org.allbinary.input.motion.button
# jclass TouchScreenTypeFactory extends Object
global TouchScreenTypeFactory__sinit = 0:i64
global TouchScreenTypeFactory__sv_instance = 0:i64
# jsig TouchScreenTypeFactory__sget_instance -> i64
fn TouchScreenTypeFactory__sget_instance ()
    returning i64
    (TouchScreenTypeFactory__clinit)
    return (deref TouchScreenTypeFactory__sv_instance)
# jsig TouchScreenTypeFactory__sset_instance i64 -> i64
fn TouchScreenTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchScreenTypeFactory__clinit)
    TouchScreenTypeFactory__sv_instance = v
    return v
# jsig TouchScreenTypeFactory__clinit -> i64
fn TouchScreenTypeFactory__clinit ()
    returning i64
    if ((deref TouchScreenTypeFactory__sinit) != 0:i64)
        return 0:i64
    TouchScreenTypeFactory__sinit = 1:i64
    (Object__clinit)
    TouchScreenTypeFactory__sv_instance = (TouchScreenTypeFactory__new_0)
    return 0:i64
# jsig TouchScreenTypeFactory__initFields i64 -> i64
fn TouchScreenTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchScreenTypeFactory__init_0 i64 -> i64
fn TouchScreenTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TouchScreenTypeFactory__initFields this)
# jsig TouchScreenTypeFactory__new_0 -> i64
fn TouchScreenTypeFactory__new_0 ()
    returning i64
    (TouchScreenTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchScreenTypeFactory) (deref jsize_TouchScreenTypeFactory))
    (TouchScreenTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchScreenTypeFactory__s_getInstance_0 -> i64
fn TouchScreenTypeFactory__s_getInstance_0 ()
    returning i64
    (TouchScreenTypeFactory__clinit)
    return (TouchScreenTypeFactory__sget_instance)
# jsig TouchScreenTypeFactory__m_update_1__pO__xActivity i64 i64 -> i64
fn TouchScreenTypeFactory__m_update_1__pO__xActivity (this p_activity)
    returning i64
    let this = (jI this)
    let p_activity = (jI p_activity)
    local l_activity : i64 = p_activity
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchScreenFactory : i64 = (TouchScreenFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchScreenTypesFactory : i64 = (TouchScreenTypesFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_configuration : i64 = (jm_getConfiguration_0 (jm_getResources_0 (deref l_activity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchScreen : i64 = (jgetf_touchscreen (deref l_configuration))
    if (jt (jb ((deref l_touchScreen) == (Configuration__sget_TOUCHSCREEN_FINGER))))
        (jm_setTouchScreenType_1__hU (deref l_touchScreenFactory) (jgetf_FINGER (deref l_touchScreenTypesFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_isTouch_0 (deref l_touchScreenFactory))))
            (PreLogUtil__s_put_3__hSOS (jr_str "Not Really Exception: This indicates that a touch screen does exist but is not API8 so we will try it") this (jgetf_PROCESS (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setTouch_1__hZ (deref l_touchScreenFactory) 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((deref l_touchScreen) == (Configuration__sget_TOUCHSCREEN_STYLUS))))
            (jm_setTouchScreenType_1__hU (deref l_touchScreenFactory) (jgetf_STYLUS (deref l_touchScreenTypesFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jnot (jm_isTouch_0 (deref l_touchScreenFactory))))
                (PreLogUtil__s_put_3__hSOS (jr_str "Not Really Exception: This indicates that a touch screen does exist but is not API8 so we will try it") this (jgetf_PROCESS (deref l_commonStrings)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_setTouch_1__hZ (deref l_touchScreenFactory) 1:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            if (jt (jb ((deref l_touchScreen) == (Configuration__sget_TOUCHSCREEN_NOTOUCH))))
                (jm_setTouchScreenType_1__hU (deref l_touchScreenFactory) (jgetf_NOTOUCH (deref l_touchScreenTypesFactory)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jb ((deref l_touchScreen) == (Configuration__sget_TOUCHSCREEN_UNDEFINED))))
                    (jm_setTouchScreenType_1__hU (deref l_touchScreenFactory) (jgetf_UNDEFINED (deref l_touchScreenTypesFactory)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return 0:i64

