# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fact_origin import FactOrigin
    from .ygg_resource_kind import YggResourceKind


@dataclasses.dataclass(kw_only=True)
class ArchResource(BaseModel):
    """Infrastructure the Spec declares that is not a database: a bucket, a secret."""

    declared_in: FactOrigin

    id: str

    kind: YggResourceKind

    name: str

    part: str
