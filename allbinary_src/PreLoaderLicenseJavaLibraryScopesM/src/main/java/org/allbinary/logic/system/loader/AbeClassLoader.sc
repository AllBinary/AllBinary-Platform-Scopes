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
# jpackage org.allbinary.logic.system.loader
# jclass AbeClassLoader extends ClassLoader
# jfield AbeClassLoader logUtil abCryptUtil LOAD_CLASS ENCRYPTED_EXTENSION key
global AbeClassLoader__sinit = 0:i64
global AbeClassLoader__sv_classes = 0:i64
# jsig AbeClassLoader__sget_classes -> i64
fn AbeClassLoader__sget_classes ()
    returning i64
    (AbeClassLoader__clinit)
    return (deref AbeClassLoader__sv_classes)
# jsig AbeClassLoader__sset_classes i64 -> i64
fn AbeClassLoader__sset_classes (v)
    returning i64
    let v = (jI v)
    (AbeClassLoader__clinit)
    AbeClassLoader__sv_classes = v
    return v
global AbeClassLoader__sv_PATH = 0:i64
# jsig AbeClassLoader__sget_PATH -> i64
fn AbeClassLoader__sget_PATH ()
    returning i64
    (AbeClassLoader__clinit)
    return (deref AbeClassLoader__sv_PATH)
# jsig AbeClassLoader__sset_PATH i64 -> i64
fn AbeClassLoader__sset_PATH (v)
    returning i64
    let v = (jI v)
    (AbeClassLoader__clinit)
    AbeClassLoader__sv_PATH = v
    return v
# jsig AbeClassLoader__clinit -> i64
fn AbeClassLoader__clinit ()
    returning i64
    if ((deref AbeClassLoader__sinit) != 0:i64)
        return 0:i64
    AbeClassLoader__sinit = 1:i64
    (ClassLoader__clinit)
    AbeClassLoader__sv_classes = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig AbeClassLoader__initFields i64 -> i64
