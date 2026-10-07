# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .org_feature import OrgFeature


@dataclasses.dataclass(kw_only=True)
class OrgFeatureState(BaseModel):
    """The `OrgFeatureState` object."""

    enabled: bool

    feature: OrgFeature
