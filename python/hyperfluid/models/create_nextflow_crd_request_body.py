# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .nextflow_egress_request import NextflowEgressRequest
    from .nextflow_head_request import NextflowHeadRequest
    from .nextflow_scm_request import NextflowScmRequest
    from .nextflow_storage_request import NextflowStorageRequest
    from .nextflow_task_quota_request import NextflowTaskQuotaRequest


@dataclasses.dataclass(kw_only=True)
class CreateNextflowCrdRequestBody(BaseModel):
    """The `CreateNextflowCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only;
    cannot start or end with a hyphen. Also the environment's CR name, so
    it must compose into a task namespace under 63 characters."""

    buckets: list[str] | None = None
    """Harbor buckets the head may read and write (ADR-0050 §6)."""

    config: str | None = None
    """Nextflow configuration applied to every run of the environment.
    Capped at `validation::MAX_CONFIG_BYTES`."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    egress: NextflowEgressRequest | None | Unset = UNSET

    head: NextflowHeadRequest | None | Unset = UNSET

    runtime_image: str | None | Unset = UNSET
    """Override the platform Nextflow runtime image. When omitted, the
    operator-default image is used. Replaces the platform image wholesale,
    including its launch wrapper and plugin allowlist."""

    scm: NextflowScmRequest | None | Unset = UNSET

    storage: NextflowStorageRequest | None | Unset = UNSET

    tags: list[str] | None = None
    """User-defined tags (DB-only, not stored in the CRD). At most 20, each
    at most 64 characters."""

    task_quota: NextflowTaskQuotaRequest | None | Unset = UNSET
