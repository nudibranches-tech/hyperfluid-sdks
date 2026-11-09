# this file is @generated
import typing as t

from ..serialization import StrEnum


class CvePolicyPreset(StrEnum):
    """Published as `CvePolicyPreset`: the dev-workstation agent permissions
    already own the `PolicyPreset` schema name in the external document."""

    OBSERVER = "observer"
    STANDARD = "standard"
    STRICT = "strict"
    SOVEREIGN = "sovereign"


CvePolicyPresetLiteral: t.TypeAlias = t.Literal[
    "observer", "standard", "strict", "sovereign"
]
"""The values of :class:`CvePolicyPreset`, which arguments take as plain strings too."""
