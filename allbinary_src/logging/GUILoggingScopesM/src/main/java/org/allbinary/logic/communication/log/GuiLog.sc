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
# jpackage org.allbinary.logic.communication.log
# jclass GuiLog extends Object
# jfield GuiLog logFormatUtil commonStrings
global GuiLog__sinit = 0:i64
global GuiLog__sv_instance = 0:i64
# jsig GuiLog__sget_instance -> i64
fn GuiLog__sget_instance ()
    returning i64
    (GuiLog__clinit)
    return (deref GuiLog__sv_instance)
# jsig GuiLog__sset_instance i64 -> i64
fn GuiLog__sset_instance (v)
    returning i64
    let v = (jI v)
    (GuiLog__clinit)
    GuiLog__sv_instance = v
    return v
# jsig GuiLog__clinit -> i64
fn GuiLog__clinit ()
    returning i64
    if ((deref GuiLog__sinit) != 0:i64)
        return 0:i64
    GuiLog__sinit = 1:i64
    (Object__clinit)
    GuiLog__sv_instance = (GuiLog__new_0)
    return 0:i64
# jsig GuiLog__initFields i64 -> i64
fn GuiLog__initFields (this)
    returning i64
    let this = (jI this)
    (GuiLog__uset_logFormatUtil this (LogFormatUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GuiLog__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GuiLog__s_getInstance_0 -> i64
fn GuiLog__s_getInstance_0 ()
    returning i64
    (GuiLog__clinit)
    return (GuiLog__sget_instance)
# jsig GuiLog__init_0 i64 -> i64
fn GuiLog__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GuiLog__initFields this)
    return 0:i64
# jsig GuiLog__new_0 -> i64
fn GuiLog__new_0 ()
    returning i64
    (GuiLog__clinit)
    local this : i64 = (jnew (deref jcid_GuiLog) (deref jsize_GuiLog))
    (GuiLog__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GuiLog__m_showDialog_1__pS i64 i64 -> i64
fn GuiLog__m_showDialog_1__pS (this p_msg)
    returning i64
    let this = (jI this)
    let p_msg = (jI p_msg)
    local l_msg : i64 = p_msg
    local l_error : i64 = (JDialog__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (ji ((jm_length_0 (deref l_msg)) * 9:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (deref l_size)
    if (jt (jb ((deref l_x) > 550:i64)))
        l_x = 550:i64
        _;
    (jm_setLayout_1__hO__xGridLayout (jm_getContentPane_0 (deref l_error)) (GridLayout__new_2 1:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 255:i64)))
        local l_y : i64 = 550:i64
        (jm_setSize_2__hII (deref l_error) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xJScrollPane (jm_getContentPane_0 (deref l_error)) (JScrollPane__new_1 (JTextArea__new_1 (deref l_msg))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_size) > 0:i64)))
            local l_y : i64 = 50:i64
            (jm_setSize_2__hII (deref l_error) (deref l_x) (deref l_y))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hO__xJScrollPane (jm_getContentPane_0 (deref l_error)) (JScrollPane__new_1 (JLabel__new_1 (deref l_msg))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (jm_show_0 (deref l_error))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GuiLog__m_put_3__pSOS__xString_Any_String i64 i64 i64 i64 -> i64
fn GuiLog__m_put_3__pSOS__xString_Any_String (this p_specialMessage p_anyType p_functionName)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    return (jm_put_4__hSOSN this (deref l_specialMessage) (deref l_anyType) (deref l_functionName) 0:i64)
# jsig GuiLog__m_put_4__pSOSO__xString_Any_String_Exception i64 i64 i64 i64 i64 -> i64
fn GuiLog__m_put_4__pSOSO__xString_Any_String_Exception (this p_specialMessage p_anyType p_functionName p_exception)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    loop ()
        local l_data : i64 = (jm_get_4__hSSSO__xString_String_String_Exception (GuiLog__uget_logFormatUtil this) (deref l_specialMessage) (jr_classNameOf (deref l_anyType)) (deref l_functionName) (deref l_exception))
        if ((deref jexc) != 0:i64)
            break;
        (jm_showDialog_1__hS this (deref l_data))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (deref l_data))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_data)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (GuiLog__uget_commonStrings this)) this (jr_str "put") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jr_str "Logging Error")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GuiLog__m_put_3__pSSS i64 i64 i64 i64 -> i64
fn GuiLog__m_put_3__pSSS (this p_specialMessage p_className p_functionName)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    return (jm_put_4__hSSSN this (deref l_specialMessage) (deref l_className) (deref l_functionName) 0:i64)
# jsig GuiLog__m_put_4__pSSSO__xString_String_String_Exception i64 i64 i64 i64 i64 -> i64
fn GuiLog__m_put_4__pSSSO__xString_String_String_Exception (this p_specialMessage p_className p_functionName p_exception)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    loop ()
        local l_data : i64 = (jm_get_4__hSSSO__xString_String_String_Exception (GuiLog__uget_logFormatUtil this) (deref l_specialMessage) (deref l_className) (deref l_functionName) (deref l_exception))
        if ((deref jexc) != 0:i64)
            break;
        (jm_showDialog_1__hS this (deref l_data))
        if ((deref jexc) != 0:i64)
            break;
        (jr_println (deref l_data))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_data)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (GuiLog__uget_commonStrings this)) this (jr_str "put") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jr_str "Logging Error")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

