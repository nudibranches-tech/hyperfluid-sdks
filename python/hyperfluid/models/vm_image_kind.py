# this file is @generated
import typing as t

from ..serialization import StrEnum


class VmImageKind(StrEnum):
    """How a VM uses an image."""

    DISK = "disk"
    INSTALLER = "installer"


VmImageKindLiteral: t.TypeAlias = t.Literal["disk", "installer"]
"""The values of :class:`VmImageKind`, which arguments take as plain strings too."""
