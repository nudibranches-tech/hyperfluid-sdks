// this file is @generated
use super::masked_count::MaskedCount;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventMaskedTotalVariant {
    pub kind: String,

    pub masked: MaskedCount,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventMaskedTotalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(masked: MaskedCount) -> Self {
        Self {
            kind: "masked_total".into(),
            masked,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventMaskedTotalVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("masked")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            masked: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventMaskedTotalVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("masked", &self.masked)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventMaskedTotalVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventMaskedTotalVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
