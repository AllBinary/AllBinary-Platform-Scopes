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
# jpackage org.allbinary.game.layer.resources
# jclass BasicGameResources extends Object
# jfield BasicGameResources logUtil RESOURCE RESOURCE_DESTROY
global BasicGameResources__sinit = 0:i64
global BasicGameResources__sv_stringBuffer = 0:i64
# jsig BasicGameResources__sget_stringBuffer -> i64
fn BasicGameResources__sget_stringBuffer ()
    returning i64
    (BasicGameResources__clinit)
    return (deref BasicGameResources__sv_stringBuffer)
# jsig BasicGameResources__sset_stringBuffer i64 -> i64
fn BasicGameResources__sset_stringBuffer (v)
    returning i64
    let v = (jI v)
    (BasicGameResources__clinit)
    BasicGameResources__sv_stringBuffer = v
    return v
# jsig BasicGameResources__clinit -> i64
fn BasicGameResources__clinit ()
    returning i64
    if ((deref BasicGameResources__sinit) != 0:i64)
        return 0:i64
    BasicGameResources__sinit = 1:i64
    (Object__clinit)
    BasicGameResources__sv_stringBuffer = (StringMaker__new_0)
    return 0:i64
# jsig BasicGameResources__initFields i64 -> i64
fn BasicGameResources__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGameResources__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameResources__uset_RESOURCE this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameResources__uset_RESOURCE_DESTROY this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGameResources__init_0 i64 -> i64
fn BasicGameResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameResources__initFields this)
    return 0:i64
# jsig BasicGameResources__new_0 -> i64
fn BasicGameResources__new_0 ()
    returning i64
    (BasicGameResources__clinit)
    local this : i64 = (jnew (deref jcid_BasicGameResources) (deref jsize_BasicGameResources))
    (BasicGameResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGameResources__m_init_2__pSA__xString_StringA i64 i64 i64 -> i64
fn BasicGameResources__m_init_2__pSA__xString_StringA (this p_ROOT p_SIZE)
    returning i64
    let this = (jI this)
    let p_ROOT = (jI p_ROOT)
    let p_SIZE = (jI p_SIZE)
    local l_ROOT : i64 = p_ROOT
    local l_SIZE : i64 = p_SIZE
    loop ()
        local l_scale : i64 = (jm_intValue_0 (jm_getValue_0 (jgetf_SCALE (GameConfigurationCentral__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_scale) > 1:i64))) and (jt (jb ((ji ((deref l_scale) - 1:i64)) < (jr_alen (deref l_SIZE))))))))
            (jm_append_2__hSS this (deref l_ROOT) (jr_aget (deref l_SIZE) (ji ((deref l_scale) - 1:i64))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jthrow (Exception__new_1 (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Invalid Value: ")) (deref l_scale)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (BasicGameResources__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_INIT (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGameResources__m_append_2__pSS i64 i64 i64 -> i64
fn BasicGameResources__m_append_2__pSS (this p_ROOT p_sizeString)
    returning i64
    let this = (jI this)
    let p_ROOT = (jI p_ROOT)
    let p_sizeString = (jI p_sizeString)
    local l_ROOT : i64 = p_ROOT
    local l_sizeString : i64 = p_sizeString
    local l_DESTROY : i64 = (jr_str "_destroy")
    local l_string : i64 = (jm_getString_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameResources__uset_RESOURCE this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (BasicGameResources__sget_stringBuffer) 0:i64 (jm_length_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_ROOT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_DESTROY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (BasicGameResources__sget_stringBuffer) (deref l_sizeString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameResources__uset_RESOURCE_DESTROY this (jm_toString_0 (BasicGameResources__sget_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGameResources__m_getString_0 i64 -> i64
fn BasicGameResources__m_getString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 (GameGraphicsResourceUtil__s_getInstance_0))

