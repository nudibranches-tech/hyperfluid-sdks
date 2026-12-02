// this file is @generated
use super::{
    helm_conversion_ledger_entry::HelmConversionLedgerEntry,
    helm_conversion_ledger_secret::HelmConversionLedgerSecret,
    helm_conversion_masked_value::HelmConversionMaskedValue,
};

/// The accepted ledger. Model-written text: render it as plain text.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionLedgerResponse {
    pub entries: Vec<HelmConversionLedgerEntry>,

    pub masked_values: Vec<HelmConversionMaskedValue>,

    pub secrets: Vec<HelmConversionLedgerSecret>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionLedgerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entries: Vec<HelmConversionLedgerEntry>,
        masked_values: Vec<HelmConversionMaskedValue>,
        secrets: Vec<HelmConversionLedgerSecret>,
    ) -> Self {
        Self {
            entries,
            masked_values,
            secrets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionLedgerResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entries")?;
        let field_1 = fields.required("masked_values")?;
        let field_2 = fields.required("secrets")?;
        let rest = fields.rest()?;
        Ok(Self {
            entries: field_0,
            masked_values: field_1,
            secrets: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionLedgerResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entries", &self.entries)?;
        out.put("masked_values", &self.masked_values)?;
        out.put("secrets", &self.secrets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionLedgerResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionLedgerResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
