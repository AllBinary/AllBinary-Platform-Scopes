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
# jpackage org.allbinary.game.input
# jclass LocalPlayerInputIdFactory extends Object
# jfield LocalPlayerInputIdFactory logUtil MAX_NUMBER_OF_PLAYERS MAX_FAST_DEVICEID deviceIdToplayerId playerIdToDeviceId playersInPlay totalDevicesMapped
global LocalPlayerInputIdFactory__sinit = 0:i64
global LocalPlayerInputIdFactory__sv_instance = 0:i64
# jsig LocalPlayerInputIdFactory__sget_instance -> i64
fn LocalPlayerInputIdFactory__sget_instance ()
    returning i64
    (LocalPlayerInputIdFactory__clinit)
    return (deref LocalPlayerInputIdFactory__sv_instance)
# jsig LocalPlayerInputIdFactory__sset_instance i64 -> i64
fn LocalPlayerInputIdFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LocalPlayerInputIdFactory__clinit)
    LocalPlayerInputIdFactory__sv_instance = v
    return v
# jsig LocalPlayerInputIdFactory__clinit -> i64
fn LocalPlayerInputIdFactory__clinit ()
    returning i64
    if ((deref LocalPlayerInputIdFactory__sinit) != 0:i64)
        return 0:i64
    LocalPlayerInputIdFactory__sinit = 1:i64
    (Object__clinit)
    LocalPlayerInputIdFactory__sv_instance = (LocalPlayerInputIdFactory__new_0)
    return 0:i64
