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
# jpackage org.allbinary.logic.communication.ftp.configuration
# jinterface FtpConfigurationInterface
# jabstract FtpConfigurationInterface getServer_0
# jabstract FtpConfigurationInterface getPath_0
# jabstract FtpConfigurationInterface getUserName_0
# jabstract FtpConfigurationInterface getPassword_0
# jabstract FtpConfigurationInterface setServer_1
# jabstract FtpConfigurationInterface setPath_1
# jabstract FtpConfigurationInterface setUserName_1
# jabstract FtpConfigurationInterface setPassword_1
global FtpConfigurationInterface__sinit = 0:i64
# jsig FtpConfigurationInterface__clinit -> i64
fn FtpConfigurationInterface__clinit ()
    returning i64
    if ((deref FtpConfigurationInterface__sinit) != 0:i64)
        return 0:i64
    FtpConfigurationInterface__sinit = 1:i64
    return 0:i64

