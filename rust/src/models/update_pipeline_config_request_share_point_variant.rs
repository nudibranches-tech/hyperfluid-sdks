// this file is @generated
use super::update_share_point_source_config::UpdateSharePointSourceConfig;

/// SharePoint: update the site, library, folder, Entra ID credential or
/// destination of an existing connector.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestSharePointVariant {
    /// HFBucket CRD name (must be Ready). The destination is resolved in the
    /// harbor that owns the bucket, which may differ from the pipeline's.
    pub bucket_name: String,

    /// Optional prefix path within the destination bucket
    pub destination_prefix: Option<Option<String>>,

    /// New cron expression or `"one_off"`. Omit to leave the schedule
    /// unchanged. Must keep the pipeline's existing run cadence *kind* - a
    /// one-off connector cannot become recurring through this endpoint, and
    /// vice versa, because that also means swapping the underlying
    /// Kubernetes `Job` for a `CronJob` (or back), which the operator does
    /// not do to a live pipeline. Delete and recreate the connector to change
    /// that.
    pub schedule: Option<Option<String>>,

    pub source: UpdateSharePointSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestSharePointVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>, source: UpdateSharePointSourceConfig) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            destination_prefix: None,
            schedule: None,
            source,
            r#type: "share_point".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(Some(destination_prefix.into()));
        self
    }

    /// Sends `destination_prefix` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_prefix(mut self) -> Self {
        self.destination_prefix = Some(None);
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(Some(schedule.into()));
        self
    }

    /// Sends `schedule` as `null`, clearing it.
    #[must_use]
    pub fn clear_schedule(mut self) -> Self {
        self.schedule = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestSharePointVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.nullable("destination_prefix")?;
        let field_2 = fields.nullable("schedule")?;
        let field_3 = fields.required("source")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            destination_prefix: field_1,
            schedule: field_2,
            source: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestSharePointVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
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
