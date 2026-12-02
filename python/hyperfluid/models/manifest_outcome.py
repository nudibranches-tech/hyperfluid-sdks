# this file is @generated
import typing as t

from ..serialization import StrEnum


class ManifestOutcome(StrEnum):
    """What happened to one document."""

    CREATED = "created"
    EXISTS = "exists"
    WOULD_CREATE = "would_create"
    REFUSED = "refused"


ManifestOutcomeLiteral: t.TypeAlias = t.Literal[
    "created", "exists", "would_create", "refused"
]
"""The values of :class:`ManifestOutcome`, which arguments take as plain strings too."""
