// this file is @generated
use super::sensitivity_level::SensitivityLevel;

/// Request to create a table classification.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateTableClassificationBody {
    pub compliance_tags: Option<Vec<String>>,

    pub data_dock_id: uuid::Uuid,

    pub sensitivity: SensitivityLevel,

    /// Fully qualified table name: "catalog.schema.table"
    pub table_fqdn: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateTableClassificationBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        sensitivity: impl Into<SensitivityLevel>,
        table_fqdn: impl Into<String>,
    ) -> Self {
        Self {
            compliance_tags: None,
            data_dock_id,
            sensitivity: sensitivity.into(),
            table_fqdn: table_fqdn.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `compliance_tags`.
    #[must_use]
    pub fn compliance_tags(mut self, compliance_tags: impl Into<Vec<String>>) -> Self {
        self.compliance_tags = Some(compliance_tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateTableClassificationBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("compliance_tags")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.required("sensitivity")?;
        let field_3 = fields.required("table_fqdn")?;
        let rest = fields.rest()?;
        Ok(Self {
            compliance_tags: field_0,
            data_dock_id: field_1,
            sensitivity: field_2,
            table_fqdn: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateTableClassificationBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "compliance_tags", &self.compliance_tags)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("sensitivity", &self.sensitivity)?;
        out.put("table_fqdn", &self.table_fqdn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateTableClassificationBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateTableClassificationBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
