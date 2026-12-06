// this file is @generated
use super::{
    external_s3_bucket::ExternalS3Bucket,
    update_share_point_source_config::UpdateSharePointSourceConfig,
};

/// Update a SharePoint connector's settings without recreating the pipeline.
///
/// Every field here states the value the connector should end up with, the
/// same "not a patch" contract [`UpdatePipelineRequest`] already uses for
/// `suspend`/`max_duration_minutes` - except the credential pair, which is the
/// one field the console can never echo back into a form (it is never
/// resolved server-side, let alone sent to the browser). Leaving both
/// `client_secret` and `client_secret_secret` unset means "keep the credential
/// this connector already has"; naming exactly one replaces it, the same
/// choice [`api_key::exactly_one_key`] enforces at creation.
///
/// `pipeline.name`/`id`, `harbor_id` and text extraction are deliberately
/// absent: a pipeline's name is its identity and never changes, and moving a
/// connector to a different Harbor means moving its CRD to a different
/// namespace, which is not a field update. Extraction is a structural change
/// (new steps, new Trino connections), not a value swap, so it stays
/// read-only from this endpoint too.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdateSharePointPipelineRequest {
    /// HFBucket CRD name (must be Ready). The destination is resolved in the
    /// harbor that owns the bucket, which may differ from the pipeline's.
    /// Exactly one of `bucket_name` and `external_destination` is required.
    pub bucket_name: Option<String>,

    /// Optional prefix path within the destination bucket
    pub destination_prefix: Option<String>,

    pub external_destination: Option<ExternalS3Bucket>,

    /// New cron expression or `"one_off"`. Omit to leave the schedule
    /// unchanged. Must keep the pipeline's existing run cadence *kind* - a
    /// one-off connector cannot become recurring through this endpoint, and
    /// vice versa, because that also means swapping the underlying
    /// Kubernetes `Job` for a `CronJob` (or back), which the operator does
    /// not do to a live pipeline. Delete and recreate the connector to change
    /// that.
    pub schedule: Option<String>,

    pub source: UpdateSharePointSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSharePointPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(source: UpdateSharePointSourceConfig) -> Self {
        Self {
            bucket_name: None,
            destination_prefix: None,
            external_destination: None,
            schedule: None,
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateSharePointPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket_name")?;
        let field_1 = fields.optional("destination_prefix")?;
        let field_2 = fields.optional("external_destination")?;
        let field_3 = fields.optional("schedule")?;
        let field_4 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            destination_prefix: field_1,
            external_destination: field_2,
            schedule: field_3,
            source: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateSharePointPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        crate::models::codec::put_some(out, "external_destination", &self.external_destination)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateSharePointPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateSharePointPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
