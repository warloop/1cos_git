package org.example.backend2.repository.port;


import org.example.backend2.domain.Device;

public interface DeviceOperationPort {

    Device rent(String deviceId, String personId);
    Device returnDevice(String deviceId);
}
