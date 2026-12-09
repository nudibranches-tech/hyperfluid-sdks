// this file is @generated
use super::visibility::Visibility;

/// One versioned API a part provides: `<name>/v<major>`, described by its whole OpenAPI document.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Interface {
    pub document: std::collections::HashMap<String, serde_json::Value>,

    pub key: String,

    /// `info.version` of the document, as written.
    pub version: String,

    pub visibility: Visibility,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Interface {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        document: std::collections::HashMap<String, serde_json::Value>,
        key: impl Into<String>,
        version: impl Into<String>,
        visibility: impl Into<Visibility>,
    ) -> Self {
        Self {
            document,
            key: key.into(),
            version: version.into(),
            visibility: visibility.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Interface {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("document")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("version")?;
        let field_3 = fields.required("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            document: field_0,
            key: field_1,
            version: field_2,
            visibility: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Interface {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("document", &self.document)?;
        out.put("key", &self.key)?;
        out.put("version", &self.version)?;
        out.put("visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Interface {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Interface {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
