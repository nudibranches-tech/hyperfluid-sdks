# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvestigationResourceKind(StrEnum):
    """The kind of resource an investigation's evidence or fix points at."""

    CONTAINER_APP = "container_app"
    MANAGED_POSTGRESQL = "managed_postgresql"


InvestigationResourceKindLiteral: t.TypeAlias = t.Literal[
    "container_app", "managed_postgresql"
]
"""The values of :class:`InvestigationResourceKind`, which arguments take as plain strings too."""
