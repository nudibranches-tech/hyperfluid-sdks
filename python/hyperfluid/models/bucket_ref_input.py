# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_field import BucketField, BucketFieldLiteral


@dataclasses.dataclass(kw_only=True)
class BucketRefInput(BaseModel):
    """An env var whose value is one fact about an `HFBucket` of the app's
    organization, resolved by the operator at reconcile time
    (`valueFrom: {type: Bucket}`). The bucket must exist in the organization and
    the caller must hold the bucket permissions the reference amounts to
    (`bucket:read`, plus object read/write for the credential fields)."""

    bucket_name: str
    """`HFBucket` CR name in the organization namespace."""

    env_var_name: str
    """Environment variable name (`[A-Za-z_][A-Za-z0-9_]*`)."""

    field: BucketField | BucketFieldLiteral


class BucketRefInputParam(t.TypedDict):
    """The JSON of :class:`BucketRefInput` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str
    """`HFBucket` CR name in the organization namespace."""

    env_var_name: str
    """Environment variable name (`[A-Za-z_][A-Za-z0-9_]*`)."""

    field: BucketField | BucketFieldLiteral
