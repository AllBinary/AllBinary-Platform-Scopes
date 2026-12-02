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
# jpackage org.allbinary.logic.system.os
# jclass GenericOperatingSystem extends Object implements OperatingSystemInterface
# jfield GenericOperatingSystem osName osArch osVersion characterSet scalable
global GenericOperatingSystem__sinit = 0:i64
# jsig GenericOperatingSystem__clinit -> i64
fn GenericOperatingSystem__clinit ()
    returning i64
    if ((deref GenericOperatingSystem__sinit) != 0:i64)
        return 0:i64
    GenericOperatingSystem__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GenericOperatingSystem__initFields i64 -> i64
fn GenericOperatingSystem__initFields (this)
    returning i64
    let this = (jI this)
    (GenericOperatingSystem__uset_characterSet this (CharacterSet__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericOperatingSystem__uset_scalable this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericOperatingSystem__init_0 i64 -> i64
fn GenericOperatingSystem__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericOperatingSystem__initFields this)
    local l_systemProperties : i64 = (SystemProperties__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_EMPTY_STRING : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getName_0 (deref l_systemProperties))))
        (GenericOperatingSystem__uset_osName this (deref l_EMPTY_STRING))
        _;
    else
        (GenericOperatingSystem__uset_osName this (jm_getName_0 (deref l_systemProperties)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isEmpty_1__hU (deref l_stringValidationUtil) (jm_getArch_0 (deref l_systemProperties))))
        (GenericOperatingSystem__uset_osArch this (deref l_EMPTY_STRING))
        _;
    else
        (GenericOperatingSystem__uset_osArch this (jm_getArch_0 (deref l_systemProperties)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isEmpty_1__hU (deref l_stringValidationUtil) (jm_getVersion_0 (deref l_systemProperties))))
        (GenericOperatingSystem__uset_osVersion this (deref l_EMPTY_STRING))
        _;
    else
        (GenericOperatingSystem__uset_osVersion this (jm_getVersion_0 (deref l_systemProperties)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GenericOperatingSystem__new_0 -> i64
fn GenericOperatingSystem__new_0 ()
    returning i64
    (GenericOperatingSystem__clinit)
    local this : i64 = (jnew (deref jcid_GenericOperatingSystem) (deref jsize_GenericOperatingSystem))
    (GenericOperatingSystem__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericOperatingSystem__m_getName_0 i64 -> i64
fn GenericOperatingSystem__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GenericOperatingSystem__uget_osName this)
# jsig GenericOperatingSystem__m_getVersion_0 i64 -> i64
fn GenericOperatingSystem__m_getVersion_0 (this)
    returning i64
    let this = (jI this)
    return (GenericOperatingSystem__uget_osVersion this)
# jsig GenericOperatingSystem__m_getArch_0 i64 -> i64
fn GenericOperatingSystem__m_getArch_0 (this)
    returning i64
    let this = (jI this)
    return (GenericOperatingSystem__uget_osArch this)
# jsig GenericOperatingSystem__m_getCharacterSet_0 i64 -> i64
fn GenericOperatingSystem__m_getCharacterSet_0 (this)
    returning i64
    let this = (jI this)
    return (GenericOperatingSystem__uget_characterSet this)
# jsig GenericOperatingSystem__m_isOverScan_0 i64 -> i64
fn GenericOperatingSystem__m_isOverScan_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericOperatingSystem__m_getOverScanXPercent_0 i64 -> i64
fn GenericOperatingSystem__m_getOverScanXPercent_0 (this)
    returning i64
    let this = (jI this)
    return 100:i64
# jsig GenericOperatingSystem__m_getOverScanYPercent_0 i64 -> i64
fn GenericOperatingSystem__m_getOverScanYPercent_0 (this)
    returning i64
    let this = (jI this)
    return 100:i64
# jsig GenericOperatingSystem__m_isScalable_0 i64 -> i64
fn GenericOperatingSystem__m_isScalable_0 (this)
    returning i64
    let this = (jI this)
    return (GenericOperatingSystem__uget_scalable this)
# jsig GenericOperatingSystem__m_isAutoHide_0 i64 -> i64
fn GenericOperatingSystem__m_isAutoHide_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericOperatingSystem__m_toString_0 i64 -> i64
fn GenericOperatingSystem__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_NEW_LINE : i64 = (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_osBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jr_str "Operating System Info: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (deref l_NEW_LINE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_osBuffer) (jr_strOf (jm_getArch_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (deref l_NEW_LINE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_osBuffer) (jr_strOf (jm_getVersion_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (deref l_NEW_LINE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getCharacterSet_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_osBuffer) (deref l_NEW_LINE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_osBuffer))

