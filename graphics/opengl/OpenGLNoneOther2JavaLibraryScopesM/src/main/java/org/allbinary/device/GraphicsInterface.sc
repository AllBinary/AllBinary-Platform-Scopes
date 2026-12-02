#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.device
# jinterface GraphicsInterface
# jabstract GraphicsInterface setFontDebug_2
global GraphicsInterface__sinit = 0:i64
# jsig GraphicsInterface__clinit -> i64
fn GraphicsInterface__clinit ()
    returning i64
    if ((deref GraphicsInterface__sinit) != 0:i64)
        return 0:i64
    GraphicsInterface__sinit = 1:i64
    return 0:i64

