#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.rts.technology.event
# jinterface TechEventListenerInterface extends EventListenerInterface
# jabstract TechEventListenerInterface onTechEvent_1
global TechEventListenerInterface__sinit = 0:i64
# jsig TechEventListenerInterface__clinit -> i64
fn TechEventListenerInterface__clinit ()
    returning i64
    if ((deref TechEventListenerInterface__sinit) != 0:i64)
        return 0:i64
    TechEventListenerInterface__sinit = 1:i64
    return 0:i64

