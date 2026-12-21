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
# jclass InputFactory extends Object
# jfield InputFactory logUtil commonStrings KEY_CODE_LABEL DEVICE_ID_LABEL MAX inputIntegerArray NO_INPUT
global InputFactory__sinit = 0:i64
global InputFactory__sv_instance = 0:i64
# jsig InputFactory__sget_instance -> i64
fn InputFactory__sget_instance ()
    returning i64
    (InputFactory__clinit)
    return (deref InputFactory__sv_instance)
# jsig InputFactory__sset_instance i64 -> i64
fn InputFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputFactory__clinit)
    InputFactory__sv_instance = v
    return v
# jsig InputFactory__clinit -> i64
fn InputFactory__clinit ()
    returning i64
    if ((deref InputFactory__sinit) != 0:i64)
        return 0:i64
    InputFactory__sinit = 1:i64
    (Object__clinit)
    InputFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig InputFactory__initFields i64 -> i64
fn InputFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__uset_KEY_CODE_LABEL this (jr_str "KeyCode: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__uset_DEVICE_ID_LABEL this (jr_str "DeviceId: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__uset_MAX this (jm_getMin_0 (SmallIntegerSingletonFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__uset_inputIntegerArray this (jr_newArray (InputFactory__uget_MAX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__uset_NO_INPUT this (Input__new_2 0:i64 (jgetf_UNKNOWN (InputFactory__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputFactory__s_getInstance_0 -> i64
fn InputFactory__s_getInstance_0 ()
    returning i64
    (InputFactory__clinit)
    if (jt (jb ((InputFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (InputFactory__sset_instance (InputFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (InputFactory__sget_instance)
# jsig InputFactory__init_0 i64 -> i64
fn InputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputFactory__initFields this)
    local l_size : i64 = (jr_alen (InputFactory__uget_inputIntegerArray this))
    local l_index : i64 = 0:i64
    local jfirst_N68488 : bool = true
    loop ()
        if (not (deref jfirst_N68488))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68488 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (InputFactory__uget_inputIntegerArray this) (deref l_index) (InputFactory__uget_NO_INPUT this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputFactory__new_0 -> i64
fn InputFactory__new_0 ()
    returning i64
    (InputFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputFactory) (deref jsize_InputFactory))
    (InputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputFactory__m_add_2__pIO__xint_Input i64 i64 i64 -> i64
fn InputFactory__m_add_2__pIO__xint_Input (this p_id p_input)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_input = (jI p_input)
    local l_id : i64 = p_id
    local l_input : i64 = p_input
    (jr_aset (InputFactory__uget_inputIntegerArray this) (deref l_id) (deref l_input))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputFactory__m_getInstanceById_1__pI i64 i64 -> i64
fn InputFactory__m_getInstanceById_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    if (jt (jb ((deref l_id) < 0:i64)))
        l_id = (ji (0:i64 - (deref l_id)))
        _;
    if (jt (jb ((deref l_id) > (jr_alen (InputFactory__uget_inputIntegerArray this)))))
        (jm_putF_3__hSOS (InputFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Warning id: ")) (deref l_id))) this (jgetf_GET_INSTANCE (InputFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (InputFactory__uget_NO_INPUT this)
    return (jr_aget (InputFactory__uget_inputIntegerArray this) (deref l_id))

