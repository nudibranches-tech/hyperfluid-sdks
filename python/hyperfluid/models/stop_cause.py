# this file is @generated
import typing as t

from ..serialization import StrEnum


class StopCause(StrEnum):
    """Who or what stopped a Preview."""

    PERSON = "person"
    NO_BUILD = "no_build"
    OUTSIDE = "outside"


StopCauseLiteral: t.TypeAlias = t.Literal["person", "no_build", "outside"]
"""The values of :class:`StopCause`, which arguments take as plain strings too."""
