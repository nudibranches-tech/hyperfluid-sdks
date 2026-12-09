// this file is @generated
use super::draft_version::DraftVersion;

/// A version of the app the draft is sliced into (version 1 is the one to try first). A
/// version written again replaces the one of its number.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventVersionVariant {
    pub r#type: String,

    pub version: DraftVersion,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventVersionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(version: DraftVersion) -> Self {
        Self {
            r#type: "version".into(),
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventVersionVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("type")?;
        let field_1 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#type: field_0,
            version: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventVersionVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("type", &self.r#type)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventVersionVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventVersionVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
