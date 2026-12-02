# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdOriginApplicationSetVariant(BaseModel):
    """The `ArgocdOriginApplicationSetVariant` object."""

    kind: t.Literal["application_set"] = "application_set"

    name: str
