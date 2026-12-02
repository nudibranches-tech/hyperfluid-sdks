# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdOriginAppOfAppsVariant(BaseModel):
    """The `ArgocdOriginAppOfAppsVariant` object."""

    kind: t.Literal["app_of_apps"] = "app_of_apps"

    parent: str
