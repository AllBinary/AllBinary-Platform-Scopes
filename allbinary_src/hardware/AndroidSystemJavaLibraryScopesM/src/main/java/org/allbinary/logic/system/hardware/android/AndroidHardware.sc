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
# jpackage org.allbinary.logic.system.hardware.android
# jclass AndroidHardware extends Object implements HardwareInterface
# jfield AndroidHardware logUtil commonStrings componentInterfaceVector PROC_BUS_INPUT_DIRECTORY DEVICES MINHARDWARE
global AndroidHardware__sinit = 0:i64
# jsig AndroidHardware__clinit -> i64
fn AndroidHardware__clinit ()
    returning i64
    if ((deref AndroidHardware__sinit) != 0:i64)
        return 0:i64
    AndroidHardware__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidHardware__initFields i64 -> i64
fn AndroidHardware__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidHardware__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidHardware__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidHardware__uset_componentInterfaceVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidHardware__uset_PROC_BUS_INPUT_DIRECTORY this (jr_str "/proc/bus/input/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidHardware__uset_DEVICES this (jr_concat (AndroidHardware__uget_PROC_BUS_INPUT_DIRECTORY this) (jr_str "devices/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidHardware__uset_MINHARDWARE this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidHardware__init_0 i64 -> i64
fn AndroidHardware__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidHardware__initFields this)
    (jm_init_1__hS this (AndroidHardware__uget_DEVICES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (AndroidHardware__uget_componentInterfaceVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) < (AndroidHardware__uget_MINHARDWARE this))))
        (jthrow (Exception__new_1 (jr_str "Not Enough Data For A Valid License On Linux")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AndroidHardware__new_0 -> i64
fn AndroidHardware__new_0 ()
    returning i64
    (AndroidHardware__clinit)
    local this : i64 = (jnew (deref jcid_AndroidHardware) (deref jsize_AndroidHardware))
    (AndroidHardware__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidHardware__m_init_1__pS i64 i64 -> i64
fn AndroidHardware__m_init_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_lineNumberReader : i64 = (NullCloseable__sget_NULL_CLOSEABLE)
    loop ()
        l_lineNumberReader = (jm_get_1__hS this (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AndroidHardware__uget_logUtil this) (jr_concat (jr_str "Hardware Data: ") (jm_toString_0 this)) this (jgetf_INIT (AndroidHardware__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N69982 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_lineNumberReader) != 0:i64)))
        (jm_close_0 (deref l_lineNumberReader))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N69982)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidHardware__m_get_1__pS i64 i64 -> i64
fn AndroidHardware__m_get_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    (AndroidHardware__uset_componentInterfaceVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pciFile : i64 = (FileReader__new_1 (deref l_filePath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_lineNumberReader : i64 = (LineNumberReader__new_1 (deref l_pciFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AndroidHardware__uget_logUtil this) (jr_str "File Found") this (jgetf_CONSTRUCTOR (AndroidHardware__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextLine : i64 = (jm_readLine_0 (deref l_lineNumberReader))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_nextLine) != 0:i64)))
            l_nextLine = (jm_readLine_0 (deref l_lineNumberReader))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xUnknownHardware (AndroidHardware__uget_componentInterfaceVector this) (UnknownHardware__new_1 (deref l_nextLine)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_lineNumberReader)
# jsig AndroidHardware__m_getComponent_1__pI i64 i64 -> i64
fn AndroidHardware__m_getComponent_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (AndroidHardware__uget_componentInterfaceVector this) (deref l_index))
# jsig AndroidHardware__m_toString_0 i64 -> i64
fn AndroidHardware__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuilder : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (AndroidHardware__uget_componentInterfaceVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70916 : bool = true
    loop ()
        if (not (deref jfirst_N70916))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70916 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_componentInterface : i64 = (jm_get_1__hI (AndroidHardware__uget_componentInterfaceVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuilder) (jm_toString_0 (deref l_componentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuilder) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuilder))
# jsig AndroidHardware__m_compareTo_1__pO__xHardwareInterface i64 i64 -> i64
fn AndroidHardware__m_compareTo_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return 1:i64
# jsig AndroidHardware__m_difference_1__pO__xHardwareInterface i64 i64 -> i64
fn AndroidHardware__m_difference_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))

