# this file is @generated
import typing as t

from ..serialization import StrEnum


class EvidenceLinkKind(StrEnum):
    """The values of `EvidenceLinkKind`; others are kept as received."""

    LOGS = "logs"
    METRICS = "metrics"
    DEPLOYS = "deploys"
    STATUS = "status"


EvidenceLinkKindLiteral: t.TypeAlias = t.Literal["logs", "metrics", "deploys", "status"]
"""The values of :class:`EvidenceLinkKind`, which arguments take as plain strings too."""
