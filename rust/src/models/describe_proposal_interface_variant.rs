// this file is @generated

/// An Interface file, `interfaces/<file>`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeProposalInterfaceVariant {
    pub content: String,

    pub file: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeProposalInterfaceVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, file: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            file: file.into(),
            r#type: "interface".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeProposalInterfaceVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("file")?;
        let field_2 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            file: field_1,
            r#type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeProposalInterfaceVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("file", &self.file)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeProposalInterfaceVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeProposalInterfaceVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
