# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .nextflow_egress_request import (
        NextflowEgressRequest,
        NextflowEgressRequestParam,
    )
    from .nextflow_head_request import NextflowHeadRequest, NextflowHeadRequestParam
    from .nextflow_scm_request import NextflowScmRequest, NextflowScmRequestParam
    from .nextflow_storage_request import (
        NextflowStorageRequest,
        NextflowStorageRequestParam,
    )
    from .nextflow_task_quota_request import (
        NextflowTaskQuotaRequest,
        NextflowTaskQuotaRequestParam,
    )


@dataclasses.dataclass(kw_only=True)
class PatchNextflowCrdRequestBody(BaseModel):
    """The `storage`/`egress`/`scm`/`head`/`task_quota` fields below are
    `Option<Option<T>>` (the `double_option` deserializer distinguishes
    omitted / `null` / a value) and, like every other `Option<Struct>` field
    in this crate, render in the generated OpenAPI as
    `{"$ref": ..., "nullable": true}`."""

    buckets: list[str] | None | Unset = UNSET
    """Replace the environment's bucket list. Omitted = unchanged; an empty
    list clears it."""

    config: str | None | Unset = UNSET
    """Replace the environment's Nextflow config text. Omitted = unchanged;
    `null` (or an empty string) clears it."""

    description: str | None | Unset = UNSET
    """Optional description."""

    egress: NextflowEgressRequest | NextflowEgressRequestParam | None | Unset = UNSET

    head: NextflowHeadRequest | NextflowHeadRequestParam | None | Unset = UNSET

    runtime_image: str | None | Unset = UNSET
    """Override the platform Nextflow runtime image. Omitted = unchanged;
    `null` (or an empty string) clears the pin back to the platform
    default."""

    scm: NextflowScmRequest | NextflowScmRequestParam | None | Unset = UNSET

    storage: NextflowStorageRequest | NextflowStorageRequestParam | None | Unset = UNSET

    tags: list[str] | None | Unset = UNSET
    """User-defined tags, under the platform
    tag rule: at most 20, each 1 to 64 bytes; the tags already stored are
    accepted as they are."""

    task_quota: (
        NextflowTaskQuotaRequest | NextflowTaskQuotaRequestParam | None | Unset
    ) = UNSET


class PatchNextflowCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchNextflowCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    buckets: list[str] | None
    """Replace the environment's bucket list. Omitted = unchanged; an empty
    list clears it."""

    config: str | None
    """Replace the environment's Nextflow config text. Omitted = unchanged;
    `null` (or an empty string) clears it."""

    description: str | None
    """Optional description."""

    egress: NextflowEgressRequest | NextflowEgressRequestParam | None

    head: NextflowHeadRequest | NextflowHeadRequestParam | None

    runtime_image: str | None
    """Override the platform Nextflow runtime image. Omitted = unchanged;
    `null` (or an empty string) clears the pin back to the platform
    default."""

    scm: NextflowScmRequest | NextflowScmRequestParam | None

    storage: NextflowStorageRequest | NextflowStorageRequestParam | None

    tags: list[str] | None
    """User-defined tags, under the platform
    tag rule: at most 20, each 1 to 64 bytes; the tags already stored are
    accepted as they are."""

    task_quota: NextflowTaskQuotaRequest | NextflowTaskQuotaRequestParam | None
