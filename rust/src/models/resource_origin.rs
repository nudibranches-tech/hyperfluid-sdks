// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceOrigin {
    pub deletion_protected: bool,

    /// Extensible controller type: app_template, system, airflow, etc.
    pub source_type: String,

    /// Installation name or system component identifier, not a display name.
    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceOrigin {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        deletion_protected: bool,
        source_type: impl Into<String>,
        value: impl Into<String>,
    ) -> Self {
        Self {
            deletion_protected,
            source_type: source_type.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceOrigin {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("deletion_protected")?;
        let field_1 = fields.required("source_type")?;
        let field_2 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            deletion_protected: field_0,
            source_type: field_1,
            value: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceOrigin {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("deletion_protected", &self.deletion_protected)?;
        out.put("source_type", &self.source_type)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceOrigin {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceOrigin {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
