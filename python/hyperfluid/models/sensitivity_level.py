# this file is @generated
import typing as t

from ..serialization import StrEnum


class SensitivityLevel(StrEnum):
    """Sensitivity level for data classification"""

    PUBLIC = "public"
    INTERNAL = "internal"
    CONFIDENTIAL = "confidential"
    RESTRICTED = "restricted"


SensitivityLevelLiteral: t.TypeAlias = t.Literal[
    "public", "internal", "confidential", "restricted"
]
"""The values of :class:`SensitivityLevel`, which arguments take as plain strings too."""
