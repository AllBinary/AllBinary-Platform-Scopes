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
# jpackage org.allbinary.logic.system.hardware.linux
# jclass LinuxHardware extends Object implements HardwareInterface
# jfield LinuxHardware logUtil commonStrings componentInterfaceVector videoInterfaceVector hardDriveControllerInterfaceVector cpuInterfaceVector usbInterfaceVector ethernetInterfaceVector multimediaInterfaceVector fireWireInterfaceVector bridgeInterfaceVector hardDriveInterfaceVector macInterfaceVector monitorInterfaceVector NAME MINHARDWARE
global LinuxHardware__sinit = 0:i64
global LinuxHardware__sv_PCIFILE = 0:i64
# jsig LinuxHardware__sget_PCIFILE -> i64
fn LinuxHardware__sget_PCIFILE ()
    returning i64
    (LinuxHardware__clinit)
    return (deref LinuxHardware__sv_PCIFILE)
# jsig LinuxHardware__sset_PCIFILE i64 -> i64
fn LinuxHardware__sset_PCIFILE (v)
    returning i64
    let v = (jI v)
    (LinuxHardware__clinit)
    LinuxHardware__sv_PCIFILE = v
    return v
# jsig LinuxHardware__clinit -> i64
fn LinuxHardware__clinit ()
    returning i64
    if ((deref LinuxHardware__sinit) != 0:i64)
        return 0:i64
    LinuxHardware__sinit = 1:i64
    (Object__clinit)
    LinuxHardware__sv_PCIFILE = (jr_str "/proc/pci")
    return 0:i64
