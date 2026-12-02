# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdNoticePausedOutsideHyperfluidVariant(BaseModel):
    """The `ArgocdNoticePausedOutsideHyperfluidVariant` object."""

    kind: t.Literal["paused_outside_hyperfluid"] = "paused_outside_hyperfluid"
