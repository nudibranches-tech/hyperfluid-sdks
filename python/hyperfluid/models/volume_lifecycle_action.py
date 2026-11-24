# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeLifecycleAction(StrEnum):
    """What happened to a volume (ADR-0060 D-K)."""

    CREATED = "created"
    RESIZED = "resized"
    ATTACHED = "attached"
    DETACHED = "detached"
    DELETED = "deleted"


VolumeLifecycleActionLiteral: t.TypeAlias = t.Literal[
    "created", "resized", "attached", "detached", "deleted"
]
"""The values of :class:`VolumeLifecycleAction`, which arguments take as plain strings too."""
