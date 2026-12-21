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
# jpackage org.allbinary.business.init
# jclass InitInfo extends Object
# jfield InitInfo TESTING MAINPATH TESTHTMLPATH testing mainPath testHtmlPath hasRead
global InitInfo__sinit = 0:i64
global InitInfo__sv_instance = 0:i64
# jsig InitInfo__sget_instance -> i64
fn InitInfo__sget_instance ()
    returning i64
    (InitInfo__clinit)
    return (deref InitInfo__sv_instance)
# jsig InitInfo__sset_instance i64 -> i64
fn InitInfo__sset_instance (v)
    returning i64
    let v = (jI v)
    (InitInfo__clinit)
    InitInfo__sv_instance = v
    return v
# jsig InitInfo__clinit -> i64
fn InitInfo__clinit ()
    returning i64
    if ((deref InitInfo__sinit) != 0:i64)
        return 0:i64
    InitInfo__sinit = 1:i64
    (Object__clinit)
    InitInfo__sv_instance = (InitInfo__new_0)
    return 0:i64
# jsig InitInfo__initFields i64 -> i64
fn InitInfo__initFields (this)
    returning i64
    let this = (jI this)
    (InitInfo__uset_TESTING this (jr_str "TESTING"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__uset_MAINPATH this (jr_str "MAINPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__uset_TESTHTMLPATH this (jr_str "TESTHTMLPATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__uset_testing this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__uset_mainPath this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__uset_testHtmlPath this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__uset_hasRead this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo__s_getInstance_0 -> i64
fn InitInfo__s_getInstance_0 ()
    returning i64
    (InitInfo__clinit)
    return (InitInfo__sget_instance)
# jsig InitInfo__init_0 i64 -> i64
fn InitInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfo__initFields this)
    return 0:i64
# jsig InitInfo__new_0 -> i64
fn InitInfo__new_0 ()
    returning i64
    (InitInfo__clinit)
    local this : i64 = (jnew (deref jcid_InitInfo) (deref jsize_InitInfo))
    (InitInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitInfo__m_set_0 i64 -> i64
fn InitInfo__m_set_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_initInfoEntity : i64 = (InitInfoEntity__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_put_3__hSSS (jr_str "created entity") (jr_str "InitInfo") (jr_str "set()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_is_0 (deref l_initInfoEntity))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_put_3__hSSS (jr_str "adding") (jr_str "InitInfo") (jr_str "set()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_add_0 (deref l_initInfoEntity))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_put_3__hSSS (jr_str "update") (jr_str "InitInfo") (jr_str "set()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_update_0 (deref l_initInfoEntity))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (InitInfo__uset_hasRead this 0:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_str "error") (jr_str "InitInfo") (jr_str "set()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo__m_set_1__pO__xHashMap i64 i64 -> i64
fn InitInfo__m_set_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    loop ()
        (InitInfo__uset_testing this (jm_get_1__hS (deref l_hashMap) (InitInfo__uget_TESTING this)))
        if ((deref jexc) != 0:i64)
            break;
        (InitInfo__uset_mainPath this (AbPath__new_2 (jm_get_1__hS (deref l_hashMap) (InitInfo__uget_MAINPATH this)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (InitInfo__uset_testHtmlPath this (AbPath__new_2 (jm_get_1__hS (deref l_hashMap) (InitInfo__uget_TESTHTMLPATH this)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_str "error") (jr_str "InitInfo") (jr_str "set()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo__m_get_0 i64 -> i64
fn InitInfo__m_get_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (InitInfo__uset_testing this 0:i64)
        (InitInfo__uset_mainPath this 0:i64)
        (InitInfo__uset_testHtmlPath this 0:i64)
        local l_initInfoEntity : i64 = (InitInfoEntity__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_get_0 (deref l_initInfoEntity))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_str "error") (jr_str "InitInfo") (jr_str "set()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo__m_setHasRead_1__pZ i64 i64 -> i64
fn InitInfo__m_setHasRead_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (InitInfo__uset_hasRead this (deref l_value))
    return 0:i64
# jsig InitInfo__m_updateIfNeeded_0 i64 -> i64
fn InitInfo__m_updateIfNeeded_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jnot (InitInfo__uget_hasRead this)))
            (InitInfo__uset_hasRead this 1:i64)
            (jm_get_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_str "error") (jr_str "InitInfo") (jr_str "updateIfNeeded()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo__m_isTesting_0 i64 -> i64
fn InitInfo__m_isTesting_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_updateIfNeeded_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getFromString_1__hS (BooleanUtil__s_getInstance_0) (InitInfo__uget_testing this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_str "error") (jr_str "InitInfo") (jr_str "updateIfNeeded()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfo__m_getTesting_0 i64 -> i64
fn InitInfo__m_getTesting_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InitInfo__uget_testing this)
# jsig InitInfo__m_getTestHtmlPath_0 i64 -> i64
fn InitInfo__m_getTestHtmlPath_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((InitInfo__uget_testHtmlPath this) != 0:i64)))
        return (jm_toString_0 (InitInfo__uget_testHtmlPath this))
    else
        return 0:i64
# jsig InitInfo__m_getMainPath_0 i64 -> i64
fn InitInfo__m_getMainPath_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((InitInfo__uget_mainPath this) != 0:i64)))
        return (jm_toString_0 (InitInfo__uget_mainPath this))
    else
        return 0:i64
# jsig InitInfo__m_setTesting_1__pS i64 i64 -> i64
fn InitInfo__m_setTesting_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (InitInfo__uset_testing this (deref l_value))
    return 0:i64
# jsig InitInfo__m_setTestHtmlPath_1__pO__xAbPath i64 i64 -> i64
fn InitInfo__m_setTestHtmlPath_1__pO__xAbPath (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (InitInfo__uset_testHtmlPath this (deref l_value))
    return 0:i64
# jsig InitInfo__m_setMainPath_1__pO__xAbPath i64 i64 -> i64
fn InitInfo__m_setMainPath_1__pO__xAbPath (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (InitInfo__uset_mainPath this (deref l_value))
    return 0:i64
# jsig InitInfo__m_isMainPathValid_1__pO__xAbPath i64 i64 -> i64
fn InitInfo__m_isMainPathValid_1__pO__xAbPath (this p_abPath)
    returning i64
    let this = (jI this)
    let p_abPath = (jI p_abPath)
    local l_abPath : i64 = p_abPath
    return 1:i64
# jsig InitInfo__m_isTestHtmlPathValid_1__pO__xAbPath i64 i64 -> i64
fn InitInfo__m_isTestHtmlPathValid_1__pO__xAbPath (this p_abPath)
    returning i64
    let this = (jI this)
    let p_abPath = (jI p_abPath)
    local l_abPath : i64 = p_abPath
    return 1:i64
# jsig InitInfo__m_isTestingValid_1__pS i64 i64 -> i64
fn InitInfo__m_isTestingValid_1__pS (this p_testing)
    returning i64
    let this = (jI this)
    let p_testing = (jI p_testing)
    local l_testing : i64 = p_testing
    return (jm_isStringBoolean_1__hS (BooleanUtil__s_getInstance_0) (deref l_testing))
# jsig InitInfo__m_toHashMap_0 i64 -> i64
fn InitInfo__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (InitInfo__uget_TESTING this) (jm_getTesting_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (InitInfo__uget_MAINPATH this) (jm_getMainPath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (InitInfo__uget_TESTHTMLPATH this) (jm_getTestHtmlPath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)

