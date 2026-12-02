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
# jpackage org.allbinary.business.user.commerce.money.payment.types
# jclass CheckType extends Object
# jfield CheckType types
global CheckType__sinit = 0:i64
# jsig CheckType__clinit -> i64
fn CheckType__clinit ()
    returning i64
    if ((deref CheckType__sinit) != 0:i64)
        return 0:i64
    CheckType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CheckType__initFields i64 -> i64
fn CheckType__initFields (this)
    returning i64
    let this = (jI this)
    (CheckType__uset_types this (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 (jr_str "Check")) (jr_aput ja1 1:i64 (jr_str "Money Order")) (jr_aput ja1 2:i64 (jr_str "Cashiers Check")) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CheckType__init_0 i64 -> i64
fn CheckType__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CheckType__initFields this)
    return 0:i64
# jsig CheckType__new_0 -> i64
fn CheckType__new_0 ()
    returning i64
    (CheckType__clinit)
    local this : i64 = (jnew (deref jcid_CheckType) (deref jsize_CheckType))
    (CheckType__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

