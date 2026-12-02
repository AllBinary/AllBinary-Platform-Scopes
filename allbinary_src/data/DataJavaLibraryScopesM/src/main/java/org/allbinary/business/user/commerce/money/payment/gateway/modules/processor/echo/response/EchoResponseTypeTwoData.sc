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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.echo.response
# jclass EchoResponseTypeTwoData extends Object
global EchoResponseTypeTwoData__sinit = 0:i64
global EchoResponseTypeTwoData__sv_NAME = 0:i64
# jsig EchoResponseTypeTwoData__sget_NAME -> i64
fn EchoResponseTypeTwoData__sget_NAME ()
    returning i64
    (EchoResponseTypeTwoData__clinit)
    return (deref EchoResponseTypeTwoData__sv_NAME)
# jsig EchoResponseTypeTwoData__sset_NAME i64 -> i64
fn EchoResponseTypeTwoData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (EchoResponseTypeTwoData__clinit)
    EchoResponseTypeTwoData__sv_NAME = v
    return v
# jsig EchoResponseTypeTwoData__clinit -> i64
fn EchoResponseTypeTwoData__clinit ()
    returning i64
    if ((deref EchoResponseTypeTwoData__sinit) != 0:i64)
        return 0:i64
    EchoResponseTypeTwoData__sinit = 1:i64
    (Object__clinit)
    EchoResponseTypeTwoData__sv_NAME = (jr_str "ECHOTYPE2")
    return 0:i64
# jsig EchoResponseTypeTwoData__initFields i64 -> i64
fn EchoResponseTypeTwoData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EchoResponseTypeTwoData__init_0 i64 -> i64
fn EchoResponseTypeTwoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EchoResponseTypeTwoData__initFields this)
    return 0:i64
# jsig EchoResponseTypeTwoData__new_0 -> i64
fn EchoResponseTypeTwoData__new_0 ()
    returning i64
    (EchoResponseTypeTwoData__clinit)
    local this : i64 = (jnew (deref jcid_EchoResponseTypeTwoData) (deref jsize_EchoResponseTypeTwoData))
    (EchoResponseTypeTwoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

