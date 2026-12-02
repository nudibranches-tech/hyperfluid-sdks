# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdConnectionAction(StrEnum):
    """What happened to an organization's Argo CD connection."""

    CREATED = "created"
    UPDATED = "updated"
    DELETED = "deleted"


ArgocdConnectionActionLiteral: t.TypeAlias = t.Literal["created", "updated", "deleted"]
"""The values of :class:`ArgocdConnectionAction`, which arguments take as plain strings too."""
