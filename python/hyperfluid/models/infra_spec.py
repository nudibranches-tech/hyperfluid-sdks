# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource import Resource


@dataclasses.dataclass(kw_only=True)
class InfraSpec(BaseModel):
    """The `InfraSpec` object."""

    resources: list[Resource] | None = None
