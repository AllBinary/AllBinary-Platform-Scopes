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
# jclass InputFeatureFactory extends Object
# jfield InputFeatureFactory REMOVE_DUPLICATE_KEY_PRESSES INPUT_MAPPING MULTI_KEY_PRESS SINGLE_KEY_REPEAT_PRESS SINGLE_KEY_PRESS
global InputFeatureFactory__sinit = 0:i64
global InputFeatureFactory__sv_instance = 0:i64
# jsig InputFeatureFactory__sget_instance -> i64
fn InputFeatureFactory__sget_instance ()
    returning i64
    (InputFeatureFactory__clinit)
    return (deref InputFeatureFactory__sv_instance)
# jsig InputFeatureFactory__sset_instance i64 -> i64
fn InputFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputFeatureFactory__clinit)
    InputFeatureFactory__sv_instance = v
    return v
# jsig InputFeatureFactory__clinit -> i64
fn InputFeatureFactory__clinit ()
    returning i64
    if ((deref InputFeatureFactory__sinit) != 0:i64)
        return 0:i64
    InputFeatureFactory__sinit = 1:i64
    (Object__clinit)
    InputFeatureFactory__sv_instance = (InputFeatureFactory__new_0)
    return 0:i64
# jsig InputFeatureFactory__initFields i64 -> i64
fn InputFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputFeatureFactory__uset_REMOVE_DUPLICATE_KEY_PRESSES this (InputFeature__new_1 (jr_str "Remove Duplicate Key Presses")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFeatureFactory__uset_INPUT_MAPPING this (InputFeature__new_1 (jr_str "Input Mapping")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFeatureFactory__uset_MULTI_KEY_PRESS this (InputFeature__new_1 (jr_str "Multi Key Press")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFeatureFactory__uset_SINGLE_KEY_REPEAT_PRESS this (InputFeature__new_1 (jr_str "Single Key Repeat Press")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFeatureFactory__uset_SINGLE_KEY_PRESS this (InputFeature__new_1 (jr_str "Single Key Press")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputFeatureFactory__s_getInstance_0 -> i64
fn InputFeatureFactory__s_getInstance_0 ()
    returning i64
    (InputFeatureFactory__clinit)
    return (InputFeatureFactory__sget_instance)
# jsig InputFeatureFactory__init_0 i64 -> i64
fn InputFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFeatureFactory__initFields this)
    return 0:i64
# jsig InputFeatureFactory__new_0 -> i64
fn InputFeatureFactory__new_0 ()
    returning i64
    (InputFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputFeatureFactory) (deref jsize_InputFeatureFactory))
    (InputFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputFeatureFactory__m_isSingleKeyProcessing_0 i64 -> i64
fn InputFeatureFactory__m_isSingleKeyProcessing_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jm_isFeature_1__hO (deref l_features) (InputFeatureFactory__uget_SINGLE_KEY_REPEAT_PRESS this))) or (jt (jm_isFeature_1__hO (deref l_features) (InputFeatureFactory__uget_SINGLE_KEY_PRESS this))))))
        return 1:i64
    else
        return 0:i64

