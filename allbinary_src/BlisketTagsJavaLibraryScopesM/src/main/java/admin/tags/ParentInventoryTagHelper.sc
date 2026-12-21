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
# jpackage admin.tags
# jclass ParentInventoryTagHelper extends Object
global ParentInventoryTagHelper__sinit = 0:i64
global ParentInventoryTagHelper__sv_instance = 0:i64
# jsig ParentInventoryTagHelper__sget_instance -> i64
fn ParentInventoryTagHelper__sget_instance ()
    returning i64
    (ParentInventoryTagHelper__clinit)
    return (deref ParentInventoryTagHelper__sv_instance)
# jsig ParentInventoryTagHelper__sset_instance i64 -> i64
fn ParentInventoryTagHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (ParentInventoryTagHelper__clinit)
    ParentInventoryTagHelper__sv_instance = v
    return v
# jsig ParentInventoryTagHelper__clinit -> i64
fn ParentInventoryTagHelper__clinit ()
    returning i64
    if ((deref ParentInventoryTagHelper__sinit) != 0:i64)
        return 0:i64
    ParentInventoryTagHelper__sinit = 1:i64
    (Object__clinit)
    ParentInventoryTagHelper__sv_instance = (ParentInventoryTagHelper__new_0)
    return 0:i64
# jsig ParentInventoryTagHelper__initFields i64 -> i64
fn ParentInventoryTagHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ParentInventoryTagHelper__init_0 i64 -> i64
fn ParentInventoryTagHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ParentInventoryTagHelper__initFields this)
# jsig ParentInventoryTagHelper__new_0 -> i64
fn ParentInventoryTagHelper__new_0 ()
    returning i64
    (ParentInventoryTagHelper__clinit)
    local this : i64 = (jnew (deref jcid_ParentInventoryTagHelper) (deref jsize_ParentInventoryTagHelper))
    (ParentInventoryTagHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ParentInventoryTagHelper__s_getInstance_0 -> i64
fn ParentInventoryTagHelper__s_getInstance_0 ()
    returning i64
    (ParentInventoryTagHelper__clinit)
    return (ParentInventoryTagHelper__sget_instance)
# jsig ParentInventoryTagHelper__m_isValid_2__pOO__xAny_Tag i64 i64 i64 -> i64
fn ParentInventoryTagHelper__m_isValid_2__pOO__xAny_Tag (this p_tagClass p_parentTag)
    returning i64
    let this = (jI this)
    let p_tagClass = (jI p_tagClass)
    let p_parentTag = (jI p_parentTag)
    local l_tagClass : i64 = p_tagClass
    local l_parentTag : i64 = p_parentTag
    if (jt (jb ((deref l_parentTag) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Must have parent tag.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jnot (jb (jisa (jclass (deref l_parentTag)) (deref jcid_HelperTag)))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Must have at least a "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "tags.HelperTag"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " as parent"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "and not: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (deref l_parentTag)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

