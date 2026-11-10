// this file is @generated
use super::credit_ledger_line::CreditLedgerLine;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreditLedgerResponse {
    pub lines: Vec<CreditLedgerLine>,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditLedgerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(lines: Vec<CreditLedgerLine>, total: i64) -> Self {
        Self {
            lines,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreditLedgerResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("lines")?;
        let field_1 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            lines: field_0,
            total: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreditLedgerResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("lines", &self.lines)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreditLedgerResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreditLedgerResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
