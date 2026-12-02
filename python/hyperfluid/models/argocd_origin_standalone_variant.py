# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdOriginStandaloneVariant(BaseModel):
    """The `ArgocdOriginStandaloneVariant` object."""

    kind: t.Literal["standalone"] = "standalone"
