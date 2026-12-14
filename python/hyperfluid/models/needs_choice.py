# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .feature_ref import FeatureRef


@dataclasses.dataclass(kw_only=True)
class NeedsChoice(BaseModel):
    """ "That changes the <feature>. Add it to this change or start a new one?" """

    features: list[FeatureRef]
