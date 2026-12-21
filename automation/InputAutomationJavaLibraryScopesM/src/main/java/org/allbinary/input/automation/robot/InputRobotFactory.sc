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
# jpackage org.allbinary.input.automation.robot
# jclass InputRobotFactory extends Object
# jfield InputRobotFactory logUtil commonStrings hashtable helpSetListenerInterface
global InputRobotFactory__sinit = 0:i64
global InputRobotFactory__sv_inputRobotFactory = 0:i64
# jsig InputRobotFactory__sget_inputRobotFactory -> i64
fn InputRobotFactory__sget_inputRobotFactory ()
    returning i64
    (InputRobotFactory__clinit)
    return (deref InputRobotFactory__sv_inputRobotFactory)
# jsig InputRobotFactory__sset_inputRobotFactory i64 -> i64
fn InputRobotFactory__sset_inputRobotFactory (v)
    returning i64
    let v = (jI v)
    (InputRobotFactory__clinit)
    InputRobotFactory__sv_inputRobotFactory = v
    return v
# jsig InputRobotFactory__clinit -> i64
fn InputRobotFactory__clinit ()
    returning i64
    if ((deref InputRobotFactory__sinit) != 0:i64)
        return 0:i64
    InputRobotFactory__sinit = 1:i64
    (Object__clinit)
    InputRobotFactory__sv_inputRobotFactory = (InputRobotFactory__new_0)
    return 0:i64
