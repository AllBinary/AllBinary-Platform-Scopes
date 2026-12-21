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
# jpackage org.allbinary.graphics.displayable
# jclass DisplayInfoSingleton extends Object
# jfield DisplayInfoSingleton logUtil commonLabels commonSeps commonStrings ORIENTATION ADJUSTING_FOR_SCALING_IN_PORTRAIT ADJUSTING_FOR_SCALING_IN_LANDSCAPE last lastHalf full top left xOffset yOffset scaleLargestTo WIDTH HEIGHT CUSTOM_WIDTH CUSTOM_HEIGHT scalableListener displayRatio ratio SET_LAST_SIZE_METHOD_NAME FULL_WIDTH FULL_HEIGHT LAST_WIDTH LAST_HEIGHT PORTRAIT LANDSCAPE displayChangeEvent FIRE_METHOD_NAME REASON UPDATE_FROM_ORIENTATION_CHANGE list DISPLAY_INFO FULL LAST LAST_HALF
global DisplayInfoSingleton__sinit = 0:i64
global DisplayInfoSingleton__sv_SINGLETON = 0:i64
# jsig DisplayInfoSingleton__sget_SINGLETON -> i64
fn DisplayInfoSingleton__sget_SINGLETON ()
    returning i64
    (DisplayInfoSingleton__clinit)
    return (deref DisplayInfoSingleton__sv_SINGLETON)
# jsig DisplayInfoSingleton__sset_SINGLETON i64 -> i64
fn DisplayInfoSingleton__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (DisplayInfoSingleton__clinit)
    DisplayInfoSingleton__sv_SINGLETON = v
    return v
# jsig DisplayInfoSingleton__clinit -> i64
fn DisplayInfoSingleton__clinit ()
    returning i64
    if ((deref DisplayInfoSingleton__sinit) != 0:i64)
        return 0:i64
    DisplayInfoSingleton__sinit = 1:i64
    (Object__clinit)
    DisplayInfoSingleton__sv_SINGLETON = (DisplayInfoSingleton__new_0)
    return 0:i64
