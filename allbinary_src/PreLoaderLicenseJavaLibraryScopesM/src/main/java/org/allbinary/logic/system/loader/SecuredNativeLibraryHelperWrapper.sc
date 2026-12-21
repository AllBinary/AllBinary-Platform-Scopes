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
# jclass SecuredNativeLibraryHelperWrapper extends NativeLibraryHelperWrapper
# jfield SecuredNativeLibraryHelperWrapper securedNativeLibraryInterface
global SecuredNativeLibraryHelperWrapper__sinit = 0:i64
# jsig SecuredNativeLibraryHelperWrapper__clinit -> i64
fn SecuredNativeLibraryHelperWrapper__clinit ()
    returning i64
    if ((deref SecuredNativeLibraryHelperWrapper__sinit) != 0:i64)
        return 0:i64
    SecuredNativeLibraryHelperWrapper__sinit = 1:i64
    (NativeLibraryHelperWrapper__clinit)
    return 0:i64
# jsig SecuredNativeLibraryHelperWrapper__initFields i64 -> i64
fn SecuredNativeLibraryHelperWrapper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SecuredNativeLibraryHelperWrapper__init_1 i64 i64 -> i64
fn SecuredNativeLibraryHelperWrapper__init_1 (this p_securedNativeLibraryInterface)
    returning i64
    let this = (jI this)
    let p_securedNativeLibraryInterface = (jI p_securedNativeLibraryInterface)
    local l_securedNativeLibraryInterface : i64 = p_securedNativeLibraryInterface
    (NativeLibraryHelperWrapper__init_1 this (jm_getLibraryName_0 (deref l_securedNativeLibraryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SecuredNativeLibraryHelperWrapper__initFields this)
    (SecuredNativeLibraryHelperWrapper__uset_securedNativeLibraryInterface this (deref l_securedNativeLibraryInterface))
    return 0:i64
# jsig SecuredNativeLibraryHelperWrapper__new_1 i64 -> i64
fn SecuredNativeLibraryHelperWrapper__new_1 (p_securedNativeLibraryInterface)
    returning i64
    let p_securedNativeLibraryInterface = (jI p_securedNativeLibraryInterface)
    (SecuredNativeLibraryHelperWrapper__clinit)
    local this : i64 = (jnew (deref jcid_SecuredNativeLibraryHelperWrapper) (deref jsize_SecuredNativeLibraryHelperWrapper))
    (SecuredNativeLibraryHelperWrapper__init_1 (deref this) p_securedNativeLibraryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SecuredNativeLibraryHelperWrapper__m_unlock_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn SecuredNativeLibraryHelperWrapper__m_unlock_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    return (jm_unlock_1__hS (SecuredNativeLibraryHelperWrapper__uget_securedNativeLibraryInterface this) (jm_getKey_2__hOS__xAbeClientInformationInterface_String (AbKeys__s_getInstance_0) (deref l_abeClientInformation) (jm_getName_0 (SecuredNativeLibraryHelperWrapper__uget_securedNativeLibraryInterface this))))

