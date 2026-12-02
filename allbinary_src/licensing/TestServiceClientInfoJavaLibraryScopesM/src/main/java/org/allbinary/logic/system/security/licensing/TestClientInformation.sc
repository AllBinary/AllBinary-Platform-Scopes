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
# jpackage org.allbinary.logic.system.security.licensing
# jclass TestClientInformation extends AbeClientInformation
global TestClientInformation__sinit = 0:i64
# jsig TestClientInformation__clinit -> i64
fn TestClientInformation__clinit ()
    returning i64
    if ((deref TestClientInformation__sinit) != 0:i64)
        return 0:i64
    TestClientInformation__sinit = 1:i64
    (AbeClientInformation__clinit)
    return 0:i64
# jsig TestClientInformation__initFields i64 -> i64
fn TestClientInformation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestClientInformation__init_0 i64 -> i64
fn TestClientInformation__init_0 (this)
    returning i64
    let this = (jI this)
    (AbeClientInformation__init_4 this (jr_str "Test App Name") (jr_str "0.0.1") (jr_str "Test App Name 0.0.1") (jr_str "TA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestClientInformation__initFields this)
    return 0:i64
# jsig TestClientInformation__new_0 -> i64
fn TestClientInformation__new_0 ()
    returning i64
    (TestClientInformation__clinit)
    local this : i64 = (jnew (deref jcid_TestClientInformation) (deref jsize_TestClientInformation))
    (TestClientInformation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