# jsig LinuxHardware__initFields i64 -> i64
fn LinuxHardware__initFields (this)
    returning i64
    let this = (jI this)
    (LinuxHardware__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxHardware__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxHardware__uset_NAME this (jr_str "Linux Hardware Profile"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxHardware__uset_MINHARDWARE this 5:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__init_1 i64 i64 -> i64
fn LinuxHardware__init_1 (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxHardware__initFields this)
    (jm_init_1__hS this (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__new_1 i64 -> i64
fn LinuxHardware__new_1 (p_path)
    returning i64
    let p_path = (jI p_path)
    (LinuxHardware__clinit)
    local this : i64 = (jnew (deref jcid_LinuxHardware) (deref jsize_LinuxHardware))
    (LinuxHardware__init_1 (deref this) p_path)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinuxHardware__init_0 i64 -> i64
fn LinuxHardware__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LinuxHardware__initFields this)
    (jm_init_1__hS this (LinuxHardware__uget_PCIFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (LinuxHardware__uget_componentInterfaceVector this)) < (LinuxHardware__uget_MINHARDWARE this))))
        (jthrow (Exception__new_1 (jr_str "Not Enough Data For A Valid License On Linux")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_cpu : i64 = (Cpu__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cpu) != 0:i64)))
        (jm_add_1__hO__xCpu (LinuxHardware__uget_cpuInterfaceVector this) (deref l_cpu))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xCpu (LinuxHardware__uget_componentInterfaceVector this) (deref l_cpu))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (LinuxHardware__uget_logUtil this) (jr_concat (jr_str "Hardware Data: ") (jm_toString_0 this)) this (jgetf_CONSTRUCTOR (LinuxHardware__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LinuxHardware__new_0 -> i64
fn LinuxHardware__new_0 ()
    returning i64
    (LinuxHardware__clinit)
    local this : i64 = (jnew (deref jcid_LinuxHardware) (deref jsize_LinuxHardware))
    (LinuxHardware__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LinuxHardware__m_init_1__pS i64 i64 -> i64
fn LinuxHardware__m_init_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    local l_lineNumberReader : i64 = 0:i64
    loop ()
        (jm_init_2__hOS__xLineNumberReader_String this (deref l_lineNumberReader) (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (LinuxHardware__uget_logUtil this) (jr_concat (jr_str "Hardware Data: ") (jm_toString_0 this)) this (jgetf_CONSTRUCTOR (LinuxHardware__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_init_2__pOS__xLineNumberReader_String i64 i64 i64 -> i64
fn LinuxHardware__m_init_2__pOS__xLineNumberReader_String (this p_lineNumberReader p_filePath)
    returning i64
    let this = (jI this)
    let p_lineNumberReader = (jI p_lineNumberReader)
    let p_filePath = (jI p_filePath)
    local l_lineNumberReader : i64 = p_lineNumberReader
    local l_filePath : i64 = p_filePath
    loop ()
        (LinuxHardware__uset_componentInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_videoInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_hardDriveControllerInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_cpuInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_usbInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_ethernetInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_multimediaInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_fireWireInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_bridgeInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_hardDriveInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_macInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (LinuxHardware__uset_monitorInterfaceVector this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_pciFile : i64 = (FileReader__new_1 (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        l_lineNumberReader = (LineNumberReader__new_1 (deref l_pciFile))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_lineNumberReader) == 0:i64)))
            local l_fileVector : i64 = (jm_search_2__hSU (SubDirectory__s_getInstance_0) (deref l_filePath) (AbFile__s_createAbFile_1__hS (jgetf_PATH_START (FilePathData__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_isEmpty_0 (deref l_fileVector))))
                local l_file : i64 = (jm_get_1__hI (deref l_fileVector) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                l_lineNumberReader = (LineNumberReader__new_1 (FileReader__new_1 (jm_getPath_0 (deref l_file))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((deref l_lineNumberReader) == 0:i64)))
                (jthrow (Exception__new_1 (jr_str "No Linux File Data")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((deref l_lineNumberReader) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (LinuxHardware__uget_logUtil this) (jr_str "PCI File Found") this (jgetf_CONSTRUCTOR (LinuxHardware__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_nextLine : i64 = (jm_readLine_0 (deref l_lineNumberReader))
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                if (jt (jb ((deref l_nextLine) != 0:i64)))
                    if (jt (jm_isNextHardware_1__hS this (deref l_nextLine)))
                        break;
                    l_nextLine = (jm_readLine_0 (deref l_lineNumberReader))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                if (jt (jm_isNextHardware_1__hS this (deref l_nextLine)))
                    local l_componentData : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (LinuxHardware__uget_logUtil this) (jr_concat (jr_str "Found Hardware Device: ") (jr_strOfLong (jm_size_0 (LinuxHardware__uget_componentInterfaceVector this)))) this (jgetf_CONSTRUCTOR (LinuxHardware__uget_commonStrings this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    (jm_append_1__hS (deref l_componentData) (deref l_nextLine))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_componentData) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_nextLine = (jm_readLine_0 (deref l_lineNumberReader))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_componentType : i64 = (jm_getComponentType_1__hS (PCComponentFactory__s_getInstance_0) (deref l_nextLine))
                    if ((deref jexc) != 0:i64)
                        break;
                    loop ()
                        if (jt 1:i64)
                            (jm_append_1__hS (deref l_componentData) (deref l_nextLine))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_componentData) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_nextLine = (jm_readLine_0 (deref l_lineNumberReader))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jt (jb ((deref l_nextLine) == 0:i64))) or (jt (jm_isNextHardware_1__hS this (deref l_nextLine))))))
                                break;
                            repeat;
                        else
                            break;
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_componentInterface : i64 = (jm_getInstance_2__hSS (PCComponentFactory__s_getInstance_0) (deref l_componentType) (jm_toString_0 (deref l_componentData)))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_componentInterface) != 0:i64)))
                        (jm_add_1__hO__xHardwareComponentInterface (LinuxHardware__uget_componentInterfaceVector this) (deref l_componentInterface))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OS (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (LinuxHardware__uget_logUtil this) (jr_str "Could not load PCI File") this (jgetf_CONSTRUCTOR (LinuxHardware__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jm_close_0 (deref l_lineNumberReader))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N91345 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_lineNumberReader) != 0:i64)))
        (jm_close_0 (deref l_lineNumberReader))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N91345)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LinuxHardware__m_getMultimedia_1__pI i64 i64 -> i64
fn LinuxHardware__m_getMultimedia_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_multimediaInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getBridge_1__pI i64 i64 -> i64
fn LinuxHardware__m_getBridge_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_bridgeInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getCpu_1__pI i64 i64 -> i64
fn LinuxHardware__m_getCpu_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_cpuInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getEthernet_1__pI i64 i64 -> i64
fn LinuxHardware__m_getEthernet_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_ethernetInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getFireWire_1__pI i64 i64 -> i64
fn LinuxHardware__m_getFireWire_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_fireWireInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getHardDriveController_1__pI i64 i64 -> i64
fn LinuxHardware__m_getHardDriveController_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_hardDriveControllerInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getHardDrive_1__pI i64 i64 -> i64
fn LinuxHardware__m_getHardDrive_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_hardDriveInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getMachineAccessControlAddress_1__pI i64 i64 -> i64
fn LinuxHardware__m_getMachineAccessControlAddress_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_macInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getMonitor_1__pI i64 i64 -> i64
fn LinuxHardware__m_getMonitor_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_monitorInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getUsb_1__pI i64 i64 -> i64
fn LinuxHardware__m_getUsb_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_usbInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getVideo_1__pI i64 i64 -> i64
fn LinuxHardware__m_getVideo_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_videoInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_getComponent_1__pI i64 i64 -> i64
fn LinuxHardware__m_getComponent_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (LinuxHardware__uget_componentInterfaceVector this) (deref l_index))
# jsig LinuxHardware__m_toString_0 i64 -> i64
fn LinuxHardware__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_hardwareBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (LinuxHardware__uget_componentInterfaceVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N94667 : bool = true
    loop ()
        if (not (deref jfirst_N94667))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N94667 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_componentInterface : i64 = (jm_get_1__hI (LinuxHardware__uget_componentInterfaceVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_hardwareBuffer) (jr_str "Component "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_hardwareBuffer) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_hardwareBuffer) (jr_str ": \x0A"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_hardwareBuffer) (jm_toString_0 (deref l_componentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_hardwareBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_hardwareBuffer))
# jsig LinuxHardware__m_compareTo_1__pO__xHardwareInterface i64 i64 -> i64
fn LinuxHardware__m_compareTo_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return 1:i64
# jsig LinuxHardware__m_difference_1__pO__xHardwareInterface i64 i64 -> i64
fn LinuxHardware__m_difference_1__pO__xHardwareInterface (this p_hardwareInterface)
    returning i64
    let this = (jI this)
    let p_hardwareInterface = (jI p_hardwareInterface)
    local l_hardwareInterface : i64 = p_hardwareInterface
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig LinuxHardware__m_isNextHardware_1__pS i64 i64 -> i64
fn LinuxHardware__m_isNextHardware_1__pS (this p_nextLine)
    returning i64
    let this = (jI this)
    let p_nextLine = (jI p_nextLine)
    local l_nextLine : i64 = p_nextLine
    if (jt (jb ((deref l_nextLine) != 0:i64)))
        local l_index : i64 = (jm_indexOf_1__hS (deref l_nextLine) (jr_str "Bus"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((deref l_index) >= 0:i64))) and (jt (jb ((deref l_index) < 4:i64))))))
            return 1:i64
        _;
    return 0:i64

