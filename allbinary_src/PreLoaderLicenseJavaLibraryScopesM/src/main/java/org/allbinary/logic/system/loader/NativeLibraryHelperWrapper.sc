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
# jclass NativeLibraryHelperWrapper extends Object
# jfield NativeLibraryHelperWrapper libraryName loader anyType
global NativeLibraryHelperWrapper__sinit = 0:i64
# jsig NativeLibraryHelperWrapper__clinit -> i64
fn NativeLibraryHelperWrapper__clinit ()
    returning i64
    if ((deref NativeLibraryHelperWrapper__sinit) != 0:i64)
        return 0:i64
    NativeLibraryHelperWrapper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NativeLibraryHelperWrapper__initFields i64 -> i64
fn NativeLibraryHelperWrapper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NativeLibraryHelperWrapper__init_1 i64 i64 -> i64
fn NativeLibraryHelperWrapper__init_1 (this p_libraryName)
    returning i64
    let this = (jI this)
    let p_libraryName = (jI p_libraryName)
    local l_libraryName : i64 = p_libraryName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NativeLibraryHelperWrapper__initFields this)
    (jm_setLibraryName_1__hS this (deref l_libraryName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NativeLibraryHelperWrapper__new_1 i64 -> i64
fn NativeLibraryHelperWrapper__new_1 (p_libraryName)
    returning i64
    let p_libraryName = (jI p_libraryName)
    (NativeLibraryHelperWrapper__clinit)
    local this : i64 = (jnew (deref jcid_NativeLibraryHelperWrapper) (deref jsize_NativeLibraryHelperWrapper))
    (NativeLibraryHelperWrapper__init_1 (deref this) p_libraryName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NativeLibraryHelperWrapper__m_load_0 i64 -> i64
fn NativeLibraryHelperWrapper__m_load_0 (this)
    returning i64
    let this = (jI this)
    local l_params : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_params) 0:i64 (jm_getLibraryName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_classes : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (jm_getLibraryName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NativeLibraryHelperWrapper__uset_loader this (NativeLibraryClassLoader__new_1 (jm_getClassLoader_0 (jr_classNameOf this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_myClass : i64 = (jm_loadClass_1__hS (NativeLibraryHelperWrapper__uget_loader this) (jr_str "dynamic.NativeLibraryHelper"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_constructor : i64 = (jm_getConstructor_1__hA__xClassA (deref l_myClass) (deref l_classes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NativeLibraryHelperWrapper__uset_anyType this (jm_newInstance_1__hA__xAnyA (deref l_constructor) (deref l_params)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_method : i64 = (jm_getMethod_2__hSN (jr_classNameOf (NativeLibraryHelperWrapper__uget_anyType this)) (jgetf_LOAD (deref l_commonStrings)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_invoke_2__hON (deref l_method) (NativeLibraryHelperWrapper__uget_anyType this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NativeLibraryHelperWrapper__m_unload_0 i64 -> i64
fn NativeLibraryHelperWrapper__m_unload_0 (this)
    returning i64
    let this = (jI this)
    (NativeLibraryHelperWrapper__uset_anyType this 0:i64)
    (NativeLibraryHelperWrapper__uset_loader this 0:i64)
    (System__s_gc_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (System__s_gc_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NativeLibraryHelperWrapper__m_toString_0 i64 -> i64
fn NativeLibraryHelperWrapper__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "Library: ") (jr_strOf (jm_getLibraryName_0 this)))
# jsig NativeLibraryHelperWrapper__m_getLibraryName_0 i64 -> i64
fn NativeLibraryHelperWrapper__m_getLibraryName_0 (this)
    returning i64
    let this = (jI this)
    return (NativeLibraryHelperWrapper__uget_libraryName this)
# jsig NativeLibraryHelperWrapper__m_setLibraryName_1__pS i64 i64 -> i64
fn NativeLibraryHelperWrapper__m_setLibraryName_1__pS (this p_libraryName)
    returning i64
    let this = (jI this)
    let p_libraryName = (jI p_libraryName)
    local l_libraryName : i64 = p_libraryName
    (NativeLibraryHelperWrapper__uset_libraryName this (deref l_libraryName))
    return 0:i64

