# this file is @generated
import typing as t

from ..serialization import StrEnum


class PauseReason(StrEnum):
    """The values of `PauseReason`; others are kept as received."""

    MODEL_BUSY = "model_busy"
    CREDITS_UNAVAILABLE = "credits_unavailable"


PauseReasonLiteral: t.TypeAlias = t.Literal["model_busy", "credits_unavailable"]
"""The values of :class:`PauseReason`, which arguments take as plain strings too."""
