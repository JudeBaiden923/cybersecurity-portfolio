# Home Asset Inventory

For this cybersecurity practice project, I looked at the devices that might be connected to a small home-office network. The goal was to figure out what each device is used for and which ones would need more protection if someone gained unauthorized access.

I started with the three devices already in the exercise (a router, desktop, and guest smartphone) and added a laptop, wireless printer, and smart TV.

## What I included

The [asset inventory](home_asset_inventory.csv) lists each device, how often it connects to the network, who owns it, where it's located, and a short note about the information it might handle. I also gave each device a sensitivity level.

## How I classified the devices

- **Restricted:** Information that should only be available on a need-to-know basis, such as private business files on the desktop or laptop.
- **Confidential:** Information that should be limited to specific users, such as documents sent to a wireless printer.
- **Internal-only:** Devices or information intended for people using the home network, such as a smart TV or guest device.
- **Public:** Information that anyone can access.

The classifications depend on how a device is actually used. These are examples for the course scenario, **not a real inventory of my home network**.

## What I learned

This exercise helped me understand why keeping track of devices is an important part of security. Even something like a printer or smart TV can create risks if it isn't secured. Knowing what devices are connected and what information they handle helps a business decide where stronger protection is needed.

**Skills practiced:** Asset management, documenting network devices, sensitivity classification, and basic risk assessment.
