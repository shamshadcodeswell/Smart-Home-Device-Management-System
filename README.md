Overview

The Smart Device Management System allows you to simulate multiple smart devices (Phones, Smart TVs, Speakers) with various functionalities:

Turning devices on/off
Connecting to WiFi or Bluetooth
Updating firmware

The project emphasizes clean code design and proper use of OOP principles.

Features
Abstract Class SmartDevice: Common properties and methods for all devices.
Interfaces:
Connectable → WiFi and Bluetooth connectivity
Updatable → Firmware updates with static update policy
Constructors: Initialize device objects with automatic device count tracking
Static Fields and Methods:
Count total devices created
Show firmware update policy
Default Methods in Interfaces: Shared functionality without forcing implementation
Project Structure :
- SmartDevice (Abstract class for all the devices)
- Connectable (Interface for Connectivity for the devices)
- Updatable  (Interface for the update facilities)
- Phone ( Phone Class Inheriting SmartDevices, Connectable, Updatable)
- SmartTv ( SmartTv Class Inheriting SmartDevices, Connectable)
- Speaker ( SmartTV Class Inheriting SmartDevices, Connectable, Updatable)
- Main (the main function for making objects and calling the functions)
