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
    `{"$ref": ..., "nullable": true}`. That shorthand is technically
    spec-invalid - OpenAPI 3.0 (via the JSON Reference rules it inherits)
    says a sibling key next to `$ref` is IGNORED, so a strict reader treats
    these as non-nullable, always-required refs - but it is also the only
    shape this crate's two client generators can BOTH consume: hey-api (the
    frontend) would read a `oneOf: [$ref, {"type": "null"}]` correctly as
    `T | null`, but progenitor (`hf_lib_console_api_external`, which
    `hf_bin_cli`/`hfctl` depends on) hard-panics on it -
    `not yet implemented: invalid type: null` in
    `progenitor-impl-0.11.2/src/to_schema.rs:560` - the moment a `oneOf`
    contains a `{"type": "null"}` branch, regardless of source (utoipa's own
    native derivation reaches the exact same shape with no `#[schema(...)]`
    override at all). There is no existing crate precedent for a *working*
    clearable struct field either: the same shorthand already covers ~150
    other `Option<Struct>`/`Option<Enum>` fields crate-wide (e.g.
    `PatchAirflowCrdRequestBody::egress`, `PatchManagedPostgresqlCrdRequestBody::pitr`),
    none of which need an explicit clearing `null`, so nobody has hit this
    conflict before. Left as the shorthand deliberately - see the item-3
    section of this round's handback for the two ways to actually unblock
    `null`-clearing (upgrade/patch progenitor, or a boolean `clear_x` sibling
    field instead of overloading `null`)."""

    buckets: list[str] | None | Unset = UNSET
    """Replace the environment's bucket list. Omitted = unchanged; an empty
    list clears it."""

    config: str | None | Unset = UNSET
    """Replace the environment's Nextflow config text. Omitted = unchanged;
    `null` (or an empty string) clears it."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    egress: NextflowEgressRequest | NextflowEgressRequestParam | None | Unset = UNSET

    head: NextflowHeadRequest | NextflowHeadRequestParam | None | Unset = UNSET

    runtime_image: str | None | Unset = UNSET
    """Override the platform Nextflow runtime image. Omitted = unchanged;
    `null` (or an empty string) clears the pin back to the platform
    default."""

    scm: NextflowScmRequest | NextflowScmRequestParam | None | Unset = UNSET

    storage: NextflowStorageRequest | NextflowStorageRequestParam | None | Unset = UNSET

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in the CRD). At most 20, each
    at most 64 characters."""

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
    """Optional description (DB-only, not stored in the CRD)."""

    egress: NextflowEgressRequest | NextflowEgressRequestParam | None

    head: NextflowHeadRequest | NextflowHeadRequestParam | None

    runtime_image: str | None
    """Override the platform Nextflow runtime image. Omitted = unchanged;
    `null` (or an empty string) clears the pin back to the platform
    default."""

    scm: NextflowScmRequest | NextflowScmRequestParam | None

    storage: NextflowStorageRequest | NextflowStorageRequestParam | None

    tags: list[str] | None
    """User-defined tags (DB-only, not stored in the CRD). At most 20, each
    at most 64 characters."""

    task_quota: NextflowTaskQuotaRequest | NextflowTaskQuotaRequestParam | None
