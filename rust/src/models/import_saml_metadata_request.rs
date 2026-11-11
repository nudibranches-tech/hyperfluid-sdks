// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ImportSamlMetadataRequest {
    /// The provider's SAML metadata document (an `EntityDescriptor`), e.g. the
    /// "Federation Metadata XML" of a Microsoft Entra ID application. At most 256 KiB.
    pub metadata_xml: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImportSamlMetadataRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(metadata_xml: impl Into<String>) -> Self {
        Self {
            metadata_xml: metadata_xml.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImportSamlMetadataRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("metadata_xml")?;
        let rest = fields.rest()?;
        Ok(Self {
            metadata_xml: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImportSamlMetadataRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("metadata_xml", &self.metadata_xml)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImportSamlMetadataRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImportSamlMetadataRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
