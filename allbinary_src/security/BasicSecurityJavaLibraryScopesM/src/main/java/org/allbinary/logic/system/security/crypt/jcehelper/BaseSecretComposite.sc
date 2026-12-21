#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.logic.system.security.crypt.jcehelper
# jclass BaseSecretComposite extends Object
global BaseSecretComposite__sinit = 0:i64
global BaseSecretComposite__sv_NULL_SECRET_COMPOSITE = 0:i64
# jsig BaseSecretComposite__sget_NULL_SECRET_COMPOSITE -> i64
fn BaseSecretComposite__sget_NULL_SECRET_COMPOSITE ()
    returning i64
    (BaseSecretComposite__clinit)
    return (deref BaseSecretComposite__sv_NULL_SECRET_COMPOSITE)
# jsig BaseSecretComposite__sset_NULL_SECRET_COMPOSITE i64 -> i64
fn BaseSecretComposite__sset_NULL_SECRET_COMPOSITE (v)
    returning i64
    let v = (jI v)
    (BaseSecretComposite__clinit)
    BaseSecretComposite__sv_NULL_SECRET_COMPOSITE = v
    return v
# jsig BaseSecretComposite__clinit -> i64
fn BaseSecretComposite__clinit ()
    returning i64
    if ((deref BaseSecretComposite__sinit) != 0:i64)
        return 0:i64
    BaseSecretComposite__sinit = 1:i64
    (Object__clinit)
    BaseSecretComposite__sv_NULL_SECRET_COMPOSITE = (BaseSecretComposite__new_0)
    return 0:i64
# jsig BaseSecretComposite__initFields i64 -> i64
fn BaseSecretComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseSecretComposite__init_0 i64 -> i64
fn BaseSecretComposite__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseSecretComposite__initFields this)
# jsig BaseSecretComposite__new_0 -> i64
fn BaseSecretComposite__new_0 ()
    returning i64
    (BaseSecretComposite__clinit)
    local this : i64 = (jnew (deref jcid_BaseSecretComposite) (deref jsize_BaseSecretComposite))
    (BaseSecretComposite__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseSecretComposite__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn BaseSecretComposite__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))
# jsig BaseSecretComposite__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn BaseSecretComposite__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))

