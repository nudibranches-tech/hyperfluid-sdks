# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .environment_classification import EnvironmentClassification


@dataclasses.dataclass(kw_only=True)
class EnvironmentRef(BaseModel):
    """The `EnvironmentRef` object."""

    classification: EnvironmentClassification

    slug: str
