// this file is @generated
use super::{off_peak_mode::OffPeakMode, pipeline_detail_group::PipelineDetailGroup};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineDetailResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The destination prefix applied to all files written to the destination bucket.
    /// Used to construct the correct S3 browser path from a source-relative ref key.
    pub destination_prefix: Option<String>,

    pub groups: Vec<PipelineDetailGroup>,

    /// The harbor the pipeline belongs to; the pipeline runs in that harbor's
    /// namespace.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub off_peak: Option<OffPeakMode>,

    /// Cron expression for scheduled pipelines, or "one_off" for one-time runs.
    pub schedule: String,

    pub status: bool,

    pub suspended: bool,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineDetailResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        groups: Vec<PipelineDetailGroup>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        schedule: impl Into<String>,
        status: bool,
        suspended: bool,
        r#type: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            destination_prefix: None,
            groups,
            harbor_id,
            id,
            name: name.into(),
            off_peak: None,
            schedule: schedule.into(),
            status,
            suspended,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineDetailResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("destination_prefix")?;
        let field_2 = fields.required("groups")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("off_peak")?;
        let field_7 = fields.required("schedule")?;
        let field_8 = fields.required("status")?;
        let field_9 = fields.required("suspended")?;
        let field_10 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            destination_prefix: field_1,
            groups: field_2,
            harbor_id: field_3,
            id: field_4,
            name: field_5,
            off_peak: field_6,
            schedule: field_7,
            status: field_8,
            suspended: field_9,
            r#type: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineDetailResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        out.put("groups", &self.groups)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "off_peak", &self.off_peak)?;
        out.put("schedule", &self.schedule)?;
        out.put("status", &self.status)?;
        out.put("suspended", &self.suspended)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineDetailResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineDetailResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
