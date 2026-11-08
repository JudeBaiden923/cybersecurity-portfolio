# NIST CSF Incident Report Analysis

**Scenario:** Simulated multimedia company ICMP flood DoS incident.

## Summary

A multimedia company experienced a denial-of-service (DoS) attack that disrupted its internal network for two hours. A malicious actor flooded the network with ICMP ping packets through a firewall that was not properly configured. The high volume of traffic prevented employees from accessing network resources. The incident team blocked incoming ICMP packets, took non-critical services offline, and restored critical services.

## Identify

The security team investigated the network outage and found that the firewall was not configured to properly control incoming ICMP traffic. This allowed the attacker to overwhelm network services. The company should regularly review firewall settings, network devices, and important business systems to identify security gaps before another attack happens.

## Protect

The network security team added a firewall rule to limit the rate of incoming ICMP packets and enabled source IP address verification to check for spoofed addresses. An intrusion detection and prevention system (IDS/IPS) was also implemented to filter suspicious ICMP traffic. The company should continue reviewing firewall rules and training IT staff on secure network configurations.

## Detect

The team implemented network monitoring software to identify unusual traffic patterns. Monitoring ICMP traffic and reviewing firewall and IDS/IPS alerts can help the security team notice a sudden increase in packets earlier. The team should regularly check alerts and investigate unusual activity to reduce detection time.

## Respond

During the incident, the team blocked incoming ICMP packets and temporarily shut down non-critical network services to reduce the impact. Critical services were then restored. For future incidents, the company should follow a documented response plan, review network logs, communicate outages to staff, and record what caused the attack and how it was contained.

## Recover

Critical network services were restored after the attack, which lasted two hours. The team should confirm that employees can access needed resources and continue monitoring the network for abnormal traffic. After recovery, IT staff should review the incident, test the new security controls, and update recovery procedures to help restore services faster if another attack occurs.
