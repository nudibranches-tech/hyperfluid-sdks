# this file is @generated
import typing as t

from ..serialization import StrEnum


class WarningSeverity(StrEnum):
    """Severity shapes the UI's visual treatment: `danger` is red (Argo/Flux
    resurrection), `warning` is amber (pipeline resurrection, cascading
    drops), `info` is blue (child counts, row estimates)."""

    INFO = "info"
    WARNING = "warning"
    DANGER = "danger"


WarningSeverityLiteral: t.TypeAlias = t.Literal["info", "warning", "danger"]
"""The values of :class:`WarningSeverity`, which arguments take as plain strings too."""
