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
# jpackage org.allbinary.media.audio
# jclass Sounds extends Object
# jfield Sounds logUtil commonStrings soundStrings soundsFactoryInterface
global Sounds__sinit = 0:i64
# jsig Sounds__clinit -> i64
fn Sounds__clinit ()
    returning i64
    if ((deref Sounds__sinit) != 0:i64)
        return 0:i64
    Sounds__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Sounds__initFields i64 -> i64
fn Sounds__initFields (this)
    returning i64
    let this = (jI this)
    (Sounds__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Sounds__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Sounds__uset_soundStrings this (SoundStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Sounds__init_1 i64 i64 -> i64
fn Sounds__init_1 (this p_soundsFactoryInterface)
    returning i64
    let this = (jI this)
    let p_soundsFactoryInterface = (jI p_soundsFactoryInterface)
    local l_soundsFactoryInterface : i64 = p_soundsFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Sounds__initFields this)
    (Sounds__uset_soundsFactoryInterface this (deref l_soundsFactoryInterface))
    return 0:i64
# jsig Sounds__new_1 i64 -> i64
fn Sounds__new_1 (p_soundsFactoryInterface)
    returning i64
    let p_soundsFactoryInterface = (jI p_soundsFactoryInterface)
    (Sounds__clinit)
    local this : i64 = (jnew (deref jcid_Sounds) (deref jsize_Sounds))
    (Sounds__init_1 (deref this) p_soundsFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Sounds__m_init_0 i64 -> i64
fn Sounds__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (Sounds__uget_logUtil this) (jgetf_START (Sounds__uget_commonStrings this)) this (jgetf_INIT (Sounds__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_0 (Sounds__uget_soundsFactoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_soundInterfaceArray : i64 = (jm_getSoundInterfaceArray_0 (Sounds__uget_soundsFactoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_indexInteger : i64 = 0:i64
    local l_indexString : i64 = 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N82500 : bool = true
    loop ()
        if (not (deref jfirst_N82500))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N82500 = false
        if (not (jt (jb ((deref l_i) < (jr_alen (deref l_soundInterfaceArray))))))
            break;
        local l_soundInterfaceCanBeNull : i64 = (jr_aget (deref l_soundInterfaceArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_soundInterfaceCanBeNull) != 0:i64)))
            l_indexInteger = (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            l_indexString = (jm_toString_0 (deref l_indexInteger))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_INDEX_LABEL (deref l_commonLabels)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_indexString))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SOUND (Sounds__uget_soundStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (deref l_soundInterfaceCanBeNull)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (Sounds__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (Sounds__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_init_0 (deref l_soundInterfaceCanBeNull))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addNormalPortion_2__hIS (deref l_progressCanvas) 100:i64 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_INIT_SOUND (Sounds__uget_soundStrings this))) (deref l_indexString))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInitialized_1__hZ (Sounds__uget_soundsFactoryInterface this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (Sounds__uget_logUtil this) (jgetf_END (Sounds__uget_commonStrings this)) this (jgetf_INIT (Sounds__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Sounds__m_stopAll_0 i64 -> i64
fn Sounds__m_stopAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (Sounds__uget_logUtil this) (jgetf_START (Sounds__uget_commonStrings this)) this (jgetf_STOP_ALL (Sounds__uget_soundStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_soundInterfaceArray : i64 = (jm_getSoundInterfaceArray_0 (Sounds__uget_soundsFactoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_player : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N83450 : bool = true
    loop ()
        if (not (deref jfirst_N83450))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N83450 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_soundInterfaceArray))))))
            break;
        if (jt (jb ((jr_aget (deref l_soundInterfaceArray) (deref l_index)) != 0:i64)))
            l_player = (jm_getPlayerP_0 (jr_aget (deref l_soundInterfaceArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_player) != 0:i64)))
                (jm_stop_0 (deref l_player))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addPortion_3__hISI (deref l_progressCanvas) 100:i64 (jgetf_STOPPING_SOUND (Sounds__uget_soundStrings this)) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Sounds__m_closeAll_0 i64 -> i64
fn Sounds__m_closeAll_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (Sounds__uget_logUtil this) (jgetf_START (Sounds__uget_commonStrings this)) this (jgetf_CLOSE_ALL (Sounds__uget_soundStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_soundInterfaceArray : i64 = (jm_getSoundInterfaceArray_0 (Sounds__uget_soundsFactoryInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_player : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N83955 : bool = true
    loop ()
        if (not (deref jfirst_N83955))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N83955 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_soundInterfaceArray))))))
            break;
        if (jt (jb ((jr_aget (deref l_soundInterfaceArray) (deref l_index)) != 0:i64)))
            l_player = (jm_getPlayerP_0 (jr_aget (deref l_soundInterfaceArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_player) != 0:i64)))
                (jm_close_0 (deref l_player))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addPortion_3__hISI (deref l_progressCanvas) 100:i64 (jgetf_CLOSING_SOUND (Sounds__uget_soundStrings this)) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