fn AbeClassLoader__initFields (this)
    returning i64
    let this = (jI this)
    (AbeClassLoader__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClassLoader__uset_abCryptUtil this (AbCryptUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClassLoader__uset_LOAD_CLASS this (jr_str "loadClass"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClassLoader__uset_ENCRYPTED_EXTENSION this (jr_concat (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)) (jr_str "abc")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClassLoader__init_2 i64 i64 i64 -> i64
fn AbeClassLoader__init_2 (this p_parent p_key)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_key = (jI p_key)
    local l_parent : i64 = p_parent
    local l_key : i64 = p_key
    (ClassLoader__init_1 this (deref l_parent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbeClassLoader__initFields this)
    (AbeClassLoader__uset_key this (deref l_key))
    (AbeClassLoader__sset_PATH (jr_concat (URLGLOBALS__s_getWebappPath_0) (jr_str "WEB-INF/classes/")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClassLoader__new_2 i64 i64 -> i64
fn AbeClassLoader__new_2 (p_parent p_key)
    returning i64
    let p_parent = (jI p_parent)
    let p_key = (jI p_key)
    (AbeClassLoader__clinit)
    local this : i64 = (jnew (deref jcid_AbeClassLoader) (deref jsize_AbeClassLoader))
    (AbeClassLoader__init_2 (deref this) p_parent p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbeClassLoader__m_findLoadedClass1_1__pS i64 i64 -> i64
fn AbeClassLoader__m_findLoadedClass1_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    return (jm_get_1__hS (AbeClassLoader__sget_classes) (deref l_name))
# jsig AbeClassLoader__m_loadClass_1__pS i64 i64 -> i64
fn AbeClassLoader__m_loadClass_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    return (jm_loadClass_2__hSZ this (deref l_name) 0:i64)
# jsig AbeClassLoader__m_loadClass_2__pSZ i64 i64 i64 -> i64
fn AbeClassLoader__m_loadClass_2__pSZ (this p_name p_resolve)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_resolve = (jI p_resolve)
    local l_name : i64 = p_name
    local l_resolve : i64 = p_resolve
    local l_loadedWith : i64 = (jr_str "findLoadedClass1")
    local l_logBuffer : i64 = (LogBuffer__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_myClass : i64 = (jm_findLoadedClass1_1__hS this (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_myClass) == 0:i64)))
            loop ()
                l_loadedWith = (jr_str "super.loadClass")
                local l_normalClass : i64 = (ClassLoader__m_loadClass_2__hSZ this (deref l_name) (deref l_resolve))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_normalClass) != 0:i64)))
                    return (deref l_normalClass)
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_ClassNotFoundException)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_add_1__hU (deref l_logBuffer) (LogFactory__s_getInstance_4__hSOSU (jr_concat (jr_concat (jr_concat (jr_str "Failed to Load Class: ") (deref l_name)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this) (deref l_e)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                    local l_e : i64 = (deref jexc)
                    jexc = 0:i64
                    (jm_add_1__hU (deref l_logBuffer) (LogFactory__s_getInstance_4__hSOSU (jr_concat (jr_concat (jr_concat (jr_str "Failed to Load Class: ") (deref l_name)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this) (deref l_e)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_NoClassDefFoundError)))
                        local l_e : i64 = (deref jexc)
                        jexc = 0:i64
                        (jm_add_1__hU (deref l_logBuffer) (LogFactory__s_getInstanceF_3__hSOS (jr_concat (jr_concat (jr_concat (jr_str "NoClassDefFoundError Failed Loaded Class: ") (deref l_name)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            if ((deref jexc) != 0:i64)
                break;
            local l_classBytes : i64 = (jm_loadClassBytesFromFile_1__hS this (deref l_name))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_classBytes) == 0:i64)))
                (jthrow (ClassNotFoundException__new_1 (jr_concat (jr_concat (jr_concat (jr_str "My Bytes not loaded for: ") (deref l_name)) (jr_str "\x0Awith: ")) (jr_str "loadClassBytes"))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_myClass = (AbeClassLoader__u_defineClass_4__hSAII__xString_byteA_int_int this (deref l_name) (deref l_classBytes) 0:i64 (jr_alen (deref l_classBytes)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_myClass) == 0:i64)))
                (jthrow (ClassNotFoundException__new_1 (jr_concat (jr_concat (jr_concat (jr_str "My Class Not Defineable for: ") (deref l_name)) (jr_str "\x0Awith: ")) (jr_str "loadClassBytes"))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_put_2__hSO__xString_Class (AbeClassLoader__sget_classes) (deref l_name) (deref l_myClass))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_add_1__hU (deref l_logBuffer) (LogFactory__s_getInstanceF_3__hSOS (jr_concat (jr_concat (jr_concat (jr_str "Already Loaded: ") (deref l_name)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AbeClassLoader__u_resolveClass_1__hO__xClass this (deref l_myClass))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_myClass)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_logAll_0 (deref l_logBuffer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Failure loading: ") (deref l_name)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClassLoader__m_loadClassBytesFromFile_1__pS i64 i64 -> i64
fn AbeClassLoader__m_loadClassBytesFromFile_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_in : i64 = 0:i64
    local l_cname : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        l_cname = (jr_concat (jr_concat (AbeClassLoader__sget_PATH) (String__m_replaceChar_2 (deref l_name) 46:i64 (jgetf_SEPARATORCHAR (AbPathData__s_getInstance_0)))) (AbeClassLoader__uget_ENCRYPTED_EXTENSION this))
        if ((deref jexc) != 0:i64)
            break;
        l_in = (FileInputStream__new_1 (deref l_cname))
        if ((deref jexc) != 0:i64)
            break;
        local l_decrypted : i64 = (jm_decrypt_2__hOS__xFileInputStream_String (AbeClassLoader__uget_abCryptUtil this) (deref l_in) (AbeClassLoader__uget_key this))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_decrypted)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSU (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "(Before LogBuffer Output) Failure loading Encrypted: ") (deref l_name)) (jr_str " File: ")) (deref l_cname)) (jr_str "AbeClassLoader") (jr_str "loadClassBytes") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_close_1__hO__xFileInputStream (StreamUtil__s_getInstance_0) (deref l_in))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_loadedWith : i64 = (jr_str "loadClassBytes")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "(Before LogBuffer Output) Failed to Loaded Class: ") (deref l_name)) (jr_str " File: ")) (deref l_cname)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (jr_str "loadClassBytes") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_NoClassDefFoundError)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_loadedWith : i64 = (jr_str "loadClassBytes")
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "(Before LogBuffer Output) NoClassDefFoundError Failed Loaded Class: ") (deref l_name)) (jr_str " File: ")) (deref l_cname)) (jr_str "\x0Awith: ")) (deref l_loadedWith)) this (jr_str "loadClassBytes"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbeClassLoader__m_oldLoadClass_2__pSZ i64 i64 i64 -> i64
fn AbeClassLoader__m_oldLoadClass_2__pSZ (this p_name p_resolve)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_resolve = (jI p_resolve)
    local l_name : i64 = p_name
    local l_resolve : i64 = p_resolve
    local l_loadedWith : i64 = (jr_str "findLoadedClass1")
    loop ()
        local l_myClass : i64 = (jm_findLoadedClass1_1__hS this (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_myClass) == 0:i64)))
            loop ()
                l_loadedWith = (jr_str "super.loadClass")
                local l_normalClass : i64 = (ClassLoader__m_loadClass_2__hSZ this (deref l_name) (deref l_resolve))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_normalClass) != 0:i64)))
                    return (deref l_normalClass)
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_ClassNotFoundException)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADER (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Failed Loaded Class: ") (deref l_name)) (jr_str " with: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            else
                if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                    local l_e : i64 = (deref jexc)
                    jexc = 0:i64
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADER (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Failed Loaded Class: ") (deref l_name)) (jr_str " with: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_NoClassDefFoundError)))
                        local l_e : i64 = (deref jexc)
                        jexc = 0:i64
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADER (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Failed Loaded Class: ") (deref l_name)) (jr_str " with: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    _;
                _;
            if ((deref jexc) != 0:i64)
                break;
            l_loadedWith = (jr_str "loadClassBytes")
            local l_classBytes : i64 = (jm_loadClassBytesFromFile_1__hS this (deref l_name))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_classBytes) == 0:i64)))
                (jthrow (ClassNotFoundException__new_1 (jr_concat (jr_str "Bytes not loaded for: ") (deref l_name))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_myClass = (AbeClassLoader__u_defineClass_4__hSAII__xString_byteA_int_int this (deref l_name) (deref l_classBytes) 0:i64 (jr_alen (deref l_classBytes)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_myClass) == 0:i64)))
                (jthrow (ClassNotFoundException__new_1 (jr_concat (jr_str "Class Not Defineable for: ") (deref l_name))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_put_2__hSO__xString_Class (AbeClassLoader__sget_classes) (deref l_name) (deref l_myClass))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AbeClassLoader__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Already Loaded: ") (deref l_name)) (jr_str " with: ")) (deref l_loadedWith)) this (AbeClassLoader__uget_LOAD_CLASS this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (AbeClassLoader__u_resolveClass_1__hO__xClass this (deref l_myClass))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_myClass)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_LOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSSSU (AbeClassLoader__uget_logUtil this) (jr_concat (jr_str "Failure loading: ") (deref l_name)) (jr_str "AbeClassLoader") (AbeClassLoader__uget_LOAD_CLASS this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

