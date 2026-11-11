// this file is @generated
use super::extension_ensure::ExtensionEnsure;

/// What the tenant declared for one extension.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeclaredExtension {
    pub ensure: ExtensionEnsure,

    /// Pinned version; absent when the tenant takes the image's.
    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeclaredExtension {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ensure: impl Into<ExtensionEnsure>) -> Self {
        Self {
            ensure: ensure.into(),
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeclaredExtension {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ensure")?;
        let field_1 = fields.optional("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            ensure: field_0,
            version: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeclaredExtension {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ensure", &self.ensure)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeclaredExtension {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeclaredExtension {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
