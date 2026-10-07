# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelServingPhase(StrEnum):
    """Phase of the ModelServing lifecycle."""

    PENDING = "Pending"
    PROVISIONING = "Provisioning"
    READY = "Ready"
    FAILED = "Failed"
    TERMINATING = "Terminating"
    DISABLED = "Disabled"


ModelServingPhaseLiteral: t.TypeAlias = t.Literal[
    "Pending", "Provisioning", "Ready", "Failed", "Terminating", "Disabled"
]
"""The values of :class:`ModelServingPhase`, which arguments take as plain strings too."""