# jsig InputRobotFactory__initFields i64 -> i64
fn InputRobotFactory__initFields (this)
    returning i64
    let this = (jI this)
    (InputRobotFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputRobotFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputRobotFactory__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobotFactory__s_getInstance_0 -> i64
fn InputRobotFactory__s_getInstance_0 ()
    returning i64
    (InputRobotFactory__clinit)
    return (InputRobotFactory__sget_inputRobotFactory)
# jsig InputRobotFactory__init_0 i64 -> i64
fn InputRobotFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputRobotFactory__initFields this)
    loop ()
        local l_graphenv : i64 = (GraphicsEnvironment__s_getLocalGraphicsEnvironment_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_screens : i64 = (jm_getScreenDevices_0 (deref l_graphenv))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputRobotInterface : i64 = 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N70473 : bool = true
        loop ()
            if (not (deref jfirst_N70473))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N70473 = false
            if (not (jt (jb ((deref l_i) < (jr_alen (deref l_screens))))))
                break;
            l_inputRobotInterface = (InputRobot__new_1 (jr_aget (deref l_screens) (deref l_i)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_concat (jr_str "Adding Robot: ") (jm_getName_0 (deref l_inputRobotInterface))) this (jr_str "getRobots"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSO__xString_InputRobotInterface (jm_get_0 this) (jm_getName_0 (deref l_inputRobotInterface)) (deref l_inputRobotInterface))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_concat (jr_str "Number Of Robots: ") (jr_strOfLong (jm_size_0 (InputRobotFactory__uget_hashtable this)))) this (jr_str "getRobots"))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jgetf_EXCEPTION (InputRobotFactory__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (InputRobotFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobotFactory__new_0 -> i64
fn InputRobotFactory__new_0 ()
    returning i64
    (InputRobotFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputRobotFactory) (deref jsize_InputRobotFactory))
    (InputRobotFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputRobotFactory__m_addListener_1__pO__xHelpSetListener i64 i64 -> i64
fn InputRobotFactory__m_addListener_1__pO__xHelpSetListener (this p_helpSetListenerInterface)
    returning i64
    let this = (jI this)
    let p_helpSetListenerInterface = (jI p_helpSetListenerInterface)
    local l_helpSetListenerInterface : i64 = p_helpSetListenerInterface
    (InputRobotFactory__uset_helpSetListenerInterface this (deref l_helpSetListenerInterface))
    return 0:i64
# jsig InputRobotFactory__m_add_1__pO__xInputRobotInterface i64 i64 -> i64
fn InputRobotFactory__m_add_1__pO__xInputRobotInterface (this p_inputRobotInterface)
    returning i64
    let this = (jI this)
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    local l_inputRobotInterface : i64 = p_inputRobotInterface
    (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_concat (jr_str "Adding InputRobotInterface: ") (jm_getName_0 (deref l_inputRobotInterface))) this (jr_str "add"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO__xString_InputRobotInterface (jm_get_0 this) (jm_getName_0 (deref l_inputRobotInterface)) (deref l_inputRobotInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_helpSet : i64 = (jm_getHelpSet_0 (deref l_inputRobotInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((InputRobotFactory__uget_helpSetListenerInterface this) != 0:i64)))
        if (jt (jb ((deref l_helpSet) != 0:i64)))
            if (jt (jnot (JavaHelpSetNotifier__s_isNotified_1__hO__xHelpSet (deref l_helpSet))))
                local l_helpSetEvent : i64 = (HelpSetEvent__new_3 this (deref l_helpSet) (HelpSetEvent__sget_HELPSET_ADDED))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_helpSetAdded_1__hO__xHelpSetEvent (InputRobotFactory__uget_helpSetListenerInterface this) (deref l_helpSetEvent))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_concat (jr_str "Null HelpSet For: ") (jm_getName_0 (deref l_inputRobotInterface))) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_str "No HelpSet Listener") this (jr_str "add"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputRobotFactory__m_loadLibraries_0 i64 -> i64
fn InputRobotFactory__m_loadLibraries_0 (this)
    returning i64
    let this = (jI this)
    local l_set : i64 = (jm_keySet_0 (jm_get_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_str "Loading Libraries") this (jr_str "loadLibraries"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_nameArray))
    local l_index : i64 = 0:i64
    local jfirst_N71722 : bool = true
    loop ()
        if (not (deref jfirst_N71722))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71722 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_inputRobotInterface : i64 = (jm_get_1__hO__xString (InputRobotFactory__s_getInstance_0) (jr_aget (deref l_nameArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (InputRobotFactory__s_loadLibrary_1__hO__xInputRobotInterface (deref l_inputRobotInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobotFactory__s_loadLibraries_1__pO i64 -> i64
fn InputRobotFactory__s_loadLibraries_1__pO (p_collection)
    returning i64
    let p_collection = (jI p_collection)
    (InputRobotFactory__clinit)
    local l_collection : i64 = p_collection
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jr_str "Loading Libraries") (jr_str "InputRobotFactory") (jr_str "loadLibraries"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_iterator : i64 = (jm_iterator_0 (deref l_collection))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_hasNext_0 (deref l_iterator)))
            (InputRobotFactory__s_loadLibrary_1__hO__xInputRobotInterface (jm_next_0 (deref l_iterator)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobotFactory__s_loadLibrary_1__pO i64 -> i64
fn InputRobotFactory__s_loadLibrary_1__pO (p_inputRobotInterface)
    returning i64
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    (InputRobotFactory__clinit)
    local l_inputRobotInterface : i64 = p_inputRobotInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (InterfaceUtil__s_isImplemented_2__hUO__xClass_InputRobotInterface (jr_str "SecuredNativeLibraryInterface") (deref l_inputRobotInterface)))
        (jm_putF_3__hSSS (deref l_logUtil) (jr_concat (jr_str "Loading Library: ") (jm_getName_0 (deref l_inputRobotInterface))) (jr_str "InputRobotFactory") (jr_str "loadLibraries"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_securedNativeLibraryInterface : i64 = (deref l_inputRobotInterface)
        (jm_load_0 (deref l_securedNativeLibraryInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig InputRobotFactory__m_unloadLibraries_0 i64 -> i64
fn InputRobotFactory__m_unloadLibraries_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_str "Unloading Libraries") this (jr_str "unloadLibraries"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (jm_get_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputRobotInterface : i64 = 0:i64
    local l_inputRobotArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_inputRobotArray))
    local l_index : i64 = 0:i64
    local jfirst_N72737 : bool = true
    loop ()
        if (not (deref jfirst_N72737))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72737 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_inputRobotInterface = (jm_get_1__hO__xString this (jr_aget (deref l_inputRobotArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (InterfaceUtil__s_isImplemented_2__hUO__xClass_InputRobotInterface (jr_str "SecuredNativeLibraryInterface") (deref l_inputRobotInterface)))
            (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_concat (jr_str "Unloading Library: ") (jm_getName_0 (deref l_inputRobotInterface))) this (jr_str "unloadLibraries"))
            if ((deref jexc) != 0:i64)
                break;
            local l_securedNativeLibraryInterface : i64 = (deref l_inputRobotInterface)
            (jm_unload_0 (deref l_securedNativeLibraryInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputRobotFactory__m_get_0 i64 -> i64
fn InputRobotFactory__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (InputRobotFactory__uget_hashtable this)
# jsig InputRobotFactory__m_get_1__pS i64 i64 -> i64
fn InputRobotFactory__m_get_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jm_putF_3__hSOS (InputRobotFactory__uget_logUtil this) (jr_concat (jr_str "Getting Robot: ") (deref l_name)) this (jr_str "getRobots"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_get_1__hS (InputRobotFactory__uget_hashtable this) (deref l_name))

