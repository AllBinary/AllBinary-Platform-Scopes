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
# jclass EchoResponseTypeThreeData extends Object
global EchoResponseTypeThreeData__sinit = 0:i64
global EchoResponseTypeThreeData__sv_NAME = 0:i64
# jsig EchoResponseTypeThreeData__sget_NAME -> i64
fn EchoResponseTypeThreeData__sget_NAME ()
    returning i64
    (EchoResponseTypeThreeData__clinit)
    return (deref EchoResponseTypeThreeData__sv_NAME)
# jsig EchoResponseTypeThreeData__sset_NAME i64 -> i64
fn EchoResponseTypeThreeData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (EchoResponseTypeThreeData__clinit)
    EchoResponseTypeThreeData__sv_NAME = v
    return v
# jsig EchoResponseTypeThreeData__clinit -> i64
fn EchoResponseTypeThreeData__clinit ()
    returning i64
    if ((deref EchoResponseTypeThreeData__sinit) != 0:i64)
        return 0:i64
    EchoResponseTypeThreeData__sinit = 1:i64
    (Object__clinit)
    EchoResponseTypeThreeData__sv_NAME = (jr_str "ECHOTYPE3")
    return 0:i64
# jsig EchoResponseTypeThreeData__initFields i64 -> i64
fn EchoResponseTypeThreeData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EchoResponseTypeThreeData__init_0 i64 -> i64
fn EchoResponseTypeThreeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EchoResponseTypeThreeData__initFields this)
    return 0:i64
# jsig EchoResponseTypeThreeData__new_0 -> i64
fn EchoResponseTypeThreeData__new_0 ()
    returning i64
    (EchoResponseTypeThreeData__clinit)
    local this : i64 = (jnew (deref jcid_EchoResponseTypeThreeData) (deref jsize_EchoResponseTypeThreeData))
    (EchoResponseTypeThreeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

