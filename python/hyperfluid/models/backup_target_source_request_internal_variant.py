# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BackupTargetSourceRequestInternalVariant(BaseModel):
    """Backup written to a bucket of this environment, on whichever storage
    backend the bucket lives. The operator resolves the endpoint, bucket
    name, and credentials at reconcile time, through the bucket's own
    storage gateway. The bucket must already exist, belong to this
    environment, and sit on a backend the organization's grant covers for
    it (403 otherwise)."""

    bucket_name: str
    """The bucket's object name (e.g. `"my-harbor-backup"`), as the
    bucket routes and `HFBucket` name it. The bucket must already exist."""

    mode: t.Literal["internal"] = "internal"


class BackupTargetSourceRequestInternalVariantParam(t.TypedDict):
    """The JSON of :class:`BackupTargetSourceRequestInternalVariant` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str
    """The bucket's object name (e.g. `"my-harbor-backup"`), as the
    bucket routes and `HFBucket` name it. The bucket must already exist."""

    mode: t.Literal["internal"]
