# Home Office Asset Inventory and Sensitivity Classification

## Project overview
This is a **practice home-office network inventory** prepared for a cybersecurity asset management exercise. It illustrates how a small business can document devices and prioritize protection based on the sensitivity of information they handle. **It is not a verified inventory of my actual network.**

## Included files
- [home_asset_inventory.csv](home_asset_inventory.csv) — six devices with network access, owner, location, notes, and sensitivity.
- Three reference examples supplied in the training template: network router, desktop, and guest smartphone.
- Three additional example assets: laptop, wireless printer, and smart TV.

## Approach
I identified devices connected to or used with the home network and recorded:
1. **Network access:** how often a device is connected.
2. **Owner:** who is responsible for it.
3. **Location:** whether it is on-premises or used elsewhere.
4. **Notes:** what information it handles or how it connects.
5. **Sensitivity:** the level of protection the device's information may require.

## Classification guide
| Classification | Access designation |
| --- | --- |
| Restricted | Need-to-know |
| Confidential | Limited to specific users |
| Internal-only | Users on-premises |
| Public | Anyone |

Classification depends on actual use and stored information. The laptop, printer, and smart TV classifications are illustrative assumptions for this scenario rather than independently assessed risks.

## Security considerations
- Restrict access to sensitive business and personal files on computers.
- Secure the router with appropriate credentials and current firmware.
- Protect printed documents and printer access.
- Keep internet-connected devices updated and use network segmentation where practical.

## Skills demonstrated
Asset inventory, basic risk assessment, sensitivity classification, documentation, and understanding of confidentiality, integrity, and availability.
