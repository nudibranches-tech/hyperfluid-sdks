# this file is @generated
import typing as t

from ..serialization import StrEnum


class HfVolumeAttachmentState(StrEnum):
    """Whether the volume's holder owns the claim (`Claimed`) or is giving it up
    (`Releasing`). The operator's open enum folds an unknown state into
    `Releasing`: held, nothing granted, nothing rendered."""

    CLAIMED = "Claimed"
    RELEASING = "Releasing"


HfVolumeAttachmentStateLiteral: t.TypeAlias = t.Literal["Claimed", "Releasing"]
"""The values of :class:`HfVolumeAttachmentState`, which arguments take as plain strings too."""
