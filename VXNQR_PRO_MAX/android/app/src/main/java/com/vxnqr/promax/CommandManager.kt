package com.vxnqr.promax

/** No remote command execution is enabled in this starter. Only a strict allowlisted dispatcher may be added. */
object CommandManager { val allowedCommandTypes=setOf("PING","REQUEST_STATUS","DISCONNECT"); fun validate(type:String)=type in allowedCommandTypes }
