# this file is @generated
import typing as t

from ..serialization import StrEnum


class WaitingKind(StrEnum):
    """Why no runner took a Build's image job yet, read from the forge's runners (`ForgejoRunner`)."""

    NO_RUNNER = "no_runner"
    RUNNER_UNSCHEDULABLE = "runner_unschedulable"
    RUNNER_OFFLINE = "runner_offline"
    QUEUED = "queued"
    UNKNOWN = "unknown"


WaitingKindLiteral: t.TypeAlias = t.Literal[
    "no_runner", "runner_unschedulable", "runner_offline", "queued", "unknown"
]
"""The values of :class:`WaitingKind`, which arguments take as plain strings too."""
