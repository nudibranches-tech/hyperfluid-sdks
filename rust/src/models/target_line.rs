// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TargetLine {
    pub ends_at: Option<chrono::DateTime<chrono::Utc>>,

    /// A role name, or a permission key for a single-permission grant.
    pub label: String,

    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TargetLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(label: impl Into<String>) -> Self {
        Self {
            ends_at: None,
            label: label.into(),
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TargetLine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ends_at")?;
        let field_1 = fields.required("label")?;
        let field_2 = fields.optional("scope_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            ends_at: field_0,
            label: field_1,
            scope_path: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TargetLine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ends_at", &self.ends_at)?;
        out.put("label", &self.label)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TargetLine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TargetLine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
