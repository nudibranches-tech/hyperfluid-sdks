// this file is @generated
use super::{
    external_s3_bucket::ExternalS3Bucket,
    update_share_point_source_config::UpdateSharePointSourceConfig,
};

/// SharePoint: update the site, library, folder, Entra ID credential or
/// destination of an existing connector.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestSharePointVariant {
    /// Name of the destination bucket (must be Ready). The destination is resolved in the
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
    /// Kubernetes `Job` for a `CronJob` (or back), which the platform does
    /// not do to a live pipeline. Delete and recreate the connector to change
    /// that.
    pub schedule: Option<String>,

    pub source: UpdateSharePointSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestSharePointVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(source: UpdateSharePointSourceConfig) -> Self {
        Self {
            bucket_name: None,
            destination_prefix: None,
            external_destination: None,
            schedule: None,
            source,
            r#type: "share_point".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_name`.
    #[must_use]
    pub fn bucket_name(mut self, bucket_name: impl Into<String>) -> Self {
        self.bucket_name = Some(bucket_name.into());
        self
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(destination_prefix.into());
        self
    }

    /// Sets `external_destination`.
    #[must_use]
    pub fn external_destination(
        mut self,
        external_destination: impl Into<ExternalS3Bucket>,
    ) -> Self {
        self.external_destination = Some(external_destination.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestSharePointVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket_name")?;
        let field_1 = fields.optional("destination_prefix")?;
        let field_2 = fields.optional("external_destination")?;
        let field_3 = fields.optional("schedule")?;
        let field_4 = fields.required("source")?;
        let field_5 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            destination_prefix: field_1,
            external_destination: field_2,
            schedule: field_3,
            source: field_4,
            r#type: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestSharePointVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        crate::models::codec::put_some(out, "external_destination", &self.external_destination)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestSharePointVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestSharePointVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
