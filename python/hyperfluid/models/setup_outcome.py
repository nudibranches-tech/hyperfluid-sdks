# this file is @generated
import typing as t

from ..serialization import StrEnum


class SetupOutcome(StrEnum):
    """Verdict on the LATEST template-setup run of the workstation's pod."""

    SUCCEEDED = "succeeded"
    FAILED = "failed"
    RUNNING = "running"
    UNKNOWN = "unknown"


SetupOutcomeLiteral: t.TypeAlias = t.Literal[
    "succeeded", "failed", "running", "unknown"
]
"""The values of :class:`SetupOutcome`, which arguments take as plain strings too."""
