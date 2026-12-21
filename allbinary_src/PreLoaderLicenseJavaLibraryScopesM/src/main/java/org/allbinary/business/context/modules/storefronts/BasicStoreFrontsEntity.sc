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
# jpackage org.allbinary.business.context.modules.storefronts
# jclass BasicStoreFrontsEntity extends InitSql
# jfield BasicStoreFrontsEntity logUtil tableName
global BasicStoreFrontsEntity__sinit = 0:i64
# jsig BasicStoreFrontsEntity__clinit -> i64
fn BasicStoreFrontsEntity__clinit ()
    returning i64
    if ((deref BasicStoreFrontsEntity__sinit) != 0:i64)
        return 0:i64
    BasicStoreFrontsEntity__sinit = 1:i64
    (InitSql__clinit)
    return 0:i64
# jsig BasicStoreFrontsEntity__initFields i64 -> i64
fn BasicStoreFrontsEntity__initFields (this)
    returning i64
    let this = (jI this)
    (BasicStoreFrontsEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFrontsEntity__uset_tableName this (jr_str "storefronts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicStoreFrontsEntity__init_0 i64 -> i64
fn BasicStoreFrontsEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (InitSql__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicStoreFrontsEntity__initFields this)
    (jm_setTable_1__hS this (BasicStoreFrontsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicStoreFrontsEntity__new_0 -> i64
fn BasicStoreFrontsEntity__new_0 ()
    returning i64
    (BasicStoreFrontsEntity__clinit)
    local this : i64 = (jnew (deref jcid_BasicStoreFrontsEntity) (deref jsize_BasicStoreFrontsEntity))
    (BasicStoreFrontsEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicStoreFrontsEntity__m_getStoreFrontInterface_1__pS i64 i64 -> i64
fn BasicStoreFrontsEntity__m_getStoreFrontInterface_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeHashMap : i64 = (InitSql__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeHashMap) == 0:i64)))
        (jthrow (Exception__new_1 (jr_concat (jr_str "No Such Store: ") (deref l_name))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_FACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (BasicStoreFrontsEntity__uget_logUtil this) (jr_concat (jr_str "StoreFront: ") (jm_toString_0 (deref l_storeHashMap))) this (jr_str "getStore()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicStoreFront__new_1 (deref l_storeHashMap))

