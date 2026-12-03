# Packet Capture and Analysis with Wireshark and tcpdump

## tcpdump on Linux

In the training VM, I captured traffic on `eth0` and reviewed the verbose output. The capture summary reported five packets captured and zero dropped by the kernel. One TCP packet showed `Flags [P.]`, which means PSH and ACK were set, and `length 89`, which means the TCP payload contained 89 bytes.

## Wireshark packet inspection

The Wireshark lab used the display filter `ip.addr == 142.250.1.139` to show packets with the address as either source or destination. Opening a TCP packet lets me expand its protocol layers and inspect fields such as ports, flags, and sequence numbers.

| Capability | Wireshark | tcpdump |
| --- | --- | --- |
| Interface | Graphical packet list, details, and bytes panes | Command-line tool with text output |
| Filtering | Capture filters and interactive display filters | libpcap expressions for live captures or saved packets |
| Typical use | Detailed inspection and following conversations | Quick captures on Linux systems, including over SSH |

Both tools capture live traffic, support libpcap capture filters, and can save and reopen PCAP files.

[Download the comparison diagram](wireshark-vs-tcpdump.pptx)

## Sources

- [Wireshark User’s Guide](https://www.wireshark.org/docs/wsug_html/)
- [tcpdump manual](https://man7.org/linux/man-pages/man1/tcpdump.1.html)
