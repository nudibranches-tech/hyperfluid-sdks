# this file is @generated
import typing as t

from ..serialization import StrEnum


class RiskClass(StrEnum):
    """What a finding lets an attacker do, derived from its CWE, CVSS vector and
    text — never stored, so a better classifier applies to every stored finding."""

    RCE = "rce"
    NETWORK_REACHABLE = "network_reachable"
    KNOWN_EXPLOITED = "known_exploited"
    PRIVILEGE_ESCALATION = "privilege_escalation"


RiskClassLiteral: t.TypeAlias = t.Literal[
    "rce", "network_reachable", "known_exploited", "privilege_escalation"
]
"""The values of :class:`RiskClass`, which arguments take as plain strings too."""
