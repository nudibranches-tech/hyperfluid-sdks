# this file is @generated
import typing as t

from ..serialization import StrEnum


class PartKind(StrEnum):
    """The values of `PartKind`; others are kept as received."""

    SERVICE = "service"
    JOB = "job"
    WEB = "web"
    DATABASE = "database"


PartKindLiteral: t.TypeAlias = t.Literal["service", "job", "web", "database"]
"""The values of :class:`PartKind`, which arguments take as plain strings too."""
