// this file is @generated
use super::{
    decide_sensitivity::DecideSensitivity, metadata_storage_config::MetadataStorageConfig,
    system_one_question::SystemOneQuestion,
};

#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestDecisionScanVariant {
    pub max_duration_minutes: Option<i32>,

    pub questions: std::collections::HashMap<String, SystemOneQuestion>,

    pub sample_rows: Option<i32>,

    pub schedule: Option<String>,

    pub sensitivity: Option<DecideSensitivity>,

    pub source: MetadataStorageConfig,

    pub url: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestDecisionScanVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        questions: std::collections::HashMap<String, SystemOneQuestion>,
        source: MetadataStorageConfig,
        url: impl Into<String>,
    ) -> Self {
        Self {
            max_duration_minutes: None,
            questions,
            sample_rows: None,
            schedule: None,
            sensitivity: None,
            source,
            url: url.into(),
            r#type: "decision_scan".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(max_duration_minutes.into());
        self
    }

    /// Sets `sample_rows`.
    #[must_use]
    pub fn sample_rows(mut self, sample_rows: impl Into<i32>) -> Self {
        self.sample_rows = Some(sample_rows.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<DecideSensitivity>) -> Self {
        self.sensitivity = Some(sensitivity.into());
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestDecisionScanVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("max_duration_minutes")?;
        let field_1 = fields.required("questions")?;
        let field_2 = fields.optional("sample_rows")?;
        let field_3 = fields.optional("schedule")?;
        let field_4 = fields.optional("sensitivity")?;
        let field_5 = fields.required("source")?;
        let field_6 = fields.required("url")?;
        let field_7 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_duration_minutes: field_0,
            questions: field_1,
            sample_rows: field_2,
            schedule: field_3,
            sensitivity: field_4,
            source: field_5,
            url: field_6,
            r#type: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestDecisionScanVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("questions", &self.questions)?;
        crate::models::codec::put_some(out, "sample_rows", &self.sample_rows)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "sensitivity", &self.sensitivity)?;
        out.put("source", &self.source)?;
        out.put("url", &self.url)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestDecisionScanVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestDecisionScanVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
