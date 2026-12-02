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
# jpackage org.allbinary.thread
# jinterface RunnableInterface extends Runnable
# jabstract RunnableInterface isRunning_0
# jabstract RunnableInterface setRunning_1
# jabstract RunnableInterface setThread_1
global RunnableInterface__sinit = 0:i64
# jsig RunnableInterface__clinit -> i64
fn RunnableInterface__clinit ()
    returning i64
    if ((deref RunnableInterface__sinit) != 0:i64)
        return 0:i64
    RunnableInterface__sinit = 1:i64
    return 0:i64

