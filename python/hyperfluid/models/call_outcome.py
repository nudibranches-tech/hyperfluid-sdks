# this file is @generated
import typing as t

from ..serialization import StrEnum


class CallOutcome(StrEnum):
    """How a call ended."""

    SUCCEEDED = "succeeded"
    FAILED = "failed"
    REFUSED = "refused"
    UNKNOWN = "unknown"


CallOutcomeLiteral: t.TypeAlias = t.Literal["succeeded", "failed", "refused", "unknown"]
"""The values of :class:`CallOutcome`, which arguments take as plain strings too."""
