# this file is @generated
import typing as t

from ..serialization import StrEnum


class RefusalReason(StrEnum):
    """Why the dock's policy refuses a request."""

    GRANT = "grant"
    READ_ONLY = "read_only"
    EXPOSURE = "exposure"
    SENSITIVITY = "sensitivity"
    LABELS = "labels"
    OFFICE_HOURS = "office_hours"
    IMPERSONATION = "impersonation"
    MAINTENANCE = "maintenance"
    AGENT_SCOPE = "agent_scope"
    AGENT_VERDICT = "agent_verdict"


RefusalReasonLiteral: t.TypeAlias = t.Literal[
    "grant",
    "read_only",
    "exposure",
    "sensitivity",
    "labels",
    "office_hours",
    "impersonation",
    "maintenance",
    "agent_scope",
    "agent_verdict",
]
"""The values of :class:`RefusalReason`, which arguments take as plain strings too."""
