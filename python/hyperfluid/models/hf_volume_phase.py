# this file is @generated
import typing as t

from ..serialization import StrEnum


class HfVolumePhase(StrEnum):
    """What the operator last reported of an `HfVolume`'s phase, as the console
    serves it: a closed list, so the generated TypeScript type is an exhaustive
    union. The operator's open phase enum folds a phase this build does not
    know into `Pending` before it reaches the wire."""

    PENDING = "Pending"
    PROVISIONING = "Provisioning"
    AVAILABLE = "Available"
    ATTACHED = "Attached"
    LOST = "Lost"
    FAILED = "Failed"
    DELETING = "Deleting"


HfVolumePhaseLiteral: t.TypeAlias = t.Literal[
    "Pending", "Provisioning", "Available", "Attached", "Lost", "Failed", "Deleting"
]
"""The values of :class:`HfVolumePhase`, which arguments take as plain strings too."""
