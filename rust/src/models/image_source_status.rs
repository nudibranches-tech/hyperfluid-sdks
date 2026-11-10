// this file is @generated
use super::{available_image::AvailableImage, resolved_image::ResolvedImage};

/// Current state of a Git image source. History lives in the console
/// database, never here.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ImageSourceStatus {
    pub available: Option<AvailableImage>,

    /// sha256 of the resolved entry; only a change rolls the app out.
    pub entry_hash: Option<String>,

    /// Why the last check failed. Cleared by the next successful one.
    pub error: Option<String>,

    /// ETag sent as `If-None-Match` on the next check.
    pub etag: Option<String>,

    /// Provider blob SHA of the whole file.
    pub file_sha: Option<String>,

    /// Last time `entryHash` changed and the app rolled out (RFC 3339).
    pub last_applied_at: Option<String>,

    /// Last check attempt (RFC 3339), successful or not.
    pub last_attempt_at: Option<String>,

    /// `hyperfluid.nudibranches.tech/check-requested-at` annotation the
    /// operator last acted on.
    pub last_observed_check_requested_at: Option<String>,

    /// `hyperfluid.nudibranches.tech/sync-requested-at` annotation the
    /// operator last acted on.
    pub last_observed_sync_requested_at: Option<String>,

    /// Last successful check (RFC 3339), changed or not.
    pub last_synced_at: Option<String>,

    pub resolved: Option<ResolvedImage>,

    /// Branch name, or the tag the pattern selected.
    pub resolved_ref: Option<String>,

    /// Commit the applied entry came from.
    pub revision: Option<String>,

    /// Why the source is checked as manual although it asks for automatic
    /// sync, e.g. the organization turned automatic sync off.
    pub sync_policy_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSourceStatus {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            available: None,
            entry_hash: None,
            error: None,
            etag: None,
            file_sha: None,
            last_applied_at: None,
            last_attempt_at: None,
            last_observed_check_requested_at: None,
            last_observed_sync_requested_at: None,
            last_synced_at: None,
            resolved: None,
            resolved_ref: None,
            revision: None,
            sync_policy_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImageSourceStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("available")?;
        let field_1 = fields.optional("entryHash")?;
        let field_2 = fields.optional("error")?;
        let field_3 = fields.optional("etag")?;
        let field_4 = fields.optional("fileSha")?;
        let field_5 = fields.optional("lastAppliedAt")?;
        let field_6 = fields.optional("lastAttemptAt")?;
        let field_7 = fields.optional("lastObservedCheckRequestedAt")?;
        let field_8 = fields.optional("lastObservedSyncRequestedAt")?;
        let field_9 = fields.optional("lastSyncedAt")?;
        let field_10 = fields.optional("resolved")?;
        let field_11 = fields.optional("resolvedRef")?;
        let field_12 = fields.optional("revision")?;
        let field_13 = fields.optional("syncPolicyReason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            entry_hash: field_1,
            error: field_2,
            etag: field_3,
            file_sha: field_4,
            last_applied_at: field_5,
            last_attempt_at: field_6,
            last_observed_check_requested_at: field_7,
            last_observed_sync_requested_at: field_8,
            last_synced_at: field_9,
            resolved: field_10,
            resolved_ref: field_11,
            revision: field_12,
            sync_policy_reason: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImageSourceStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "available", &self.available)?;
        crate::models::codec::put_some(out, "entryHash", &self.entry_hash)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "etag", &self.etag)?;
        crate::models::codec::put_some(out, "fileSha", &self.file_sha)?;
        crate::models::codec::put_some(out, "lastAppliedAt", &self.last_applied_at)?;
        crate::models::codec::put_some(out, "lastAttemptAt", &self.last_attempt_at)?;
        crate::models::codec::put_some(
            out,
            "lastObservedCheckRequestedAt",
            &self.last_observed_check_requested_at,
        )?;
        crate::models::codec::put_some(
            out,
            "lastObservedSyncRequestedAt",
            &self.last_observed_sync_requested_at,
        )?;
        crate::models::codec::put_some(out, "lastSyncedAt", &self.last_synced_at)?;
        crate::models::codec::put_some(out, "resolved", &self.resolved)?;
        crate::models::codec::put_some(out, "resolvedRef", &self.resolved_ref)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::put_some(out, "syncPolicyReason", &self.sync_policy_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImageSourceStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImageSourceStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
