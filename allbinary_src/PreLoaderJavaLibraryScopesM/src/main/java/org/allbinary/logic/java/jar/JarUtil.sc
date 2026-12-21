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
# jpackage org.allbinary.logic.java.jar
# jclass JarUtil extends Object
# jfield JarUtil jarURL
global JarUtil__sinit = 0:i64
# jsig JarUtil__clinit -> i64
fn JarUtil__clinit ()
    returning i64
    if ((deref JarUtil__sinit) != 0:i64)
        return 0:i64
    JarUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig JarUtil__initFields i64 -> i64
fn JarUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JarUtil__init_1 i64 i64 -> i64
fn JarUtil__init_1 (this p_jarURL)
    returning i64
    let this = (jI this)
    let p_jarURL = (jI p_jarURL)
    local l_jarURL : i64 = p_jarURL
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JarUtil__initFields this)
    (JarUtil__uset_jarURL this (deref l_jarURL))
    return 0:i64
# jsig JarUtil__new_1 i64 -> i64
fn JarUtil__new_1 (p_jarURL)
    returning i64
    let p_jarURL = (jI p_jarURL)
    (JarUtil__clinit)
    local this : i64 = (jnew (deref jcid_JarUtil) (deref jsize_JarUtil))
    (JarUtil__init_1 (deref this) p_jarURL)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JarUtil__m_show_0 i64 -> i64
fn JarUtil__m_show_0 (this)
    returning i64
    let this = (jI this)
    local l_cache : i64 = (jr_newArray 1024:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_conn : i64 = (jm_openConnection_0 (JarUtil__uget_jarURL this))
        if ((deref jexc) != 0:i64)
            break;
        local l_jis : i64 = (JarInputStream__new_1 (jm_getInputStream_0 (deref l_conn)))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt 1:i64)
                local l_entry : i64 = (jm_getNextJarEntry_0 (deref l_jis))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_entry) != 0:i64)))
                    if (jt (jnot (jm_isDirectory_0 (deref l_entry))))
                        local l_offset : i64 = 0:i64
                        local l_i : i64 = 0:i64
                        loop ()
                            if (jt (jb ((do (l_i = (jm_read_3__hAII__xbyteA_int_int (deref l_jis) (deref l_cache) (deref l_offset) (ji ((jr_alen (deref l_cache)) - (deref l_offset))))) (deref l_i)) != -1:i64)))
                                l_offset = (ji ((deref l_offset) + (deref l_i)))
                                if (jt (jb ((deref l_offset) >= (jr_alen (deref l_cache)))))
                                    local l_newcache : i64 = (jr_newArray (ji ((jr_alen (deref l_cache)) + 1024:i64)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jr_arraycopy (deref l_cache) 0:i64 (deref l_newcache) 0:i64 (jr_alen (deref l_cache)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    l_cache = (deref l_newcache)
                                    _;
                                repeat;
                            else
                                break;
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_tmp : i64 = (jr_newArray (deref l_offset))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jr_arraycopy (deref l_cache) 0:i64 (deref l_tmp) 0:i64 (deref l_offset))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jr_println (jm_getName_0 (deref l_entry)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
        local l_ex : i64 = (deref jexc)
        jexc = 0:i64
        (jr_eprintln (jr_strOf (deref l_ex)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_printStackTrace_0 (deref l_ex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig JarUtil__s_main_1__pA i64 -> i64
fn JarUtil__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (JarUtil__clinit)
    local l_args : i64 = p_args
    (jm_show_0 (JarUtil__new_1 (URL__new_1 (jr_str "file:///G:/mnt/bc/mydev/working/j2me/MiniSpaceWars/MiniSpaceWars/dist/MiniSpaceWars.jar"))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

