// this file is @generated
use super::{risk_class::RiskClass, severity::Severity};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MatchedFinding {
    pub classes: Vec<RiskClass>,

    pub cvss: Option<f64>,

    pub id: String,

    pub severity: Severity,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatchedFinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classes: Vec<RiskClass>,
        id: impl Into<String>,
        severity: impl Into<Severity>,
    ) -> Self {
        Self {
            classes,
            cvss: None,
            id: id.into(),
            severity: severity.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatchedFinding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classes")?;
        let field_1 = fields.optional("cvss")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("severity")?;
        let rest = fields.rest()?;
        Ok(Self {
            classes: field_0,
            cvss: field_1,
            id: field_2,
            severity: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatchedFinding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classes", &self.classes)?;
        crate::models::codec::put_some(out, "cvss", &self.cvss)?;
        out.put("id", &self.id)?;
        out.put("severity", &self.severity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatchedFinding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatchedFinding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
