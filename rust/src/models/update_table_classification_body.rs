// this file is @generated
use super::sensitivity_level::SensitivityLevel;

/// Request to update a table classification.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateTableClassificationBody {
    pub compliance_tags: Option<Option<Vec<String>>>,

    pub sensitivity: Option<Option<SensitivityLevel>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateTableClassificationBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            compliance_tags: None,
            sensitivity: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `compliance_tags`.
    #[must_use]
    pub fn compliance_tags(mut self, compliance_tags: impl Into<Vec<String>>) -> Self {
        self.compliance_tags = Some(Some(compliance_tags.into()));
        self
    }

    /// Sends `compliance_tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_compliance_tags(mut self) -> Self {
        self.compliance_tags = Some(None);
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<SensitivityLevel>) -> Self {
        self.sensitivity = Some(Some(sensitivity.into()));
        self
    }

    /// Sends `sensitivity` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity(mut self) -> Self {
        self.sensitivity = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateTableClassificationBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("compliance_tags")?;
        let field_1 = fields.nullable("sensitivity")?;
        let rest = fields.rest()?;
        Ok(Self {
            compliance_tags: field_0,
            sensitivity: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateTableClassificationBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "compliance_tags", &self.compliance_tags)?;
        crate::models::codec::put_some(out, "sensitivity", &self.sensitivity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateTableClassificationBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateTableClassificationBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
