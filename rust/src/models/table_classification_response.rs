// this file is @generated
use super::sensitivity_level::SensitivityLevel;

/// Response for a table classification.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TableClassificationResponse {
    pub ai_confidence: Option<f32>,

    pub ai_generated: bool,

    pub ai_reasoning: Option<String>,

    pub classified_at: chrono::DateTime<chrono::Utc>,

    pub classified_by: Option<uuid::Uuid>,

    pub compliance_tags: Vec<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub sensitivity: SensitivityLevel,

    pub table_fqdn: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TableClassificationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ai_generated: bool,
        classified_at: chrono::DateTime<chrono::Utc>,
        compliance_tags: Vec<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        sensitivity: impl Into<SensitivityLevel>,
        table_fqdn: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            ai_confidence: None,
            ai_generated,
            ai_reasoning: None,
            classified_at,
            classified_by: None,
            compliance_tags,
            created_at,
            data_dock_id,
            id,
            organization_id,
            sensitivity: sensitivity.into(),
            table_fqdn: table_fqdn.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TableClassificationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ai_confidence")?;
        let field_1 = fields.required("ai_generated")?;
        let field_2 = fields.optional("ai_reasoning")?;
        let field_3 = fields.required("classified_at")?;
        let field_4 = fields.optional("classified_by")?;
        let field_5 = fields.required("compliance_tags")?;
        let field_6 = fields.required("created_at")?;
        let field_7 = fields.required("data_dock_id")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.required("sensitivity")?;
        let field_11 = fields.required("table_fqdn")?;
        let field_12 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            ai_confidence: field_0,
            ai_generated: field_1,
            ai_reasoning: field_2,
            classified_at: field_3,
            classified_by: field_4,
            compliance_tags: field_5,
            created_at: field_6,
            data_dock_id: field_7,
            id: field_8,
            organization_id: field_9,
            sensitivity: field_10,
            table_fqdn: field_11,
            updated_at: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TableClassificationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ai_confidence", &self.ai_confidence)?;
        out.put("ai_generated", &self.ai_generated)?;
        crate::models::codec::put_some(out, "ai_reasoning", &self.ai_reasoning)?;
        out.put("classified_at", &self.classified_at)?;
        crate::models::codec::put_some(out, "classified_by", &self.classified_by)?;
        out.put("compliance_tags", &self.compliance_tags)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("sensitivity", &self.sensitivity)?;
        out.put("table_fqdn", &self.table_fqdn)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TableClassificationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TableClassificationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
