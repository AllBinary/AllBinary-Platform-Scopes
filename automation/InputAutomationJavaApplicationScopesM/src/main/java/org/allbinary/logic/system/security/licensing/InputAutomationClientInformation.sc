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
# jclass InputAutomationClientInformation extends AbeClientInformation
global InputAutomationClientInformation__sinit = 0:i64
# jsig InputAutomationClientInformation__clinit -> i64
fn InputAutomationClientInformation__clinit ()
    returning i64
    if ((deref InputAutomationClientInformation__sinit) != 0:i64)
        return 0:i64
    InputAutomationClientInformation__sinit = 1:i64
    (AbeClientInformation__clinit)
    return 0:i64
# jsig InputAutomationClientInformation__initFields i64 -> i64
fn InputAutomationClientInformation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationClientInformation__init_0 i64 -> i64
fn InputAutomationClientInformation__init_0 (this)
    returning i64
    let this = (jI this)
    (AbeClientInformation__init_4 this (jr_str "InputAutomationTool") (jr_str "0.0.1") (jr_str "InputAutomationTool 0.0.1") (jr_str "IA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationClientInformation__initFields this)
    return 0:i64
# jsig InputAutomationClientInformation__new_0 -> i64
fn InputAutomationClientInformation__new_0 ()
    returning i64
    (InputAutomationClientInformation__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationClientInformation) (deref jsize_InputAutomationClientInformation))
    (InputAutomationClientInformation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

