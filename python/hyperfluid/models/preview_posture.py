# this file is @generated
import typing as t

from ..serialization import StrEnum


class PreviewPosture(StrEnum):
    """What audit mode does to the workstation preview proxy."""

    ALLOW = "allow"
    RECORD = "record"
    BLOCK = "block"


PreviewPostureLiteral: t.TypeAlias = t.Literal["allow", "record", "block"]
"""The values of :class:`PreviewPosture`, which arguments take as plain strings too."""
