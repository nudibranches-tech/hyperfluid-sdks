// this file is @generated
use super::finding_box::FindingBox;

/// A finding of a check on one render, with the width it was found at.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignFinding {
    pub r#box: Option<FindingBox>,

    pub check: String,

    pub message: String,

    pub rule: Option<String>,

    pub selector: Option<String>,

    pub width: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignFinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(check: impl Into<String>, message: impl Into<String>, width: i32) -> Self {
        Self {
            r#box: None,
            check: check.into(),
            message: message.into(),
            rule: None,
            selector: None,
            width,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignFinding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("box")?;
        let field_1 = fields.required("check")?;
        let field_2 = fields.required("message")?;
        let field_3 = fields.optional("rule")?;
        let field_4 = fields.optional("selector")?;
        let field_5 = fields.required("width")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#box: field_0,
            check: field_1,
            message: field_2,
            rule: field_3,
            selector: field_4,
            width: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignFinding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "box", &self.r#box)?;
        out.put("check", &self.check)?;
        out.put("message", &self.message)?;
        crate::models::codec::put_some(out, "rule", &self.rule)?;
        crate::models::codec::put_some(out, "selector", &self.selector)?;
        out.put("width", &self.width)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignFinding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignFinding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
