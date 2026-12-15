# this file is @generated
import typing as t

from ..serialization import StrEnum


class Removal(StrEnum):
    """What removing a resource from the Spec does to what the platform made of it, by its kind's
    decommission semantics: an attached resource is only detached (never deleted, it is the
    organization's), a key is revoked, anything else is kept, detached, until "Delete data"."""

    DETACH = "detach"
    REVOKE = "revoke"
    RETAIN = "retain"


RemovalLiteral: t.TypeAlias = t.Literal["detach", "revoke", "retain"]
"""The values of :class:`Removal`, which arguments take as plain strings too."""
