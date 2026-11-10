// this file is @generated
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
#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchNextflowCrdRequestBody {
    /// Replace the environment's bucket list. Omitted = unchanged; an empty
    /// list clears it.
    pub buckets: Option<Option<Vec<String>>>,

    /// Replace the environment's Nextflow config text. Omitted = unchanged;
    /// `null` (or an empty string) clears it.
    pub config: Option<Option<String>>,

    /// Optional description (DB-only, not stored in the CRD).
    pub description: Option<Option<String>>,

    pub egress: Option<Option<NextflowEgressRequest>>,

    pub head: Option<Option<NextflowHeadRequest>>,

    /// Override the platform Nextflow runtime image. Omitted = unchanged;
    /// `null` (or an empty string) clears the pin back to the platform
    /// default.
    pub runtime_image: Option<Option<String>>,

    pub scm: Option<Option<NextflowScmRequest>>,

    pub storage: Option<Option<NextflowStorageRequest>>,

    /// User-defined tags (DB-only, not stored in the CRD). At most 20, each
    /// at most 64 characters.
    pub tags: Option<Option<Vec<String>>>,

    pub task_quota: Option<Option<NextflowTaskQuotaRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for PatchNextflowCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("buckets")?;
        let field_1 = fields.nullable("config")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.nullable("egress")?;
        let field_4 = fields.nullable("head")?;
        let field_5 = fields.nullable("runtime_image")?;
        let field_6 = fields.nullable("scm")?;
        let field_7 = fields.nullable("storage")?;
        let field_8 = fields.nullable("tags")?;
        let field_9 = fields.nullable("task_quota")?;
        let rest = fields.rest()?;
        Ok(Self {
            buckets: field_0,
            config: field_1,
            description: field_2,
            egress: field_3,
            head: field_4,
            runtime_image: field_5,
            scm: field_6,
            storage: field_7,
            tags: field_8,
            task_quota: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchNextflowCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "buckets", &self.buckets)?;
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "head", &self.head)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        crate::models::codec::put_some(out, "scm", &self.scm)?;
        crate::models::codec::put_some(out, "storage", &self.storage)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "task_quota", &self.task_quota)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchNextflowCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchNextflowCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
