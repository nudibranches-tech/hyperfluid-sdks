// this file is @generated
use super::access_check_item::AccessCheckItem;

#[derive(Clone, Debug, PartialEq)]
pub struct ExplainAccessBody {
    /// 1 to 50 checks. Each one counts against 100 checks a minute.
    pub checks: Vec<AccessCheckItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExplainAccessBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(checks: Vec<AccessCheckItem>) -> Self {
        Self {
            checks,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExplainAccessBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("checks")?;
        let rest = fields.rest()?;
        Ok(Self {
            checks: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExplainAccessBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("checks", &self.checks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExplainAccessBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExplainAccessBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
