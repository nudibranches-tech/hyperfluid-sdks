# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .sensitivity_level import SensitivityLevel


@dataclasses.dataclass(kw_only=True)
class UpdateTableClassificationBody(BaseModel):
    """Request to update a table classification."""

    compliance_tags: list[str] | None | Unset = UNSET

    sensitivity: SensitivityLevel | None | Unset = UNSET
