// this file is @generated
use super::code_change::CodeChange;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Remediation {
    pub code_changes: Option<Vec<CodeChange>>,

    pub strategy: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Remediation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(strategy: impl Into<String>) -> Self {
        Self {
            code_changes: None,
            strategy: strategy.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Remediation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("code_changes")?;
        let field_1 = fields.required("strategy")?;
        let rest = fields.rest()?;
        Ok(Self {
            code_changes: field_0,
            strategy: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Remediation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "code_changes", &self.code_changes)?;
        out.put("strategy", &self.strategy)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Remediation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Remediation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
