# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .effective_volume_backend import EffectiveVolumeBackend
    from .nextflow_crd_status_response import NextflowCrdStatusResponse
    from .nextflow_egress_request import NextflowEgressRequest
    from .nextflow_head_request import NextflowHeadRequest
    from .nextflow_scm_request import NextflowScmRequest
    from .nextflow_storage_request import NextflowStorageRequest
    from .nextflow_task_quota_request import NextflowTaskQuotaRequest


@dataclasses.dataclass(kw_only=True)
class NextflowCrdResponse(BaseModel):
    """The live `Nextflow` CRD spec (source of truth in K8s) plus the
    operator-owned `status`."""

    buckets: list[str]

    config: str
    """Nextflow config text applied to every run; empty = none set."""

    status: NextflowCrdStatusResponse

    effective_volume_backend: EffectiveVolumeBackend | None = None

    egress: NextflowEgressRequest | None = None

    head: NextflowHeadRequest | None = None

    runtime_image: str | None = None

    scm: NextflowScmRequest | None = None

    storage: NextflowStorageRequest | None = None

    task_quota: NextflowTaskQuotaRequest | None = None
