# this file is @generated
import typing as t

from ..serialization import StrEnum


class NetworkCondition(StrEnum):
    """The network situation a rule may require of the workload."""

    INTERNET_INGRESS = "internet_ingress"
    INTERNET_EGRESS = "internet_egress"
    INTERNET_ANY = "internet_any"


NetworkConditionLiteral: t.TypeAlias = t.Literal[
    "internet_ingress", "internet_egress", "internet_any"
]
"""The values of :class:`NetworkCondition`, which arguments take as plain strings too."""
