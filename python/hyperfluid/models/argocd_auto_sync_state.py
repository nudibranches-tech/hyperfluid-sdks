# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdAutoSyncState(StrEnum):
    """The values of `ArgocdAutoSyncState`; others are kept as received."""

    ENABLED = "enabled"
    PAUSED = "paused"
    MANUAL = "manual"


ArgocdAutoSyncStateLiteral: t.TypeAlias = t.Literal["enabled", "paused", "manual"]
"""The values of :class:`ArgocdAutoSyncState`, which arguments take as plain strings too."""
