# this file is @generated
import typing as t

from ..serialization import StrEnum


class UnwrittenReason(StrEnum):
    """Why a release carries no check for an Example, for the console to name and to point at what
    to change."""

    NO_DATA = "no_data"
    NO_MODEL = "no_model"
    NO_ANSWER = "no_answer"
    REFUSED = "refused"
    NOT_IN_TIME = "not_in_time"
    UNREADABLE = "unreadable"
    OTHER = "other"


UnwrittenReasonLiteral: t.TypeAlias = t.Literal[
    "no_data", "no_model", "no_answer", "refused", "not_in_time", "unreadable", "other"
]
"""The values of :class:`UnwrittenReason`, which arguments take as plain strings too."""