# jsig DisplayInfoSingleton__initFields i64 -> i64
fn DisplayInfoSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (DisplayInfoSingleton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_commonLabels this (CommonLabels__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_ORIENTATION this (jr_str "ORIENTATION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_ADJUSTING_FOR_SCALING_IN_PORTRAIT this (jr_str "Adjusting for Scaling in portrait display ratio: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_ADJUSTING_FOR_SCALING_IN_LANDSCAPE this (jr_str "Adjusting for Scaling in landscape display ratio: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_last this (jr_newArray 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_lastHalf this (jr_newArray 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_full this (jr_newArray 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_WIDTH this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_HEIGHT this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_CUSTOM_WIDTH this 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_CUSTOM_HEIGHT this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_scalableListener this (BaseScalable__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_ratio this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_SET_LAST_SIZE_METHOD_NAME this (jr_str "setLastSize"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_FULL_WIDTH this (jr_str " FullWidth: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_FULL_HEIGHT this (jr_str " FullHeight: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_LAST_WIDTH this (jr_str "LastWidth: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_LAST_HEIGHT this (jr_str " LastHeight: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_PORTRAIT this (jr_str "Portrait"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_LANDSCAPE this (jr_str "Landscape"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_displayChangeEvent this (DisplayChangeEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_FIRE_METHOD_NAME this (jr_str "fire"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_REASON this (jr_str "reason: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_UPDATE_FROM_ORIENTATION_CHANGE this (jr_str "Updating from Orientation Change "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_DISPLAY_INFO this (jr_str "Display Info: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_FULL this (jr_str "full"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_LAST this (jr_str "last"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_LAST_HALF this (jr_str "lastHalf"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisplayInfoSingleton__s_getInstance_0 -> i64
fn DisplayInfoSingleton__s_getInstance_0 ()
    returning i64
    (DisplayInfoSingleton__clinit)
    return (DisplayInfoSingleton__sget_SINGLETON)
# jsig DisplayInfoSingleton__init_0 i64 -> i64
fn DisplayInfoSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__initFields this)
    local l_size : i64 = (jr_alen (DisplayInfoSingleton__uget_last this))
    local l_index : i64 = 0:i64
    local jfirst_N78942 : bool = true
    loop ()
        if (not (deref jfirst_N78942))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78942 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (DisplayInfoSingleton__uget_last this) (deref l_index) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (deref l_index) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (DisplayInfoSingleton__uget_full this) (deref l_index) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AndroidUtil__s_isAndroid_0))
        (DisplayInfoSingleton__uset_scaleLargestTo this (jd 640.0:f64))
        _;
    else
        (DisplayInfoSingleton__uset_scaleLargestTo this (jd 1080.0:f64))
        _;
    return 0:i64
# jsig DisplayInfoSingleton__new_0 -> i64
fn DisplayInfoSingleton__new_0 ()
    returning i64
    (DisplayInfoSingleton__clinit)
    local this : i64 = (jnew (deref jcid_DisplayInfoSingleton) (deref jsize_DisplayInfoSingleton))
    (DisplayInfoSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DisplayInfoSingleton__m_getLastHalf_0 i64 -> i64
fn DisplayInfoSingleton__m_getLastHalf_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_lastHalf this)
# jsig DisplayInfoSingleton__m_getLast_0 i64 -> i64
fn DisplayInfoSingleton__m_getLast_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_last this)
# jsig DisplayInfoSingleton__m_getFull_0 i64 -> i64
fn DisplayInfoSingleton__m_getFull_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_full this)
# jsig DisplayInfoSingleton__m_getScaleLargestTo_0 i64 -> i64
fn DisplayInfoSingleton__m_getScaleLargestTo_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_scaleLargestTo this)
# jsig DisplayInfoSingleton__m_setScaleLargestTo_1__pI i64 i64 -> i64
fn DisplayInfoSingleton__m_setScaleLargestTo_1__pI (this p_scaleLargestTo)
    returning i64
    let this = (jI this)
    let p_scaleLargestTo = (jI p_scaleLargestTo)
    local l_scaleLargestTo : i64 = p_scaleLargestTo
    (DisplayInfoSingleton__uset_scaleLargestTo this (jd2f (jl2d (deref l_scaleLargestTo))))
    return 0:i64
# jsig DisplayInfoSingleton__m_setLastSize_3__pIIS i64 i64 i64 i64 -> i64
fn DisplayInfoSingleton__m_setLastSize_3__pIIS (this p_aLastWidth p_aLastHeight p_reason)
    returning i64
    let this = (jI this)
    let p_aLastWidth = (jI p_aLastWidth)
    let p_aLastHeight = (jI p_aLastHeight)
    let p_reason = (jI p_reason)
    local l_aLastWidth : i64 = p_aLastWidth
    local l_aLastHeight : i64 = p_aLastHeight
    local l_reason : i64 = p_reason
    if (jt (jb ((jt (jb ((jr_aget (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_WIDTH this)) != (deref l_aLastWidth)))) or (jt (jb ((jr_aget (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_HEIGHT this)) != (deref l_aLastHeight)))))))
        (jm_setLastSizeForce_3__hIIS this (deref l_aLastWidth) (deref l_aLastHeight) (deref l_reason))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DisplayInfoSingleton__m_setLastSizeForce_3__pIIS i64 i64 i64 i64 -> i64
fn DisplayInfoSingleton__m_setLastSizeForce_3__pIIS (this p_aLastWidth p_aLastHeight p_reason)
    returning i64
    let this = (jI this)
    let p_aLastWidth = (jI p_aLastWidth)
    let p_aLastHeight = (jI p_aLastHeight)
    let p_reason = (jI p_reason)
    local l_aLastWidth : i64 = p_aLastWidth
    local l_aLastHeight : i64 = p_aLastHeight
    local l_reason : i64 = p_reason
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (deref l_reason))) this (DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aFullWidth : i64 = (deref l_aLastWidth)
    local l_aFullHeight : i64 = (deref l_aLastHeight)
    (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_FULL_WIDTH this)) (deref l_aFullWidth)) (DisplayInfoSingleton__uget_FULL_HEIGHT this)) (deref l_aFullHeight)) (jm_toString_0 this))) this (DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isOverScan_0 (deref l_operatingSystemInterface)))
        l_aLastWidth = (jidiv (ji ((deref l_aLastWidth) * (jm_getOverScanXPercent_0 (deref l_operatingSystemInterface)))) 100:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_aLastHeight = (jidiv (ji ((deref l_aLastHeight) * (jm_getOverScanYPercent_0 (deref l_operatingSystemInterface)))) 100:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isScalable_0 (deref l_operatingSystemInterface)))
        if (jt (jm_isPortraitWH_2__hII this (deref l_aLastWidth) (deref l_aLastHeight)))
            if (jt (jb ((jf (jd2f (jl2d (deref l_aLastHeight)))) > (jf (DisplayInfoSingleton__uget_scaleLargestTo this)))))
                (DisplayInfoSingleton__uset_displayRatio this (jd2f (jd ((jf (DisplayInfoSingleton__uget_scaleLargestTo this)) / (jf (jd2f (jl2d (deref l_aLastHeight))))))))
                (DisplayInfoSingleton__uset_ratio this (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastHeight)))) / (jf (DisplayInfoSingleton__uget_scaleLargestTo this))))))
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_PORTRAIT this)) (DisplayInfoSingleton__uget_displayRatio this))) this (DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_aLastWidth = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastWidth)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                l_aLastHeight = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastHeight)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (DisplayInfoSingleton__uset_ratio this (jd 1.0:f64))
                (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            if (jt (jb ((jf (jd2f (jl2d (deref l_aLastWidth)))) > (jf (DisplayInfoSingleton__uget_scaleLargestTo this)))))
                (DisplayInfoSingleton__uset_displayRatio this (jd2f (jd ((jf (DisplayInfoSingleton__uget_scaleLargestTo this)) / (jf (jd2f (jl2d (deref l_aLastWidth))))))))
                (DisplayInfoSingleton__uset_ratio this (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastWidth)))) / (jf (DisplayInfoSingleton__uget_scaleLargestTo this))))))
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_LANDSCAPE this)) (DisplayInfoSingleton__uget_displayRatio this))) this (DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_aLastWidth = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastWidth)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                l_aLastHeight = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastHeight)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (DisplayInfoSingleton__uset_ratio this (jd 1.0:f64))
                (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_LAST_WIDTH this)) (deref l_aLastWidth)) (DisplayInfoSingleton__uget_LAST_HEIGHT this)) (deref l_aLastHeight))) this (DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_xOffset this (ji ((deref l_aFullWidth) - (deref l_aLastWidth))))
    (DisplayInfoSingleton__uset_yOffset this (ji ((deref l_aFullHeight) - (deref l_aLastHeight))))
    (DisplayInfoSingleton__uset_left this (jm_getLeft_1__hI (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_xOffset this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInfoSingleton__uset_top this (jm_getTop_1__hI (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_yOffset this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_WIDTH this) (deref l_aFullWidth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_HEIGHT this) (deref l_aFullHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this) (deref l_aLastWidth))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_WIDTH this) (jishr (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this) (deref l_aLastHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_HEIGHT this) (jishr (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCustom_3__hIID (SWTJOGLProcessor__s_getInstance_0) (deref l_aLastWidth) (deref l_aLastHeight) (DisplayInfoSingleton__uget_ratio this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS this (DisplayInfoSingleton__uget_SET_LAST_SIZE_METHOD_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisplayInfoSingleton__m_isPortraitWH_2__pII i64 i64 i64 -> i64
fn DisplayInfoSingleton__m_isPortraitWH_2__pII (this p_lastWidth p_lastHeight)
    returning i64
    let this = (jI this)
    let p_lastWidth = (jI p_lastWidth)
    let p_lastHeight = (jI p_lastHeight)
    local l_lastWidth : i64 = p_lastWidth
    local l_lastHeight : i64 = p_lastHeight
    if (jt (jb ((deref l_lastHeight) > (deref l_lastWidth))))
        return 1:i64
    else
        return 0:i64
# jsig DisplayInfoSingleton__m_isPortrait_0 i64 -> i64
fn DisplayInfoSingleton__m_isPortrait_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isPortraitWH_2__hII this (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this)) (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this)))
# jsig DisplayInfoSingleton__m_add_1__pS i64 i64 -> i64
fn DisplayInfoSingleton__m_add_1__pS (this p_reason)
    returning i64
    let this = (jI this)
    let p_reason = (jI p_reason)
    local l_reason : i64 = p_reason
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_REASON this)) (deref l_reason))) this (DisplayInfoSingleton__uget_FIRE_METHOD_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hOOS (DisplayInfoSingleton__uget_logUtil this) (jm_toStringAppend_1__hO__xStringMaker this (deref l_stringMaker)) this (DisplayInfoSingleton__uget_FIRE_METHOD_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (DisplayInfoSingleton__uget_list this) (deref l_reason))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisplayInfoSingleton__m_process_0 i64 -> i64
fn DisplayInfoSingleton__m_process_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_size_0 (DisplayInfoSingleton__uget_list this)) > 0:i64)))
            (jm_processForced_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_clear_0 (DisplayInfoSingleton__uget_list this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (DisplayInfoSingleton__uget_commonStrings this)) this (DisplayInfoSingleton__uget_FIRE_METHOD_NAME this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisplayInfoSingleton__m_processForced_0 i64 -> i64
fn DisplayInfoSingleton__m_processForced_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_swtJOGLProcessor : i64 = (SWTJOGLProcessor__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (deref l_swtJOGLProcessor))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO (DisplayChangeEventHandler__s_getInstance_0) (DisplayInfoSingleton__uget_displayChangeEvent this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO (LastDisplayChangeEventHandler__s_getInstance_0) (DisplayInfoSingleton__uget_displayChangeEvent this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onSurfaceChanged_0 (deref l_swtJOGLProcessor))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (DisplayInfoSingleton__uget_commonStrings this)) this (DisplayInfoSingleton__uget_FIRE_METHOD_NAME this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisplayInfoSingleton__m_update_2__pOS__xDisplayable_String i64 i64 i64 -> i64
fn DisplayInfoSingleton__m_update_2__pOS__xDisplayable_String (this p_displayable p_reason)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    let p_reason = (jI p_reason)
    local l_displayable : i64 = p_displayable
    local l_reason : i64 = p_reason
    local l_aLastWidth : i64 = (jm_getWidth_0 (deref l_displayable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aLastHeight : i64 = (jm_getHeight_0 (deref l_displayable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aFullWidth : i64 = (deref l_aLastWidth)
    local l_aFullHeight : i64 = (deref l_aLastHeight)
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (deref l_reason)) (DisplayInfoSingleton__uget_LAST_WIDTH this)) (deref l_aLastWidth)) (DisplayInfoSingleton__uget_LAST_HEIGHT this)) (deref l_aLastHeight)) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this))) (jm_toString_0 this))) this (jgetf_UPDATE (DisplayInfoSingleton__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_aLastWidth) > 0:i64))) and (jt (jb ((deref l_aLastHeight) > 0:i64))))))
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jnot (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (deref l_openGLFeatureFactory))))) or (jt (jb ((jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this)) != (deref l_aLastWidth))))))) or (jt (jb ((jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this)) != (deref l_aLastHeight)))))))
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_UPDATE_FROM_ORIENTATION_CHANGE this))) this (jgetf_UPDATE (DisplayInfoSingleton__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_isOverScan_0 (deref l_operatingSystemInterface)))
                l_aLastWidth = (jidiv (ji ((deref l_aLastWidth) * (jm_getOverScanXPercent_0 (deref l_operatingSystemInterface)))) 100:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_aLastHeight = (jidiv (ji ((deref l_aLastHeight) * (jm_getOverScanYPercent_0 (deref l_operatingSystemInterface)))) 100:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if (jt (jm_isScalable_0 (deref l_operatingSystemInterface)))
                if (jt (jm_isPortraitWH_2__hII this (deref l_aLastWidth) (deref l_aLastHeight)))
                    if (jt (jb ((jf (jd2f (jl2d (deref l_aLastHeight)))) > (jf (DisplayInfoSingleton__uget_scaleLargestTo this)))))
                        (DisplayInfoSingleton__uset_displayRatio this (jd2f (jd ((jf (DisplayInfoSingleton__uget_scaleLargestTo this)) / (jf (jd2f (jl2d (deref l_aLastHeight))))))))
                        (DisplayInfoSingleton__uset_ratio this (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastHeight)))) / (jf (DisplayInfoSingleton__uget_scaleLargestTo this))))))
                        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_PORTRAIT this)) (DisplayInfoSingleton__uget_displayRatio this))) this (jgetf_UPDATE (DisplayInfoSingleton__uget_commonStrings this)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        l_aLastWidth = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastWidth)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                        l_aLastHeight = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastHeight)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                        (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        (DisplayInfoSingleton__uset_ratio this (jd 1.0:f64))
                        (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                else
                    if (jt (jb ((jf (jd2f (jl2d (deref l_aLastWidth)))) > (jf (DisplayInfoSingleton__uget_scaleLargestTo this)))))
                        (DisplayInfoSingleton__uset_displayRatio this (jd2f (jd ((jf (DisplayInfoSingleton__uget_scaleLargestTo this)) / (jf (jd2f (jl2d (deref l_aLastWidth))))))))
                        (DisplayInfoSingleton__uset_ratio this (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastWidth)))) / (jf (DisplayInfoSingleton__uget_scaleLargestTo this))))))
                        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_ADJUSTING_FOR_SCALING_IN_LANDSCAPE this)) (DisplayInfoSingleton__uget_displayRatio this))) this (jgetf_UPDATE (DisplayInfoSingleton__uget_commonStrings this)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        l_aLastWidth = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastWidth)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                        l_aLastHeight = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_aLastHeight)))) * (jf (DisplayInfoSingleton__uget_displayRatio this))))))
                        (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    else
                        (DisplayInfoSingleton__uset_ratio this (jd 1.0:f64))
                        (jm_scale_1__hD (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_ratio this))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                _;
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (DisplayInfoSingleton__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (DisplayInfoSingleton__uget_UPDATE_FROM_ORIENTATION_CHANGE this)) (DisplayInfoSingleton__uget_LAST_WIDTH this)) (deref l_aLastWidth)) (DisplayInfoSingleton__uget_LAST_HEIGHT this)) (deref l_aLastHeight))) this (jgetf_UPDATE (DisplayInfoSingleton__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (DisplayInfoSingleton__uset_xOffset this (ji ((deref l_aFullWidth) - (deref l_aLastWidth))))
            (DisplayInfoSingleton__uset_yOffset this (ji ((deref l_aFullHeight) - (deref l_aLastHeight))))
            (DisplayInfoSingleton__uset_left this (jm_getLeft_1__hI (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_xOffset this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (DisplayInfoSingleton__uset_top this (jm_getTop_1__hI (DisplayInfoSingleton__uget_scalableListener this) (DisplayInfoSingleton__uget_yOffset this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_WIDTH this) (deref l_aFullWidth))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_HEIGHT this) (deref l_aFullHeight))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this) (deref l_aLastWidth))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_WIDTH this) (jishr (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this)) 1:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this) (deref l_aLastHeight))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_HEIGHT this) (jishr (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this)) 1:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setCustom_3__hIID (SWTJOGLProcessor__s_getInstance_0) (deref l_aLastWidth) (deref l_aLastHeight) (DisplayInfoSingleton__uget_ratio this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hS this (jgetf_UPDATE (DisplayInfoSingleton__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig DisplayInfoSingleton__m_toString_0 i64 -> i64
fn DisplayInfoSingleton__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toStringAppend_1__hO__xStringMaker this (deref l_stringBuffer))
# jsig DisplayInfoSingleton__m_toStringAppend_1__pO__xStringMaker i64 i64 -> i64
fn DisplayInfoSingleton__m_toStringAppend_1__pO__xStringMaker (this p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_stringBuffer : i64 = p_stringBuffer
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_DISPLAY_INFO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_FULL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (DisplayInfoSingleton__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_WIDTH this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_FULL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (DisplayInfoSingleton__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (DisplayInfoSingleton__uget_full this) (DisplayInfoSingleton__uget_HEIGHT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_LAST this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (DisplayInfoSingleton__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_LAST this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (DisplayInfoSingleton__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_LAST_HALF this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (DisplayInfoSingleton__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_WIDTH this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DisplayInfoSingleton__uget_LAST_HALF this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (DisplayInfoSingleton__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_HEIGHT this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (DisplayInfoSingleton__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (do (if (jt (jm_isPortrait_0 this)) (DisplayInfoSingleton__uget_PORTRAIT this)) (else (DisplayInfoSingleton__uget_LANDSCAPE this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig DisplayInfoSingleton__m_getTop_0 i64 -> i64
fn DisplayInfoSingleton__m_getTop_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_top this)
# jsig DisplayInfoSingleton__m_getLeft_0 i64 -> i64
fn DisplayInfoSingleton__m_getLeft_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_left this)
# jsig DisplayInfoSingleton__m_getLastWidth_0 i64 -> i64
fn DisplayInfoSingleton__m_getLastWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this))
# jsig DisplayInfoSingleton__m_getLastHeight_0 i64 -> i64
fn DisplayInfoSingleton__m_getLastHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this))
# jsig DisplayInfoSingleton__m_getLastHalfWidth_0 i64 -> i64
fn DisplayInfoSingleton__m_getLastHalfWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_WIDTH this))
# jsig DisplayInfoSingleton__m_getLastHalfHeight_0 i64 -> i64
fn DisplayInfoSingleton__m_getLastHalfHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_HEIGHT this))
# jsig DisplayInfoSingleton__m_getCustomLastWidth_0 i64 -> i64
fn DisplayInfoSingleton__m_getCustomLastWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_CUSTOM_WIDTH this))
# jsig DisplayInfoSingleton__m_getCustomLastHeight_0 i64 -> i64
fn DisplayInfoSingleton__m_getCustomLastHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_CUSTOM_HEIGHT this))
# jsig DisplayInfoSingleton__m_getRawLastWidth_0 i64 -> i64
fn DisplayInfoSingleton__m_getRawLastWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_WIDTH this))
# jsig DisplayInfoSingleton__m_getRawLastHeight_0 i64 -> i64
fn DisplayInfoSingleton__m_getRawLastHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_HEIGHT this))
# jsig DisplayInfoSingleton__m_setCustom_2__pII i64 i64 i64 -> i64
fn DisplayInfoSingleton__m_setCustom_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (jr_aset (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_CUSTOM_WIDTH this) (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_CUSTOM_WIDTH this) (jishr (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_CUSTOM_WIDTH this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_CUSTOM_HEIGHT this) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (DisplayInfoSingleton__uget_lastHalf this) (DisplayInfoSingleton__uget_CUSTOM_HEIGHT this) (jishr (jr_aget (DisplayInfoSingleton__uget_last this) (DisplayInfoSingleton__uget_CUSTOM_HEIGHT this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DisplayInfoSingleton__m_setScalableListener_1__pO__xBaseScalable i64 i64 -> i64
fn DisplayInfoSingleton__m_setScalableListener_1__pO__xBaseScalable (this p_scalableListener)
    returning i64
    let this = (jI this)
    let p_scalableListener = (jI p_scalableListener)
    local l_scalableListener : i64 = p_scalableListener
    (DisplayInfoSingleton__uset_scalableListener this (deref l_scalableListener))
    return 0:i64
# jsig DisplayInfoSingleton__m_getScalableListener_0 i64 -> i64
fn DisplayInfoSingleton__m_getScalableListener_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_scalableListener this)
# jsig DisplayInfoSingleton__m_getRatio_0 i64 -> i64
fn DisplayInfoSingleton__m_getRatio_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_ratio this)
# jsig DisplayInfoSingleton__m_getDisplayRatio_0 i64 -> i64
fn DisplayInfoSingleton__m_getDisplayRatio_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_displayRatio this)
# jsig DisplayInfoSingleton__m_setOffset_2__pII i64 i64 i64 -> i64
fn DisplayInfoSingleton__m_setOffset_2__pII (this p_left p_top)
    returning i64
    let this = (jI this)
    let p_left = (jI p_left)
    let p_top = (jI p_top)
    local l_left : i64 = p_left
    local l_top : i64 = p_top
    (DisplayInfoSingleton__uset_left this (deref l_left))
    return 0:i64
# jsig DisplayInfoSingleton__m_getxOffset_0 i64 -> i64
fn DisplayInfoSingleton__m_getxOffset_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_xOffset this)
# jsig DisplayInfoSingleton__m_getyOffset_0 i64 -> i64
fn DisplayInfoSingleton__m_getyOffset_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInfoSingleton__uget_yOffset this)

