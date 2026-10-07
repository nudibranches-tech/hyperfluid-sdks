# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PipelineFieldReferenceBucketVariant(BaseModel):
    """An object-storage bucket, by name — which is how its page is addressed."""

    kind: t.Literal["bucket"] = "bucket"

    name: str
