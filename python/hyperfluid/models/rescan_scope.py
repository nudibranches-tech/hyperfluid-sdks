# this file is @generated
import typing as t

from ..serialization import StrEnum


class RescanScope(StrEnum):
    """The values of `RescanScope`; others are kept as received."""

    DIGEST = "digest"
    WORKLOAD = "workload"
    ORGANIZATION = "organization"


RescanScopeLiteral: t.TypeAlias = t.Literal["digest", "workload", "organization"]
"""The values of :class:`RescanScope`, which arguments take as plain strings too."""
