# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelCheckStatus(StrEnum):
    """What the check of a model came to."""

    ACCEPTED = "accepted"
    REFUSED = "refused"
    SECRET_MISSING = "secret_missing"
    NOT_READY = "not_ready"
    UNSUPPORTED = "unsupported"
    UNCHECKED = "unchecked"


ModelCheckStatusLiteral: t.TypeAlias = t.Literal[
    "accepted", "refused", "secret_missing", "not_ready", "unsupported", "unchecked"
]
"""The values of :class:`ModelCheckStatus`, which arguments take as plain strings too."""
