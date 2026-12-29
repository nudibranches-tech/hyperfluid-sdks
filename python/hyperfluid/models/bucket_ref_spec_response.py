# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_field import BucketField


@dataclasses.dataclass(kw_only=True)
class BucketRefSpecResponse(BaseModel):
    """An env var whose value is one fact about an `HFBucket` of the harbor,
    resolved by the platform (`valueFrom.bucket`). Listed apart from
    `secret_refs` so the UI never renders it as a secret-manager entry with an
    empty name."""

    bucket_name: str
    """Name of the bucket in the environment's organization."""

    env_var_name: str

    field: BucketField
