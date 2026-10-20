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

    /// Sets `buckets`.
    #[must_use]
    pub fn buckets(mut self, buckets: impl Into<Vec<String>>) -> Self {
        self.buckets = Some(Some(buckets.into()));
        self
    }

    /// Sends `buckets` as `null`, clearing it.
    #[must_use]
    pub fn clear_buckets(mut self) -> Self {
        self.buckets = Some(None);
        self
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<String>) -> Self {
        self.config = Some(Some(config.into()));
        self
    }

    /// Sends `config` as `null`, clearing it.
    #[must_use]
    pub fn clear_config(mut self) -> Self {
        self.config = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<NextflowEgressRequest>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `head`.
    #[must_use]
    pub fn head(mut self, head: impl Into<NextflowHeadRequest>) -> Self {
        self.head = Some(Some(head.into()));
        self
    }

    /// Sends `head` as `null`, clearing it.
    #[must_use]
    pub fn clear_head(mut self) -> Self {
        self.head = Some(None);
        self
    }

    /// Sets `runtime_image`.
    #[must_use]
    pub fn runtime_image(mut self, runtime_image: impl Into<String>) -> Self {
        self.runtime_image = Some(Some(runtime_image.into()));
        self
    }

    /// Sends `runtime_image` as `null`, clearing it.
    #[must_use]
    pub fn clear_runtime_image(mut self) -> Self {
        self.runtime_image = Some(None);
        self
    }

    /// Sets `scm`.
    #[must_use]
    pub fn scm(mut self, scm: impl Into<NextflowScmRequest>) -> Self {
        self.scm = Some(Some(scm.into()));
        self
    }

    /// Sends `scm` as `null`, clearing it.
    #[must_use]
    pub fn clear_scm(mut self) -> Self {
        self.scm = Some(None);
        self
    }

    /// Sets `storage`.
    #[must_use]
    pub fn storage(mut self, storage: impl Into<NextflowStorageRequest>) -> Self {
        self.storage = Some(Some(storage.into()));
        self
    }

    /// Sends `storage` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage(mut self) -> Self {
        self.storage = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }

    /// Sets `task_quota`.
    #[must_use]
    pub fn task_quota(mut self, task_quota: impl Into<NextflowTaskQuotaRequest>) -> Self {
        self.task_quota = Some(Some(task_quota.into()));
        self
    }

    /// Sends `task_quota` as `null`, clearing it.
    #[must_use]
    pub fn clear_task_quota(mut self) -> Self {
        self.task_quota = Some(None);
        self
    }
}
