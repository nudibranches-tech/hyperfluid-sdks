// this file is @generated
use super::evidence_link::EvidenceLink;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Evidence {
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    pub link: EvidenceLink,

    pub n: i32,

    /// At most 200 characters.
    pub statement: String,

    pub step: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Evidence {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(link: EvidenceLink, n: i32, statement: impl Into<String>, step: i32) -> Self {
        Self {
            at: None,
            link,
            n,
            statement: statement.into(),
            step,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Evidence {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.required("link")?;
        let field_2 = fields.required("n")?;
        let field_3 = fields.required("statement")?;
        let field_4 = fields.required("step")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            link: field_1,
            n: field_2,
            statement: field_3,
            step: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Evidence {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        out.put("link", &self.link)?;
        out.put("n", &self.n)?;
        out.put("statement", &self.statement)?;
        out.put("step", &self.step)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Evidence {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Evidence {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
