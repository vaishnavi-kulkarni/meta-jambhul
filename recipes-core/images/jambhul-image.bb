SUMMARY = "Custom Raspberry Pi 5 image"
LICENSE = "MIT"

require recipes-core/images/core-image-minimal.bb

IMAGE_FEATURES += "ssh-server-openssh debug-tweaks"

IMAGE_INSTALL:append = " \
    connman \
    wpa-supplicant \
    iw \
    linux-firmware \
    net-tools \
    jambhul-network \
    jambhul-device-config \
    jambhul-hello \
    jambhul-ssh-access \
    raspi-gpio \
    raspi-utils \
    i2c-tools \
    dtc \
    kernel-module-i2c-designware-platform \
"