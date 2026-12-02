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
# jpackage org.allbinary.business.user.commerce.money
# jclass MoneyException extends Exception
global MoneyException__sinit = 0:i64
# jsig MoneyException__clinit -> i64
fn MoneyException__clinit ()
    returning i64
    if ((deref MoneyException__sinit) != 0:i64)
        return 0:i64
    MoneyException__sinit = 1:i64
    (Exception__clinit)
    return 0:i64
# jsig MoneyException__initFields i64 -> i64
fn MoneyException__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MoneyException__init_0 i64 -> i64
fn MoneyException__init_0 (this)
    returning i64
    let this = (jI this)
    (Exception__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MoneyException__initFields this)
    return 0:i64
# jsig MoneyException__new_0 -> i64
fn MoneyException__new_0 ()
    returning i64
    (MoneyException__clinit)
    local this : i64 = (jnew (deref jcid_MoneyException) (deref jsize_MoneyException))
    (MoneyException__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

