# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BackupTargetSourceRequestInternalVariant(BaseModel):
    """Backup written to the harbor's default per-org Ceph bucket. The operator
    resolves the endpoint, bucket name, and credentials at reconcile time from
    the OrgStorage → HarborStorageBinding chain. The named HFBucket CR must
    exist in the harbor's org namespace."""

    bucket_name: str
    """Name of the HFBucket CR in the harbor's org namespace
    (e.g. `"my-harbor-backup"`). The bucket must already exist."""

    mode: t.Literal["internal"] = "internal"
