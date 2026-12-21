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
# jpackage org.allbinary.game.ag.ai
# jclass KeyPressesAI extends BasicAI
# jfield KeyPressesAI on keys
global KeyPressesAI__sinit = 0:i64
# jsig KeyPressesAI__clinit -> i64
fn KeyPressesAI__clinit ()
    returning i64
    if ((deref KeyPressesAI__sinit) != 0:i64)
        return 0:i64
    KeyPressesAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig KeyPressesAI__initFields i64 -> i64
fn KeyPressesAI__initFields (this)
    returning i64
    let this = (jI this)
    (KeyPressesAI__uset_on this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyPressesAI__init_3 i64 i64 i64 i64 -> i64
fn KeyPressesAI__init_3 (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyPressesAI__initFields this)
    (KeyPressesAI__uset_keys this (jr_newArray (jm_size_0 (deref l_hashtable))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_objectArray))
    local l_index : i64 = 0:i64
    local jfirst_N71198 : bool = true
    loop ()
        if (not (deref jfirst_N71198))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71198 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (KeyPressesAI__uget_keys this) (deref l_index) (jm_get_1__hO__xAny (deref l_hashtable) (jr_aget (deref l_objectArray) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyPressesAI__new_3 i64 i64 i64 -> i64
fn KeyPressesAI__new_3 (p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (KeyPressesAI__clinit)
    local this : i64 = (jnew (deref jcid_KeyPressesAI) (deref jsize_KeyPressesAI))
    (KeyPressesAI__init_3 (deref this) p_hashtable p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyPressesAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn KeyPressesAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (KeyPressesAI__uget_on this))
        local l_index : i64 = 0:i64
        local jfirst_N71481 : bool = true
        loop ()
            if (not (deref jfirst_N71481))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71481 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (KeyPressesAI__uget_keys this))))))
                break;
            (BasicAI__m_processKeyAI_1__hI this (jm_intValue_0 (jr_aget (KeyPressesAI__uget_keys this) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig KeyPressesAI__m_toggle_0 i64 -> i64
fn KeyPressesAI__m_toggle_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isOn_0 this))
        (jm_setOn_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setOn_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig KeyPressesAI__m_disable_0 i64 -> i64
fn KeyPressesAI__m_disable_0 (this)
    returning i64
    let this = (jI this)
    (jm_setOn_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyPressesAI__m_enable_0 i64 -> i64
fn KeyPressesAI__m_enable_0 (this)
    returning i64
    let this = (jI this)
    (jm_setOn_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyPressesAI__m_setOn_1__pZ i64 i64 -> i64
fn KeyPressesAI__m_setOn_1__pZ (this p_on)
    returning i64
    let this = (jI this)
    let p_on = (jI p_on)
    local l_on : i64 = p_on
    (KeyPressesAI__uset_on this (deref l_on))
    return 0:i64
# jsig KeyPressesAI__m_isOn_0 i64 -> i64
fn KeyPressesAI__m_isOn_0 (this)
    returning i64
    let this = (jI this)
    return (KeyPressesAI__uget_on this)

