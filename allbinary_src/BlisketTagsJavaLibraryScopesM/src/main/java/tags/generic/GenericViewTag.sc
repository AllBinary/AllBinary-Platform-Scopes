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
# jpackage tags.generic
# jclass GenericViewTag extends TransformTag
# jfield GenericViewTag logUtil output file
global GenericViewTag__sinit = 0:i64
# jsig GenericViewTag__clinit -> i64
fn GenericViewTag__clinit ()
    returning i64
    if ((deref GenericViewTag__sinit) != 0:i64)
        return 0:i64
    GenericViewTag__sinit = 1:i64
    (TransformTag__clinit)
    return 0:i64
# jsig GenericViewTag__initFields i64 -> i64
fn GenericViewTag__initFields (this)
    returning i64
    let this = (jI this)
    (GenericViewTag__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericViewTag__init_0 i64 -> i64
fn GenericViewTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericViewTag__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_JSPTAG (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (GenericViewTag__uget_logUtil this) (jgetf_START (GenericViewTag__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GenericViewTag__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericViewTag__new_0 -> i64
fn GenericViewTag__new_0 ()
    returning i64
    (GenericViewTag__clinit)
    local this : i64 = (jnew (deref jcid_GenericViewTag) (deref jsize_GenericViewTag))
    (GenericViewTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericViewTag__m_setOutput_1__pS i64 i64 -> i64
fn GenericViewTag__m_setOutput_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (GenericViewTag__uset_output this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_NAME (InputOutputTypeData__s_getInstance_0)) (GenericViewTag__uget_output this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericViewTag__m_setFile_1__pS i64 i64 -> i64
fn GenericViewTag__m_setFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (GenericViewTag__uset_file this (deref l_value))
    (jm_put_2__hSS (jm_getPropertiesHashMap_0 this) (jgetf_FILE (InputOutputTypeData__s_getInstance_0)) (GenericViewTag__uget_file this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

