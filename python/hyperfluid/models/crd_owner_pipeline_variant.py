# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CrdOwnerPipelineVariant(BaseModel):
    """Stamped with `source=pipeline`. Deleting is legit (one-shot
    imports, cleanup after a bad run) but should be explicit —
    `name` carries whichever pipeline identifier the operator wrote."""

    kind: t.Literal["pipeline"] = "pipeline"

    name: str | None = None
