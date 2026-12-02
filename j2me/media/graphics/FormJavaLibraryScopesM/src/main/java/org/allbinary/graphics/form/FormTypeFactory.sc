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
# jpackage org.allbinary.graphics.form
# jclass FormTypeFactory extends Object
# jfield FormTypeFactory UNK NULL_FORM_TYPE TEMP_HORIZONTAL_FORM HORIZONTAL_FORM VERTICAL_CENTER_FORM
global FormTypeFactory__sinit = 0:i64
global FormTypeFactory__sv_instance = 0:i64
# jsig FormTypeFactory__sget_instance -> i64
fn FormTypeFactory__sget_instance ()
    returning i64
    (FormTypeFactory__clinit)
    return (deref FormTypeFactory__sv_instance)
# jsig FormTypeFactory__sset_instance i64 -> i64
fn FormTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (FormTypeFactory__clinit)
    FormTypeFactory__sv_instance = v
    return v
# jsig FormTypeFactory__clinit -> i64
fn FormTypeFactory__clinit ()
    returning i64
    if ((deref FormTypeFactory__sinit) != 0:i64)
        return 0:i64
    FormTypeFactory__sinit = 1:i64
    (Object__clinit)
    FormTypeFactory__sv_instance = (FormTypeFactory__new_0)
    return 0:i64
# jsig FormTypeFactory__initFields i64 -> i64
fn FormTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (FormTypeFactory__uset_UNK this (jr_str "Unknown FormType"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormTypeFactory__uset_NULL_FORM_TYPE this (FormType__new_1 (jgetf_NULL_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormTypeFactory__uset_TEMP_HORIZONTAL_FORM this (FormType__new_1 (jr_str "TempHorizontal")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormTypeFactory__uset_HORIZONTAL_FORM this (FormType__new_1 (jr_str "Horizontal")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormTypeFactory__uset_VERTICAL_CENTER_FORM this (FormType__new_1 (jr_str "Vertical")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FormTypeFactory__init_0 i64 -> i64
fn FormTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FormTypeFactory__initFields this)
# jsig FormTypeFactory__new_0 -> i64
fn FormTypeFactory__new_0 ()
    returning i64
    (FormTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_FormTypeFactory) (deref jsize_FormTypeFactory))
    (FormTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FormTypeFactory__s_getInstance_0 -> i64
fn FormTypeFactory__s_getInstance_0 ()
    returning i64
    (FormTypeFactory__clinit)
    return (FormTypeFactory__sget_instance)
# jsig FormTypeFactory__m_getFormType_0 i64 -> i64
fn FormTypeFactory__m_getFormType_0 (this)
    returning i64
    let this = (jI this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formType : i64 = 0:i64
    if (jt (jm_isPortrait_0 (deref l_displayInfo)))
        l_formType = (FormTypeFactory__uget_VERTICAL_CENTER_FORM this)
        _;
    else
        l_formType = (FormTypeFactory__uget_HORIZONTAL_FORM this)
        _;
    return (deref l_formType)

