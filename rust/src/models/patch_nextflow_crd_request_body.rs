// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    nextflow_egress_request::NextflowEgressRequest, nextflow_head_request::NextflowHeadRequest,
    nextflow_scm_request::NextflowScmRequest, nextflow_storage_request::NextflowStorageRequest,
    nextflow_task_quota_request::NextflowTaskQuotaRequest,
};

/// The `storage`/`egress`/`scm`/`head`/`task_quota` fields below are
/// `Option<Option<T>>` (the `double_option` deserializer distinguishes
/// omitted / `null` / a value) and, like every other `Option<Struct>` field
/// in this crate, render in the generated OpenAPI as
/// `{"$ref": ..., "nullable": true}`. That shorthand is technically
/// spec-invalid - OpenAPI 3.0 (via the JSON Reference rules it inherits)
/// says a sibling key next to `$ref` is IGNORED, so a strict reader treats
/// these as non-nullable, always-required refs - but it is also the only
/// shape this crate's two client generators can BOTH consume: hey-api (the
/// frontend) would read a `oneOf: [$ref, {"type": "null"}]` correctly as
/// `T | null`, but progenitor (`hf_lib_console_api_external`, which
/// `hf_bin_cli`/`hfctl` depends on) hard-panics on it -
/// `not yet implemented: invalid type: null` in
/// `progenitor-impl-0.11.2/src/to_schema.rs:560` - the moment a `oneOf`
/// contains a `{"type": "null"}` branch, regardless of source (utoipa's own
/// native derivation reaches the exact same shape with no `#[schema(...)]`
/// override at all). There is no existing crate precedent for a *working*
/// clearable struct field either: the same shorthand already covers ~150
/// other `Option<Struct>`/`Option<Enum>` fields crate-wide (e.g.
/// `PatchAirflowCrdRequestBody::egress`, `PatchManagedPostgresqlCrdRequestBody::pitr`),
/// none of which need an explicit clearing `null`, so nobody has hit this
/// conflict before. Left as the shorthand deliberately - see the item-3
/// section of this round's handback for the two ways to actually unblock
/// `null`-clearing (upgrade/patch progenitor, or a boolean `clear_x` sibling
/// field instead of overloading `null`).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchNextflowCrdRequestBody {
    /// Replace the environment's bucket list. Omitted = unchanged; an empty
    /// list clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub buckets: Option<Option<Vec<String>>>,

    /// Replace the environment's Nextflow config text. Omitted = unchanged;
    /// `null` (or an empty string) clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub config: Option<Option<String>>,

    /// Optional description (DB-only, not stored in the CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub egress: Option<Option<NextflowEgressRequest>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub head: Option<Option<NextflowHeadRequest>>,

    /// Override the platform Nextflow runtime image. Omitted = unchanged;
    /// `null` (or an empty string) clears the pin back to the platform
    /// default.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub runtime_image: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub scm: Option<Option<NextflowScmRequest>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub storage: Option<Option<NextflowStorageRequest>>,

    /// User-defined tags (DB-only, not stored in the CRD). At most 20, each
    /// at most 64 characters.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub task_quota: Option<Option<NextflowTaskQuotaRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchNextflowCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            buckets: None,
            config: None,
            description: None,
            egress: None,
            head: None,
            runtime_image: None,
            scm: None,
            storage: None,
            tags: None,
            task_quota: None,
            extra: serde_json::Map::new(),
        }
    }
}
