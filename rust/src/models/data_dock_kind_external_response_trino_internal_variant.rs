// this file is @generated
use super::trino_internal_config_response::TrinoInternalConfigResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockKindExternalResponseTrinoInternalVariant {
    pub content: TrinoInternalConfigResponse,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockKindExternalResponseTrinoInternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: TrinoInternalConfigResponse) -> Self {
        Self {
            content,
            r#type: "TrinoInternal".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockKindExternalResponseTrinoInternalVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockKindExternalResponseTrinoInternalVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockKindExternalResponseTrinoInternalVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockKindExternalResponseTrinoInternalVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
