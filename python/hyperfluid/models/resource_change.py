# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .delta_op import DeltaOp
    from .ygg_resource_kind import YggResourceKind


@dataclasses.dataclass(kw_only=True)
class ResourceChange(BaseModel):
    """A resource the version adds, removes, or whose model now resolves to another one."""

    id: str

    kind: YggResourceKind

    op: DeltaOp

    external: bool | None = None
    """A model served by an outside provider."""

    model: str | None = None
    """The model it resolves to with the organization's offer."""

    monthly_credits: int | None = None
    """The monthly ceiling of a model's key in Production, in credits; absent for anything else."""

    purpose: str | None = None
    """What a model is for (`chat`, `ocr`...)."""
