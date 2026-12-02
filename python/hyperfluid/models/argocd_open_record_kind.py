# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdOpenRecordKind(StrEnum):
    """The values of `ArgocdOpenRecordKind`; others are kept as received."""

    PAUSE = "pause"
    REVISION_OVERRIDE = "revision_override"


ArgocdOpenRecordKindLiteral: t.TypeAlias = t.Literal["pause", "revision_override"]
"""The values of :class:`ArgocdOpenRecordKind`, which arguments take as plain strings too."""
