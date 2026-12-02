# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionRunState(StrEnum):
    """`helm_conversion_runs.status`."""

    PENDING = "pending"
    RUNNING = "running"
    CANCELLING = "cancelling"
    SUCCEEDED = "succeeded"
    FAILED = "failed"
    CANCELLED = "cancelled"


HelmConversionRunStateLiteral: t.TypeAlias = t.Literal[
    "pending", "running", "cancelling", "succeeded", "failed", "cancelled"
]
"""The values of :class:`HelmConversionRunState`, which arguments take as plain strings too."""
