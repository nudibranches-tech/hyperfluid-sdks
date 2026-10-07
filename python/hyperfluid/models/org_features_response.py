# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .org_feature_state import OrgFeatureState


@dataclasses.dataclass(kw_only=True)
class OrgFeaturesResponse(BaseModel):
    """The `OrgFeaturesResponse` object."""

    features: list[OrgFeatureState]