# jsig LocalPlayerInputIdFactory__initFields i64 -> i64
fn LocalPlayerInputIdFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LocalPlayerInputIdFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_MAX_NUMBER_OF_PLAYERS this 6:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_MAX_FAST_DEVICEID this 65:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_deviceIdToplayerId this (jr_newArray (LocalPlayerInputIdFactory__uget_MAX_FAST_DEVICEID this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_playerIdToDeviceId this (jr_newArray (LocalPlayerInputIdFactory__uget_MAX_NUMBER_OF_PLAYERS this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_playersInPlay this (jr_newArray (LocalPlayerInputIdFactory__uget_MAX_NUMBER_OF_PLAYERS this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_totalDevicesMapped this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LocalPlayerInputIdFactory__init_0 i64 -> i64
fn LocalPlayerInputIdFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__initFields this)
    local l_index : i64 = (ji ((jr_alen (LocalPlayerInputIdFactory__uget_deviceIdToplayerId this)) - 1:i64))
    local jfirst_N67697 : bool = true
    loop ()
        if (not (deref jfirst_N67697))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67697 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (LocalPlayerInputIdFactory__uget_deviceIdToplayerId this) (deref l_index) -1:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LocalPlayerInputIdFactory__new_0 -> i64
fn LocalPlayerInputIdFactory__new_0 ()
    returning i64
    (LocalPlayerInputIdFactory__clinit)
    local this : i64 = (jnew (deref jcid_LocalPlayerInputIdFactory) (deref jsize_LocalPlayerInputIdFactory))
    (LocalPlayerInputIdFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LocalPlayerInputIdFactory__s_getInstance_0 -> i64
fn LocalPlayerInputIdFactory__s_getInstance_0 ()
    returning i64
    (LocalPlayerInputIdFactory__clinit)
    return (LocalPlayerInputIdFactory__sget_instance)
# jsig LocalPlayerInputIdFactory__m_getDeviceId_1__pI i64 i64 -> i64
fn LocalPlayerInputIdFactory__m_getDeviceId_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    return (jr_aget (LocalPlayerInputIdFactory__uget_playerIdToDeviceId this) (deref l_playerInputId))
# jsig LocalPlayerInputIdFactory__m_getPlayerForDevice_1__pI i64 i64 -> i64
fn LocalPlayerInputIdFactory__m_getPlayerForDevice_1__pI (this p_deviceId)
    returning i64
    let this = (jI this)
    let p_deviceId = (jI p_deviceId)
    local l_deviceId : i64 = p_deviceId
    local l_index : i64 = 0:i64
    if (jt (jb ((deref l_deviceId) < (LocalPlayerInputIdFactory__uget_MAX_FAST_DEVICEID this))))
        local l_playerInputId : i64 = (jr_aget (LocalPlayerInputIdFactory__uget_deviceIdToplayerId this) (deref l_deviceId))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_playerInputId) != -1:i64)))
            return (deref l_playerInputId)
        _;
    else
        l_index = (ji ((LocalPlayerInputIdFactory__uget_totalDevicesMapped this) - 1:i64))
        local jfirst_N68032 : bool = true
        loop ()
            if (not (deref jfirst_N68032))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N68032 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            if (jt (jb ((jr_aget (LocalPlayerInputIdFactory__uget_playerIdToDeviceId this) (deref l_index)) == (deref l_deviceId))))
                return (deref l_index)
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_index = (LocalPlayerInputIdFactory__uget_totalDevicesMapped this)
    if (jt (jb ((deref l_deviceId) < (LocalPlayerInputIdFactory__uget_MAX_FAST_DEVICEID this))))
        (jr_aset (LocalPlayerInputIdFactory__uget_deviceIdToplayerId this) (deref l_deviceId) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (LocalPlayerInputIdFactory__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Added DeviceId: ")) (deref l_deviceId)) (jr_str " beyond fast Id list"))) this (jr_str "getPlayerForDevice"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jr_aset (LocalPlayerInputIdFactory__uget_playerIdToDeviceId this) (deref l_index) (deref l_deviceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPlayer_1__hI (AnalogLocationInputFactory__s_getInstance_0) (LocalPlayerInputIdFactory__uget_totalDevicesMapped this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LocalPlayerInputIdFactory__uset_totalDevicesMapped this (ji ((LocalPlayerInputIdFactory__uget_totalDevicesMapped this) + 1:i64)))
    (jm_putF_3__hSOS (LocalPlayerInputIdFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Added DeviceId: ")) (deref l_deviceId)) (jr_str " at: ")) (deref l_index)) (jr_str " Total: ")) (LocalPlayerInputIdFactory__uget_totalDevicesMapped this))) this (jr_str "getPlayerForDevice"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_index)
# jsig LocalPlayerInputIdFactory__m_getTotalDevicesInPlay_0 i64 -> i64
fn LocalPlayerInputIdFactory__m_getTotalDevicesInPlay_0 (this)
    returning i64
    let this = (jI this)
    local l_total : i64 = 0:i64
    local l_index : i64 = (ji ((LocalPlayerInputIdFactory__uget_totalDevicesMapped this) - 1:i64))
    local jfirst_N68841 : bool = true
    loop ()
        if (not (deref jfirst_N68841))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68841 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jb ((jr_aget (LocalPlayerInputIdFactory__uget_playersInPlay this) (deref l_index)) == 1:i64)))
            l_total = (ji ((deref l_total) + 1:i64))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_total)
# jsig LocalPlayerInputIdFactory__m_isPlayerInPlay_1__pI i64 i64 -> i64
fn LocalPlayerInputIdFactory__m_isPlayerInPlay_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    return (jr_aget (LocalPlayerInputIdFactory__uget_playersInPlay this) (deref l_playerInputId))
# jsig LocalPlayerInputIdFactory__m_setPlayerInPlay_1__pI i64 i64 -> i64
fn LocalPlayerInputIdFactory__m_setPlayerInPlay_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    (jm_putF_3__hSOS (LocalPlayerInputIdFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Setting PlayerInPlay with playerInputId: ")) (deref l_playerInputId))) this (jr_str "setPlayerInPlay"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (LocalPlayerInputIdFactory__uget_playersInPlay this) (deref l_playerInputId) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LocalPlayerInputIdFactory__m_setPlayerOutOfPlay_1__pI i64 i64 -> i64
fn LocalPlayerInputIdFactory__m_setPlayerOutOfPlay_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    (jm_putF_3__hSOS (LocalPlayerInputIdFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Setting PlayerOutOfPlay with playerInputId: ")) (deref l_playerInputId))) this (jr_str "setPlayerOutOfPlay"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (LocalPlayerInputIdFactory__uget_playersInPlay this) (deref l_playerInputId) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LocalPlayerInputIdFactory__m_getPlayersInPlay_0 i64 -> i64
fn LocalPlayerInputIdFactory__m_getPlayersInPlay_0 (this)
    returning i64
    let this = (jI this)
    return (LocalPlayerInputIdFactory__uget_playersInPlay this)

