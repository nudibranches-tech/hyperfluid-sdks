// this file is @generated
use super::extension_request_item::ExtensionRequestItem;

#[derive(Clone, Debug, PartialEq)]
pub struct SetManagedPostgresqlExtensionsRequestBody {
    /// The complete declared list. An installed extension left out of it stays
    /// installed and is reported `unmanaged`; dropping is `ensure: absent`.
    pub extensions: Vec<ExtensionRequestItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetManagedPostgresqlExtensionsRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(extensions: Vec<ExtensionRequestItem>) -> Self {
        Self {
            extensions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetManagedPostgresqlExtensionsRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("extensions")?;
        let rest = fields.rest()?;
        Ok(Self {
            extensions: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetManagedPostgresqlExtensionsRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("extensions", &self.extensions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetManagedPostgresqlExtensionsRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetManagedPostgresqlExtensionsRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
