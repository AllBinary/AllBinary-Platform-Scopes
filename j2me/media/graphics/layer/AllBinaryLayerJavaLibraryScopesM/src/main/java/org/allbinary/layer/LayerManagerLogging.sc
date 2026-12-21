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
# jpackage org.allbinary.layer
# jclass LayerManagerLogging extends LayerManagerLoggingBase
# jfield LayerManagerLogging logUtil stringBuilder APPEND APPEND_ _AT_ ATTEMPT_REMOVE_ REMOVE_ REMOVE DID_NOT_REMOVE CLEAR
global LayerManagerLogging__sinit = 0:i64
global LayerManagerLogging__sv_instance = 0:i64
# jsig LayerManagerLogging__sget_instance -> i64
fn LayerManagerLogging__sget_instance ()
    returning i64
    (LayerManagerLogging__clinit)
    return (deref LayerManagerLogging__sv_instance)
# jsig LayerManagerLogging__sset_instance i64 -> i64
fn LayerManagerLogging__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerManagerLogging__clinit)
    LayerManagerLogging__sv_instance = v
    return v
global LayerManagerLogging__sv_removeFailed = 0:i64
# jsig LayerManagerLogging__sget_removeFailed -> i64
fn LayerManagerLogging__sget_removeFailed ()
    returning i64
    (LayerManagerLogging__clinit)
    return (deref LayerManagerLogging__sv_removeFailed)
# jsig LayerManagerLogging__sset_removeFailed i64 -> i64
fn LayerManagerLogging__sset_removeFailed (v)
    returning i64
    let v = (jI v)
    (LayerManagerLogging__clinit)
    LayerManagerLogging__sv_removeFailed = v
    return v
# jsig LayerManagerLogging__clinit -> i64
fn LayerManagerLogging__clinit ()
    returning i64
    if ((deref LayerManagerLogging__sinit) != 0:i64)
        return 0:i64
    LayerManagerLogging__sinit = 1:i64
    (LayerManagerLoggingBase__clinit)
    LayerManagerLogging__sv_instance = (LayerManagerLogging__new_0)
    LayerManagerLogging__sv_removeFailed = 0:i64
    return 0:i64
# jsig LayerManagerLogging__initFields i64 -> i64
fn LayerManagerLogging__initFields (this)
    returning i64
    let this = (jI this)
    (LayerManagerLogging__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_stringBuilder this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_APPEND this (jr_str "append"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_APPEND_ this (jr_str " append: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset__AT_ this (jr_str " at: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_ATTEMPT_REMOVE_ this (jr_str " Remove Attempt: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_REMOVE_ this (jr_str " Remove: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_REMOVE this (jr_str "remove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_DID_NOT_REMOVE this (jr_str " Did not remove: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerLogging__uset_CLEAR this (jr_str " Clear List"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerLogging__init_0 i64 -> i64
fn LayerManagerLogging__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerManagerLoggingBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerManagerLogging__initFields this)
# jsig LayerManagerLogging__new_0 -> i64
fn LayerManagerLogging__new_0 ()
    returning i64
    (LayerManagerLogging__clinit)
    local this : i64 = (jnew (deref jcid_LayerManagerLogging) (deref jsize_LayerManagerLogging))
    (LayerManagerLogging__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManagerLogging__s_getInstance_0 -> i64
fn LayerManagerLogging__s_getInstance_0 ()
    returning i64
    (LayerManagerLogging__clinit)
    return (LayerManagerLogging__sget_instance)
# jsig LayerManagerLogging__m_append_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManagerLogging__m_append_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_APPEND_ this)) (jm_getName_0 (deref l_layerInterface)))) this (LayerManagerLogging__uget_APPEND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerLogging__m_appendAt_2__pOI__xAllBinaryLayer_int i64 i64 i64 -> i64
fn LayerManagerLogging__m_appendAt_2__pOI__xAllBinaryLayer_int (this p_layerInterface p_index)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_index = (jI p_index)
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = p_index
    (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_APPEND_ this)) (jm_getName_0 (deref l_layerInterface))) (LayerManagerLogging__uget__AT_ this)) (deref l_index))) this (LayerManagerLogging__uget_APPEND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerLogging__m_remove_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManagerLogging__m_remove_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jb ((deref l_layerInterface) == 0:i64)))
        (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_ATTEMPT_REMOVE_ this)) (jm_toString_1__hO__xAllBinaryLayer (StringUtil__s_getInstance_0) (deref l_layerInterface)))) this (LayerManagerLogging__uget_REMOVE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_ATTEMPT_REMOVE_ this)) (jm_getName_0 (deref l_layerInterface)))) this (LayerManagerLogging__uget_REMOVE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LayerManagerLogging__m_removeResult_3__pOOZ__xLayerManager_AllBinaryLayer_boolean i64 i64 i64 i64 -> i64
fn LayerManagerLogging__m_removeResult_3__pOOZ__xLayerManager_AllBinaryLayer_boolean (this p_layerManager p_layerInterface p_result)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_result = (jI p_result)
    local l_layerManager : i64 = p_layerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_result : i64 = p_result
    if (jt (jb ((deref l_layerInterface) == 0:i64)))
        (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_REMOVE_ this)) (jm_toString_1__hO__xAllBinaryLayer (StringUtil__s_getInstance_0) (deref l_layerInterface)))) this (LayerManagerLogging__uget_REMOVE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (deref l_result))
            if (jt (LayerManagerLogging__sget_removeFailed))
                (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_REMOVE_ this)) (jm_getName_0 (deref l_layerInterface)))) this (LayerManagerLogging__uget_REMOVE this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_DID_NOT_REMOVE this)) (jm_getName_0 (deref l_layerInterface)))) this (LayerManagerLogging__uget_REMOVE this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (LayerManagerLogging__sset_removeFailed 1:i64)
            _;
        _;
    return 0:i64
# jsig LayerManagerLogging__m_log_1__pO__xLayerManager i64 i64 -> i64
fn LayerManagerLogging__m_log_1__pO__xLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_getSize_0 (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (LayerManagerLogging__uget_stringBuilder this) (Integer__s_toHexString_1__hI (jm_hashCode_1__hO__xLayerManager (TsUtil__s_getInstance_0) (deref l_layerManager)))) (jgetf_COLON_SEP (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (deref l_size)) (jgetf_COLON_SEP (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryLayer : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72952 : bool = true
    loop ()
        if (not (deref jfirst_N72952))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72952 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_allBinaryLayer = (jm_getLayerAt_1__hI (deref l_layerManager) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (jm_append_1__hS (LayerManagerLogging__uget_stringBuilder this) (jm_getName_0 (deref l_allBinaryLayer))) (jgetf_COMMA (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (LayerManagerLogging__uget_stringBuilder this)) this (LayerManagerLogging__uget_REMOVE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerLogging__m_clear_0 i64 -> i64
fn LayerManagerLogging__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_delete_2__hII (LayerManagerLogging__uget_stringBuilder this) 0:i64 (jm_length_0 (LayerManagerLogging__uget_stringBuilder this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (LayerManagerLogging__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (LayerManagerLogging__uget_stringBuilder this) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this)) (LayerManagerLogging__uget_CLEAR this))) this (LayerManagerLogging__uget_CLEAR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

