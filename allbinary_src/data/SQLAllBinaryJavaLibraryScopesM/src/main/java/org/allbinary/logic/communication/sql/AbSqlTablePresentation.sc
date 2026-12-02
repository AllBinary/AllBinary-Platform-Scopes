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
# jpackage org.allbinary.logic.communication.sql
# jclass AbSqlTablePresentation extends AbSqlBasic
global AbSqlTablePresentation__sinit = 0:i64
# jsig AbSqlTablePresentation__clinit -> i64
fn AbSqlTablePresentation__clinit ()
    returning i64
    if ((deref AbSqlTablePresentation__sinit) != 0:i64)
        return 0:i64
    AbSqlTablePresentation__sinit = 1:i64
    (AbSqlBasic__clinit)
    return 0:i64
# jsig AbSqlTablePresentation__initFields i64 -> i64
fn AbSqlTablePresentation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbSqlTablePresentation__init_1 i64 i64 -> i64
fn AbSqlTablePresentation__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlBasic__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTablePresentation__initFields this)
    return 0:i64
# jsig AbSqlTablePresentation__new_1 i64 -> i64
fn AbSqlTablePresentation__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbSqlTablePresentation__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlTablePresentation) (deref jsize_AbSqlTablePresentation))
    (AbSqlTablePresentation__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

