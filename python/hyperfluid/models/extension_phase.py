# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExtensionPhase(StrEnum):
    """Where an extension is, as the operator last observed it."""

    INSTALLING = "installing"
    INSTALLED = "installed"
    FAILED = "failed"
    ABSENT = "absent"
    UNMANAGED = "unmanaged"


ExtensionPhaseLiteral: t.TypeAlias = t.Literal[
    "installing", "installed", "failed", "absent", "unmanaged"
]
"""The values of :class:`ExtensionPhase`, which arguments take as plain strings too."""
