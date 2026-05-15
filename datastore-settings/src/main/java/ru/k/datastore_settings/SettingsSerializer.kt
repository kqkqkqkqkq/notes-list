package ru.k.datastore_settings

import androidx.datastore.core.Serializer
import java.io.InputStream
import java.io.OutputStream

internal object SettingsSerializer : Serializer<SettingsProto> {
    override val defaultValue: SettingsProto = SettingsProto.getDefaultInstance()

    override suspend fun readFrom(input: InputStream): SettingsProto {
        return SettingsProto.parseFrom(input)
    }

    override suspend fun writeTo(t: SettingsProto, output: OutputStream) {
        t.writeTo(output)
    }
}
