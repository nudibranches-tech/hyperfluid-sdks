// this file is @generated
use super::part_decl::PartDecl;

/// A Part, added to `nodes.yaml`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeProposalPartVariant {
    pub part: PartDecl,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeProposalPartVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(part: PartDecl) -> Self {
        Self {
            part,
            r#type: "part".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeProposalPartVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("part")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            part: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeProposalPartVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("part", &self.part)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeProposalPartVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeProposalPartVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
