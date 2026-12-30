package com.ametium;

public sealed interface ConfigChange permits LoadConfigChange, SaveConfigChange, DeleteConfigChange, RenameConfigChange {
}
